package pgdp.upa;

public class Item {
    public Item(String kind) {
        this.kind = kind;
    }

    public Item(String kind, int prise) {
        this.kind = kind;
        this.prise = prise;
    }

    private int prise;
    private String kind;


    public int getPrise() {
        return prise;
    }

    public static int getMostExpensivePrice() {
        int a = 0;
        int[] mostExpensivePrice = new int[1];
        if (mostExpensivePrice == null) {

            return 0;
        } else {
            for (int i = 0; i < mostExpensivePrice.length; i++) {
                if (mostExpensivePrice[i] > mostExpensivePrice[i + 1]) {
                    a = mostExpensivePrice[i];
                }
            }
            return a;
        }
    }


    public String getKind() {
        return kind;
    }

    @Override
    public String toString() {
        return "Item <" + kind + "> costs <" + prise +
                ">";
    }

    public void setPrice(int prise) {
        this.prise = prise;
    }

}
