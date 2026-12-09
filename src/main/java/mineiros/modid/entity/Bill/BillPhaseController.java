package mineiros.modid.entity.Bill;

import mineiros.modid.entity.BillCypher;

public class BillPhaseController {

    private final BillCypher bill;

    private BillPhase currentPhase;

    public BillPhaseController(BillCypher bill) {
        this.bill = bill;
        this.currentPhase = BillPhase.fromHealth(
                bill.getHealth(),
                bill.getMaxHealth()
        );
    }

    public boolean update() {
        BillPhase newPhase = BillPhase.fromHealth(
                bill.getHealth(),
                bill.getMaxHealth()
        );

        if (newPhase != currentPhase) {
            currentPhase = newPhase;
            return true;
        }

        return false;
    }

    public BillPhase getCurrentPhase() {
        return currentPhase;
    }
}