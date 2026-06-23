package pgdp.upa;

public class Penguin {
    public Penguin() {
    }
    static int i = 0;
    public int getStones() {
        return i;
    }
    public void findStones(int amount) {
        i++;
    }

    public void findItem(Item item) {
i++;
    }

    public boolean loseItem() {

        return false;
    }

    public String currentItemKind() {
        return null;
    }

    public int netWorth() {
        return i;
    }

    public boolean tradeWith(Penguin penguin) {

        return false;
    }
}
