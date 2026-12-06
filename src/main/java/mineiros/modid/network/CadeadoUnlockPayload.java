package mineiros.modid.network;

import mineiros.modid.MineirosQueCraftam;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;

public record CadeadoUnlockPayload(BlockPos pos) implements CustomPacketPayload {

    public static final Type<CadeadoUnlockPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(MineirosQueCraftam.MOD_ID, "cadeado_unlock"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CadeadoUnlockPayload> CODEC =
            StreamCodec.composite(BlockPos.STREAM_CODEC, CadeadoUnlockPayload::pos, CadeadoUnlockPayload::new);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}