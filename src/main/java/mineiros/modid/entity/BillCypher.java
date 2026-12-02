package mineiros.modid.entity;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;

public class BillCypher extends PathfinderMob {

    private static final EntityDataAccessor<Boolean> ANGRY = SynchedEntityData.defineId(BillCypher.class, EntityDataSerializers.BOOLEAN);

    public BillCypher(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new FlyingMoveControl(this, 10, true);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(ANGRY, false);
    }

    public boolean isAngry() {
        return this.entityData.get(ANGRY);
    }

    public void setAngry(boolean angry) {
        this.entityData.set(ANGRY, angry);
    }

    public boolean isCritical() {
        return this.isAngry() && this.getHealth() < 200.0F;
    }

    @Override
    public void tick() {
        super.tick();

        // Roda apenas no Servidor para atualizar a IA e os Atributos
        if (!this.level().isClientSide()) {
            boolean estaPerseguindo = this.getTarget() != null && this.getTarget().isAlive();
            this.setAngry(estaPerseguindo);

            // 🧠 ATUALIZAÇÃO DINÂMICA DOS ATRIBUTOS BASEADA NO ESTADO:
            AttributeInstance dano = this.getAttribute(Attributes.ATTACK_DAMAGE);
            AttributeInstance velocidadeVoo = this.getAttribute(Attributes.FLYING_SPEED);

            if (dano != null && velocidadeVoo != null) {
                if (this.isCritical()) {
                    // MODO RAGE (Fase 3): Muito mais rápido e dano devastador
                    dano.setBaseValue(95.0D);        // Aumenta o dano de 55 para 95
                    velocidadeVoo.setBaseValue(1.2D); // Voo super rápido
                } else if (this.isAngry()) {
                    // MODO ANGRY (Fase 2): Status intermediários de combate
                    dano.setBaseValue(55.0D);        // Dano normal de combate
                    velocidadeVoo.setBaseValue(0.8D); // Voo médio
                } else {
                    // MODO NORMAL (Fase 1): Modo calmo/passivo
                    dano.setBaseValue(20.0D);
                    velocidadeVoo.setBaseValue(0.4D); // Flutuando devagar
                }
            }
        }
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation navigation = new FlyingPathNavigation(this, level);
        navigation.setCanOpenDoors(false);
        navigation.setCanFloat(true);
        return navigation;
    }

    public static AttributeSupplier.Builder createBillCypherAttributes() {
        return PathfinderMob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 700.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 55.0D)
                .add(Attributes.ATTACK_KNOCKBACK, 0.3D)
                .add(Attributes.ATTACK_SPEED, 1.0D)
                .add(Attributes.SCALE, 2.0D)
                .add(Attributes.FLYING_SPEED, 0.8D);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(1, new MeleeAttackGoal(this, 1.4D, true));
        this.goalSelector.addGoal(2, new LookAtPlayerGoal(this, LivingEntity.class, 16.0F));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomFlyingGoal(this, 0.8D));
        this.goalSelector.addGoal(4, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new HurtByTargetGoal(this).setAlertOthers());
    }

    // 🛑 GANTIA DE IMUNIDADE A QUEDA (1.21.1)
    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}