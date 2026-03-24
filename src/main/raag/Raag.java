package main.raag;

public class Raag {

    private String raagNaam;

    private int[] aroh;   // ascending notes
    private int[] avroh;  // descending notes

    public Raag(String raagNaam, int[] aroh, int[] avroh) {

        this.raagNaam = raagNaam;
        this.aroh = aroh;
        this.avroh = avroh;
    }

    public String getRaagNaam() {
        return raagNaam;
    }

    public int[] getAroh() {
        return aroh;
    }

    public int[] getAvroh() {
        return avroh;
    }
}
