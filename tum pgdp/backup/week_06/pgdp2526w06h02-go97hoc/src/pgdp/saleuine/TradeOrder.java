package pgdp.saleuine;

import java.math.BigDecimal;

public class TradeOrder {
	// TODO
    private BigDecimal totalCost;
    private int currentWeight;

    public TradeOrder() {
        this.totalCost = BigDecimal.valueOf(0);
        this.currentWeight = 0;
    }

    public BigDecimal getTotalCost() {
        return totalCost;
    }

    public void setTotalCost(BigDecimal totalCost) {
        this.totalCost = totalCost;
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(int currentWeight) {
        this.currentWeight = currentWeight;
    }

    public boolean isOrderFulfilled() {
        return currentWeight > 0;
    }
    public String orderType() {
        return "Einzeln";
    }

    @Override
    public String toString() {
        return "Die Bestellung(" + orderType() + ") hat ein Gesamtgewicht von "
                + currentWeight + "g und kostet " + totalCost + "PD.";
    }
}
