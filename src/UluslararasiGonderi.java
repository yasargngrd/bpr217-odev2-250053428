public class UluslararasiGonderi extends Gonderi {

    private String ulke;
    private double gumrukBedeli;

    public UluslararasiGonderi(String takipNo, String gonderen, String alici, double agirlikKg, String ulke, double gumrukBedeli) {
        super(takipNo, gonderen, alici, agirlikKg);

        if (ulke == null || ulke.isBlank()) {
            throw new IllegalArgumentException("Ülke boş olamaz");
        }

        if (Double.isNaN(gumrukBedeli) || gumrukBedeli < 0) {
            throw new IllegalArgumentException("Gümrük bedeli hatalı");
        }

        this.ulke = ulke;
        this.gumrukBedeli = gumrukBedeli;
    }

    @Override
    public double ucretHesapla() {
        double ucret = 150 + agirlikUcreti(25) + gumrukBedeli;
        return ucret;
    }

    @Override
    public int teslimGunu() {
        return 7;
    }

    @Override
    public String toString() {
        return super.toString() + " Ülke: " + ulke + " Gümrük: " + gumrukBedeli;
    }
}