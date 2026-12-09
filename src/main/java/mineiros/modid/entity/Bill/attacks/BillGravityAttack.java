package mineiros.modid.entity.Bill.attacks;

import mineiros.modid.entity.BillCypher;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

public class BillGravityAttack implements BillAttack {

    private static final double RANGE = 16.0;
    private static final float DAMAGE = 3.0F;

    @Override
    public String getName() {
        return "Gravity Manipulation";
    }

    @Override
    public int getPreparationTime() {
        return 30;
    }

    @Override
    public int getExecutionTime() {
        return 50;
    }

    @Override
    public int getRecoveryTime() {
        return 70;
    }

    @Override
    public boolean canUse(BillCypher bill, LivingEntity target) {
        return bill.distanceTo(target) <= RANGE;
    }

    @Override
    public void start(BillCypher bill, LivingEntity target) {
        bill.level().playSound(
                null,
                bill.getX(),
                bill.getY(),
                bill.getZ(),
                net.minecraft.sounds.SoundEvents.BEACON_ACTIVATE,
                net.minecraft.sounds.SoundSource.HOSTILE,
                2.0F,
                0.5F
        );
    }

    @Override
    public void execute(BillCypher bill, LivingEntity target) {
        if (!(bill.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        Vec3 direction = bill.position()
                .subtract(target.position())
                .normalize();

        target.addEffect(new MobEffectInstance(
                MobEffects.SLOWNESS,
                5,
                10,
                false,
                false,
                false
        ));

        target.setDeltaMovement(
                0,
                0.35,
                0
        );

        target.hurtMarked = true;

        serverLevel.sendParticles(
                net.minecraft.core.particles.ParticleTypes.PORTAL,
                target.getX(),
                target.getY() + 1,
                target.getZ(),
                8,
                0.5,
                0.5,
                0.5,
                0.1
        );

        serverLevel.sendParticles(
                net.minecraft.core.particles.ParticleTypes.ENCHANT,
                target.getX(),
                target.getY() + 1,
                target.getZ(),
                15,
                0.7,
                0.8,
                0.7,
                0.5
        );
    }

    @Override
    public void finish(BillCypher bill, LivingEntity target) {
        Vec3 direction = target.position()
                .subtract(bill.position())
                .normalize();

        target.setDeltaMovement(
                direction.x * 2.0,
                0.8,
                direction.z * 2.0
        );

        target.hurtMarked = true;

        target.hurt(
                bill.damageSources().mobAttack(bill),
                DAMAGE
        );
    }
}