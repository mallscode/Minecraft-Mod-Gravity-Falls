package mineiros.modid.entity.Bill.attacks;

import mineiros.modid.entity.BillCypher;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;

public class BillEyeBeamAttack implements BillAttack {

    private Vec3 startPosition;
    private Vec3 direction;

    private boolean hitApplied;

    private static final double RANGE = 20.0;
    private static final double HIT_RADIUS = 1.0;
    private static final float DAMAGE = 12.0F;

    @Override
    public String getName() {
        return "Eye Beam";
    }

    @Override
    public int getPreparationTime() {
        return 40;
    }

    @Override
    public int getExecutionTime() {
        return 5;
    }

    @Override
    public int getRecoveryTime() {
        return 60;
    }

    @Override
    public boolean canUse(BillCypher bill, LivingEntity target) {
        return bill.distanceTo(target) <= RANGE;
    }

    @Override
    public void start(BillCypher bill, LivingEntity target) {
        startPosition = bill.getEyePosition();
        direction = target.getEyePosition()
                .subtract(startPosition)
                .normalize();

        hitApplied = false;
        bill.level().playSound(
                null,
                bill.getX(),
                bill.getY(),
                bill.getZ(),
                SoundEvents.BEACON_POWER_SELECT,
                SoundSource.HOSTILE,
                1.5F,
                0.7F
        );
    }

    @Override
    public void execute(BillCypher bill, LivingEntity target) {
        if (!(bill.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Vec3 endPosition = startPosition.add(direction.scale(RANGE));

        if (!hitApplied) {
            serverLevel.playSound(
                    null,
                    bill.getX(),
                    bill.getY(),
                    bill.getZ(),
                    SoundEvents.WITHER_SPAWN,
                    SoundSource.HOSTILE,
                    3.0F,
                    0.7F
            );
        }

        for (int i = 0; i <= 40; i++) {
            double progress = i / 40.0;

            Vec3 particlePosition = startPosition.lerp(endPosition, progress);

            serverLevel.sendParticles(
                    ParticleTypes.END_ROD,
                    particlePosition.x,
                    particlePosition.y,
                    particlePosition.z,
                    1,
                    0,
                    0,
                    0,
                    0
            );
        }

        if (!hitApplied) {
            Vec3 targetPosition = target.position()
                    .add(0, target.getBbHeight() / 2.0, 0);

            Vec3 closestPoint = startPosition.add(
                    direction.scale(
                            Math.max(0, Math.min(
                                    RANGE,
                                    targetPosition.subtract(startPosition).dot(direction)
                            ))
                    )
            );

            if (targetPosition.distanceTo(closestPoint) <= HIT_RADIUS) {
                target.hurt(bill.damageSources().mobAttack(bill), DAMAGE);
                hitApplied = true;
            }
        }
    }

    @Override
    public void finish(BillCypher bill, LivingEntity target) {
    }
}