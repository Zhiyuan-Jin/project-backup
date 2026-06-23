package pgdp.saleuine;

import java.math.BigDecimal;

public class WeightOrder extends TradeOrder {
   private final int targetWeight;

    public WeightOrder(int targetWeight) {
        super();
        this.targetWeight = targetWeight;
    }
    @Override
    public String orderType() {
        return "Zielgewicht: " + targetWeight + "g";
    }

    @Override
    public boolean isOrderFulfilled() {
        return getCurrentWeight() >= targetWeight;
    }
}
