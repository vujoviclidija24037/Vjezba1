package gui11;

public class Kurs {

    private String naziv;
    private String tezina;
    private String oblast;
    private int trajanje;
    private String mentor;

    public Kurs(String naziv, String tezina, String oblast, int trajanje, String mentor) {
        this.naziv = naziv;
        this.tezina = tezina;
        this.oblast = oblast;
        this.trajanje = trajanje;
        this.mentor = mentor;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getTezina() {
        return tezina;
    }

    public String getOblast() {
        return oblast;
    }

    public int getTrajanje() {
        return trajanje;
    }

    public String getMentor() {
        return mentor;
    }

    // Oblik zapisa u fajlu
    public String uFajl() {
        return naziv + ";" + tezina + ";" + oblast + ";" + trajanje + ";" + mentor;
    }

    // Oblik prikaza u listi
    @Override
    public String toString() {
        return naziv + " (" + tezina + ", " + oblast + ", " + trajanje + "h, " + mentor + ")";
    }
}
