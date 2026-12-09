package mineiros.modid.entity.Bill;

public enum BillPhase {

    PHASE_ONE,
    PHASE_TWO,
    PHASE_THREE;

    public static BillPhase fromHealth(float health, float maxHealth) {
        if (maxHealth <= 0) {
            return PHASE_THREE;
        }

        float healthPercentage = health / maxHealth;

        if (healthPercentage > 0.65f) {
            return PHASE_ONE;
        }

        if (healthPercentage > 0.30f) {
            return PHASE_TWO;
        }

        return PHASE_THREE;
    }
}