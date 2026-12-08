package mineiros.modid.init;

import mineiros.modid.entity.BillCypher;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;

import java.util.List;

public class CrucifixoItem extends Item {

    public static final int TEMPO_MAXIMO_SEGUNDOS = 30; // 30 s de uso no total
    private static final double RAIO = 6.0;             // alcance em blocos
    private static final float DANO = 1.0F;             // meio coração por segundo
    private static final int INTERVALO_TICKS = 20;      // 20 ticks = 1 segundo

    public CrucifixoItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);

        if (!level.isClientSide()) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.BEACON_ACTIVATE, SoundSource.PLAYERS, 0.8F, 1.5F);
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return 72000;
    }

    @Override
    public boolean releaseUsing(ItemStack stack, Level level, LivingEntity entity, int remainingTime) {
        return false;
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack stack, int remainingUseDuration) {
        if (!(level instanceof ServerLevel serverLevel)) return;

        List<Mob> alvos = serverLevel.getEntitiesOfClass(
                Mob.class,
                user.getBoundingBox().inflate(RAIO),
                e -> e.isAlive() && (e instanceof Monster || e instanceof BillCypher)
        );

        // Lentidão renovada a cada tick enquanto o crucifixo estiver erguido
        for (Mob alvo : alvos) {
            alvo.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20, 2));
        }

        // A cada 1 segundo: dano, partículas e gasto de durabilidade
        int tempoSegurando = getUseDuration(stack, user) - remainingUseDuration;
        if (tempoSegurando % INTERVALO_TICKS == 0) {
            for (Mob alvo : alvos) {
                alvo.hurtServer(serverLevel, serverLevel.damageSources().magic(), DANO);
                serverLevel.sendParticles(ParticleTypes.END_ROD,
                        alvo.getX(), alvo.getY() + 1.0, alvo.getZ(),
                        6, 0.3, 0.5, 0.3, 0.02);
            }

            boolean criativo = user instanceof Player p && p.getAbilities().instabuild;
            if (!criativo) {
                EquipmentSlot slot = user.getUsedItemHand() == InteractionHand.MAIN_HAND
                        ? EquipmentSlot.MAINHAND
                        : EquipmentSlot.OFFHAND;
                stack.hurtAndBreak(1, user, slot);
            }
        }
    }
}