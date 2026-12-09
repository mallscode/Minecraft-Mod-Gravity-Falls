package mineiros.modid.entity.Bill.attacks;

import mineiros.modid.entity.BillCypher;
import net.minecraft.world.entity.LivingEntity;

public interface BillAttack {

    String getName();

    int getPreparationTime();

    int getExecutionTime();

    int getRecoveryTime();

    boolean canUse(BillCypher bill, LivingEntity target);

    void start(BillCypher bill, LivingEntity target);

    void execute(BillCypher bill, LivingEntity target);

    void finish(BillCypher bill, LivingEntity target);
}