public class EkspresGonderi extends Gonderi {

    private boolean ayniGun;

    public EkspresGonderi(String takipNo, String gonderen, String alici, double agirlikKg, boolean ayniGun) {
        super(takipNo, gonderen, alici, agirlikKg);
        this.ayniGun = ayniGun;
    }

    public boolean isAyniGun() {
        return ayniGun;
    }

    @Override
    public double ucretHesapla() {

        double ucret = 70 + agirlikUcreti(12);

        if (ayniGun == true) {
            ucret = ucret + 50;
        }

        return ucret;
    }

    @Override
    public int teslimGunu() {

        if (ayniGun == true) {
            return 0;
        } else {
            return 1;
        }
    }

    @Override
    public String toString() {
        return super.toString() + " Aynı gün: " + ayniGun;
    }
}