package mineiros.modid.entity.Bill;

import mineiros.modid.entity.BillCypher;
import mineiros.modid.entity.Bill.attacks.BillAttack;
import net.minecraft.world.entity.LivingEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class BillAttackController {

    private final Random random = new Random();
    private BillAttack lastAttack;

    private final BillCypher bill;
    private final List<BillAttack> attacks = new ArrayList<>();

    private BillAttackState currentState = BillAttackState.IDLE;
    private BillAttack currentAttack;

    private LivingEntity target;
    private int stateTimer;

    public BillAttackController(BillCypher bill) {
        this.bill = bill;
    }

    public void addAttack(BillAttack attack) {
        attacks.add(attack);
    }

    public void tick() {
        if (bill.level().isClientSide()) {
            return;
        }

        switch (currentState) {
            case IDLE -> selectAttack();
            case PREPARING -> tickPreparing();
            case EXECUTING -> tickExecuting();
            case RECOVERING -> tickRecovering();
        }
    }

    private void selectAttack() {
        target = bill.getTarget();

        if (target == null || !target.isAlive()) {
            return;
        }

        List<BillAttack> availableAttacks = new ArrayList<>();

        for (BillAttack attack : attacks) {
            if (attack.canUse(bill, target) && attack != lastAttack) {
                availableAttacks.add(attack);
            }
        }

        if (availableAttacks.isEmpty()) {
            for (BillAttack attack : attacks) {
                if (attack.canUse(bill, target)) {
                    availableAttacks.add(attack);
                }
            }
        }

        if (!availableAttacks.isEmpty()) {
            BillAttack selectedAttack = availableAttacks.get(
                    random.nextInt(availableAttacks.size())
            );

            startAttack(selectedAttack);
        }
    }

    private void startAttack(BillAttack attack) {
        currentAttack = attack;
        currentState = BillAttackState.PREPARING;
        stateTimer = attack.getPreparationTime();

        attack.start(bill, target);
    }

    private void tickPreparing() {
        if (currentAttack == null || !isTargetValid()) {
            reset();
            return;
        }

        if (--stateTimer <= 0) {
            currentState = BillAttackState.EXECUTING;
            stateTimer = currentAttack.getExecutionTime();
        }
    }

    private void tickExecuting() {
        if (currentAttack == null || !isTargetValid()) {
            reset();
            return;
        }

        currentAttack.execute(bill, target);

        if (--stateTimer <= 0) {
            currentAttack.finish(bill, target);
            currentState = BillAttackState.RECOVERING;
            stateTimer = currentAttack.getRecoveryTime();
        }
    }

    private void tickRecovering() {
        if (--stateTimer <= 0) {
            reset();
        }
    }

    private boolean isTargetValid() {
        return target != null && target.isAlive();
    }

    private void reset() {
        currentAttack = null;
        target = null;
        currentState = BillAttackState.IDLE;
        stateTimer = 0;
        lastAttack = currentAttack;
    }

    public BillAttackState getCurrentState() {
        return currentState;
    }

    public BillAttack getCurrentAttack() {
        return currentAttack;
    }
}