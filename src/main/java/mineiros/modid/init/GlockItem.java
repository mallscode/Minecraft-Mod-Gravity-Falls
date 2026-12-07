package mineiros.modid.init;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.Vec3;

public class GlockItem extends Item {

    public GlockItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack glockStack = player.getItemInHand(hand);

        ItemStack municao = encontrarMunicao(player);

        if (!municao.isEmpty() || player.getAbilities().instabuild) {

            if (!level.isClientSide()) {
                Vec3 inicio = player.getEyePosition(1.0F);
                Vec3 direcao = player.getLookAngle();
                Vec3 fim = inicio.add(direcao.scale(30.0));

                AABB areaBusca = player.getBoundingBox().expandTowards(direcao.scale(30.0)).inflate(1.0);

                EntityHitResult hitResult = ProjectileUtil.getEntityHitResult(
                        player,
                        inicio,
                        fim,
                        areaBusca,
                        entity -> entity instanceof LivingEntity && !entity.isSpectator(),
                        900.0
                );

                if (hitResult != null && hitResult.getEntity() instanceof LivingEntity alvo) {
                    alvo.hurt(level.damageSources().playerAttack(player), 6.0F);
                }

                if (!player.getAbilities().instabuild) {
                    municao.shrink(1);
                }

                glockStack.hurtAndBreak(1, player, EquipmentSlot.MAINHAND);
            }

            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.GENERIC_EXPLODE, SoundSource.PLAYERS, 0.5F, 1.8F);

            player.getCooldowns().addCooldown(BuiltInRegistries.ITEM.getKey(glockStack.getItem()), 36);

            return InteractionResult.SUCCESS;
        }

        if (!level.isClientSide()) {
            level.playSound(null, player.getX(), player.getY(), player.getZ(),
                    SoundEvents.DISPENSER_FAIL, SoundSource.PLAYERS, 1.0F, 1.2F);
        }

        return InteractionResult.FAIL;
    }

    private ItemStack encontrarMunicao(Player player) {
        for (int i = 0; i < player.getInventory().getContainerSize(); i++) {
            ItemStack stack = player.getInventory().getItem(i);
            if (stack.is(ModItem.MUNICAO)) {
                return stack;
            }
        }
        return ItemStack.EMPTY;
    }
}