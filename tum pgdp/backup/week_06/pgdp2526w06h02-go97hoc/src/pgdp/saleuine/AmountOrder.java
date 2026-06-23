package pgdp.saleuine;

public class AmountOrder extends TradeOrder {
    private final int targetAmountAnchovies;
    private final int targetAmountCrustaceans;
    private final int targetAmountSardines;

    private int currentAmountAnchovies;
    private int currentAmountCrustaceans;
    private int currentAmountSardines;

    public AmountOrder(int targetAmountAnchovies, int targetAmountCrustaceans, int targetAmountSardines) {
        super();
        this.targetAmountAnchovies = targetAmountAnchovies;
        this.targetAmountCrustaceans = targetAmountCrustaceans;
        this.targetAmountSardines = targetAmountSardines;
    }

    public int getTargetAmountAnchovies() {
        return targetAmountAnchovies;
    }

    public int getTargetAmountCrustaceans() {
        return targetAmountCrustaceans;
    }

    public int getTargetAmountSardines() {
        return targetAmountSardines;
    }

    public int getCurrentAmountAnchovies() {
        return currentAmountAnchovies;
    }

    public int getCurrentAmountCrustaceans() {
        return currentAmountCrustaceans;
    }

    public int getCurrentAmountSardines() {
        return currentAmountSardines;
    }

    @Override
    public String orderType() {
        return "Anzahl: [" + targetAmountAnchovies + ","
                + targetAmountCrustaceans + ","
                + targetAmountSardines + "]";
    }
}