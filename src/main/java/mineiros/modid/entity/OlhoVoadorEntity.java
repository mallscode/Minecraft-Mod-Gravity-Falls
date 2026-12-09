package mineiros.modid.entity;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;

public class OlhoVoadorEntity extends PathfinderMob {

    public OlhoVoadorEntity(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        // Controle de voo ajustado: velocidade de curva suave e flutuação ativa
        this.moveControl = new FlyingMoveControl(this, 20, true);
    }

    // --- NAVEGAÇÃO E MOVIMENTAÇÃO ---
    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    // --- SONS DA ARANHA ---
    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.SPIDER_AMBIENT; // Som ambiente da aranha ao flutuar pelo mapa
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.SPIDER_HURT; // Som da aranha ao receber dano
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.SPIDER_DEATH; // Som da aranha ao morrer
    }

    // Som de ataque ao acertar o alvo
    @Override
    public boolean doHurtTarget(net.minecraft.server.level.ServerLevel level, Entity target) {
        boolean acertou = super.doHurtTarget(level, target);
        if (acertou) {
            this.playSound(SoundEvents.SPIDER_STEP, 1.0F, 1.2F);
        }
        return acertou;
    }

    // --- ATRIBUTOS DA ENTIDADE ---
    public static AttributeSupplier.Builder createOlhoVoadorAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 20.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.ATTACK_DAMAGE, 5.0D)
                .add(Attributes.ATTACK_SPEED, 1.2D)
                .add(Attributes.SCALE, 1.0D)
                .add(Attributes.FLYING_SPEED, 0.6D);
    }

    // --- INTELIGÊNCIA ARTIFICIAL (IA) ---
    @Override
    protected void registerGoals() {
        // 1. Ataque de perto aéreo melhorado (move a até 1.2x da velocidade)
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.2D, true));

        // 2. Voo aleatório sem colidir com água/chão de forma orgânica
        this.goalSelector.addGoal(2, new WaterAvoidingRandomFlyingGoal(this, 0.9D));

        // 3. Olhar para jogadores e entidades próximas
        this.goalSelector.addGoal(3, new LookAtPlayerGoal(this, LivingEntity.class, 16.0F));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        // --- ALVOS DE ATAQUE ---
        this.targetSelector.addGoal(1, new HurtByTargetGoal(this)); // Contra-ataca quem der dano
        this.targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true)); // Ataca jogadores automaticamente
    }

    // Imunidade a dano de queda por voar
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}