package mineiros.modid.client.sound;

import mineiros.modid.entity.BillCypher;
import mineiros.modid.init.ModSounds;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;

import java.util.List;

public class BillBossMusic extends AbstractTickableSoundInstance {

    private static final double DISTANCIA_MAXIMA = 64.0D;
    private static BillBossMusic instanciaAtual;
    private final BillCypher bill;

    public BillBossMusic(BillCypher bill) {
        super(ModSounds.BILL_CYPHER_OST1, SoundSource.MUSIC, SoundInstance.createUnseededRandom());
        this.bill = bill;
        this.looping = true;
        this.delay = 0;
        this.volume = 1.0F;
        this.attenuation = SoundInstance.Attenuation.NONE;
        this.relative = true;
        this.x = 0.0D;
        this.y = 0.0D;
        this.z = 0.0D;
    }

    public static void registrar() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            // Bloqueia 100% das músicas de fundo padrão do Minecraft (menu e dentro do mapa)
            client.getMusicManager().stopPlaying();

            if (client.level == null || client.player == null) {
                return;
            }

            List<BillCypher> bills = client.level.getEntitiesOfClass(
                    BillCypher.class,
                    client.player.getBoundingBox().inflate(DISTANCIA_MAXIMA),
                    Entity::isAlive
            );

            if (!bills.isEmpty()) {
                iniciarPara(bills.get(0));
            }
        });
    }

    public static void iniciarPara(BillCypher bill) {
        if (bill == null || ModSounds.BILL_CYPHER_OST1 == null) {
            return;
        }

        if (instanciaAtual != null && !instanciaAtual.isStopped() && instanciaAtual.bill == bill) {
            return;
        }

        if (instanciaAtual != null && !instanciaAtual.isStopped()) {
            instanciaAtual.stop();
        }

        instanciaAtual = new BillBossMusic(bill);
        Minecraft.getInstance().getSoundManager().play(instanciaAtual);
    }

    @Override
    public void tick() {
        LocalPlayer player = Minecraft.getInstance().player;

        if (player == null || this.bill == null || !this.bill.isAlive() || this.bill.isRemoved()
                || this.bill.distanceToSqr(player) > DISTANCIA_MAXIMA * DISTANCIA_MAXIMA) {
            if (instanciaAtual == this) {
                instanciaAtual = null;
            }
            this.stop();
            return;
        }
    }
}