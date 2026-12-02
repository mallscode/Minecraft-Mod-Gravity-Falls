package mineiros.modid.entity;

import net.minecraft.util.Mth;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.PathType;

public class HipsterSonhador extends Monster {

    public HipsterSonhador(EntityType<? extends Monster> entityType, Level level) {
        super(entityType, level);
        this.getNavigation().setCanFloat(true);
        this.setPathfindingMalus(PathType.BLOCKED, -1.0F);
    }

    public static AttributeSupplier.Builder createHipsterSonhadorAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.FOLLOW_RANGE, 20)
                .add(Attributes.MOVEMENT_SPEED, 0.15F)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ATTACK_KNOCKBACK, 0.3)
                .add(Attributes.ATTACK_SPEED, 1.0)
                .add(Attributes.SCALE, 2);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));

        // Prioridade 1: Ataca o alvo corpo a corpo aumentando a velocidade
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.8D, false));

        this.goalSelector.addGoal(2, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, LivingEntity.class, 8.0F, 0.02F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        // --- ALVOS E MIRA (targetSelector) ---
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(
                this,
                LivingEntity.class,
                10,
                true,
                false,
                (entity, level) -> !(entity instanceof HipsterSonhador)
        ));
    }

    @Override
    public void tick() {
        super.tick();

        // Se a entidade tiver um alvo ativo (jogador ou outro mob), ativa o modo "Sprint"
        if (!this.level().isClientSide()) {
            LivingEntity target = this.getTarget();
            this.setSprinting(target != null && target.isAlive());
        }

        this.yBodyRot = Mth.rotateIfNecessary(this.yBodyRot, this.yHeadRot, (float) this.getMaxHeadYRot());
    }

    @Override
    protected void playStepSound(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        this.playSound(net.minecraft.sounds.SoundEvents.ZOMBIE_STEP, 0.15F, 1.0F);
    }

    @Override
    protected net.minecraft.sounds.SoundEvent getHurtSound(net.minecraft.world.damagesource.DamageSource damageSource) {
        return net.minecraft.sounds.SoundEvents.VINDICATOR_HURT;
    }

    @Override
    public int getMaxHeadYRot() {
        return 10;
    }

    @Override
    public int getMaxHeadXRot() {
        return 10;
    }
}