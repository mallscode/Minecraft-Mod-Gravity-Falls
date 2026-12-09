package mineiros.modid.entity;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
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
import mineiros.modid.entity.Bill.BillPhase;
import mineiros.modid.entity.Bill.BillPhaseController;
import mineiros.modid.entity.Bill.BillAttackController;
import mineiros.modid.entity.Bill.attacks.BillEyeBeamAttack;
import mineiros.modid.entity.Bill.attacks.BillGravityAttack;

public class BillCypher extends PathfinderMob {

    private static final EntityDataAccessor<Boolean> ANGRY = SynchedEntityData.defineId(BillCypher.class, EntityDataSerializers.BOOLEAN);
    private final BillPhaseController phaseController;

    private final BillAttackController attackController;


    // 1. Cria a barra de vida do chefe (Nome, Cor e Estilo)
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.literal("Bill Cypher").withStyle(ChatFormatting.RED, ChatFormatting.BOLD),
            BossEvent.BossBarColor.RED, // Cor inicial da barra
            BossEvent.BossBarOverlay.NOTCHED_6 // Estilo da barra
    );

    public BillCypher(EntityType<? extends PathfinderMob> entityType, Level level) {
        super(entityType, level);
        this.moveControl = new FlyingMoveControl(this, 10, true);
        this.phaseController = new BillPhaseController(this);
        this.attackController = new BillAttackController(this);
        this.attackController.addAttack(new BillEyeBeamAttack());
        this.attackController.addAttack(new BillGravityAttack());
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

    private void updatePhase() {
        switch (phaseController.getCurrentPhase()) {
            case PHASE_ONE -> {
                this.bossEvent.setColor(BossEvent.BossBarColor.YELLOW);
            }

            case PHASE_TWO -> {
                this.bossEvent.setColor(BossEvent.BossBarColor.PURPLE);
            }

            case PHASE_THREE -> {
                this.bossEvent.setColor(BossEvent.BossBarColor.RED);
            }
        }
    }

    public BillPhase getCurrentPhase() {
        return phaseController.getCurrentPhase();
    }

    @Override
    public void tick() {
        super.tick();

        if (!this.level().isClientSide()) {
            attackController.tick();
            if (phaseController.update()) {
                updatePhase();
            }
            boolean estaPerseguindo = this.getTarget() != null && this.getTarget().isAlive();
            this.setAngry(estaPerseguindo);

            AttributeInstance dano = this.getAttribute(Attributes.ATTACK_DAMAGE);
            AttributeInstance velocidadeVoo = this.getAttribute(Attributes.FLYING_SPEED);

            if (dano != null && velocidadeVoo != null) {
                if (this.isCritical()) {
                    dano.setBaseValue(10D);
                    velocidadeVoo.setBaseValue(1.2D);
                    // Muda a cor da barra para vermelho na fase crítica
                } else if (this.isAngry()) {
                    dano.setBaseValue(5D);
                    velocidadeVoo.setBaseValue(0.8D);
                } else {
                    dano.setBaseValue(1D);
                    velocidadeVoo.setBaseValue(0.4D);
                }
            }

            // 2. Atualiza o preenchimento da barra de acordo com a vida atual
            this.bossEvent.setProgress(this.getHealth() / this.getMaxHealth());
        }
    }

    // 3. Mostra a barra quando um jogador entra no alcance visual do chefe
    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.bossEvent.addPlayer(player);
    }

    // 4. Esconde a barra quando o jogador se afasta ou o chefe morre
    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.bossEvent.removePlayer(player);
    }

    // Mantém o nome da barra sincronizado caso o mob receba um nome customizado
    @Override
    public void setCustomName(Component name) {
        super.setCustomName(name);
        this.bossEvent.setName(this.getDisplayName());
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
                .add(Attributes.MAX_HEALTH, 600.0D)
                .add(Attributes.FOLLOW_RANGE, 24.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.25D)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5D)
                .add(Attributes.ATTACK_DAMAGE, 10.0F)
                .add(Attributes.ATTACK_KNOCKBACK, 1D)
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

    public boolean causeFallDamage(float fallDistance, float damageMultiplier, DamageSource damageSource) {
        return false;
    }
}