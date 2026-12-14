public abstract class Gonderi {

    private final String takipNo;
    private String gonderen;
    private String alici;
    private double agirlikKg;

    public Gonderi(String takipNo, String gonderen, String alici, double agirlikKg) {

        if (takipNo == null) {
            throw new IllegalArgumentException("Takip no boş olamaz");
        }

        if (!takipNo.startsWith("KG") || takipNo.length() != 8) {
            throw new IllegalArgumentException("Takip no hatalı");
        }

        if (gonderen == null || gonderen.isBlank()) {
            throw new IllegalArgumentException("Gönderen hatalı");
        }

        if (alici == null || alici.isBlank()) {
            throw new IllegalArgumentException("Alıcı hatalı");
        }

        if (Double.isNaN(agirlikKg) || agirlikKg <= 0 || agirlikKg > 50) {
            throw new IllegalArgumentException("Ağırlık hatalı");
        }

        this.takipNo = takipNo;
        this.gonderen = gonderen;
        this.alici = alici;
        this.agirlikKg = agirlikKg;
    }

    public String getTakipNo() {
        return takipNo;
    }

    public String getGonderen() {
        return gonderen;
    }

    public String getAlici() {
        return alici;
    }

    public double getAgirlikKg() {
        return agirlikKg;
    }

    public abstract double ucretHesapla();

    public abstract int teslimGunu();

    protected double agirlikUcreti(double kgBasinaUcret) {
        return agirlikKg * kgBasinaUcret;
    }

    public double ucretHesapla(double indirimYuzdesi) {

        if (Double.isNaN(indirimYuzdesi) || indirimYuzdesi < 0 || indirimYuzdesi > 50) {
            throw new IllegalArgumentException("İndirim hatalı");
        }

        double ucret = ucretHesapla();
        double indirim = ucret * indirimYuzdesi / 100;

        return ucret - indirim;
    }

    @Override
    public String toString() {
        return takipNo + " " + gonderen + " " + alici + " " + agirlikKg;
    }

    public final void etiketYazdir() {
        System.out.println("--------------------");
        System.out.println("Takip No: " + takipNo);
        System.out.println("Alıcı: " + alici);
        System.out.println("Ücret: " + ucretHesapla());
        System.out.println("Teslim günü: " + teslimGunu());
        System.out.println("--------------------");
    }
}