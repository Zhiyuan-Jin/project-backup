package pgdp.upa;

public class Bakery {

    private Cake[] cakes;

    public Bakery(Cake[] cakes) {
        this.cakes = cakes;
    }

    public Cake[] getCakes() {
        return cakes;
    }

    public void setCakes(Cake[] cakes) {
        this.cakes = cakes;
    }

    public Cake findMostPracticalCake() {

        if (cakes.length == 0) {
            return null;
        } else {
            Cake[] a = new Cake[cakes.length];
            return null;
        }
    }

    public Cake findBetterCake(Cake option1, Cake option2, int numberOfEaters) {
        if (option1.waste(option1.getNumberOfPieces()) > option2.waste(option2.getNumberOfPieces())) {
            return option2;
        } else{return option1;}
    }


public Cake findCakeFor(int numberOfEaters) {
    if (cakes.length == 0) {
        return null;

    } else {


    }
    return null;

}
}
