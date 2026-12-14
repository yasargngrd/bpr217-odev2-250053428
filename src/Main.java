public class Main {

    public static void main(String[] args) {

        System.out.println("BPR217 Ödev 2 | Yaşar Güngördü | 250053428");

        Gonderi[] gonderiler = new Gonderi[6];

        gonderiler[0] = new StandartGonderi("KG000001", "Ali", "Ahmet", 2);
        gonderiler[1] = new StandartGonderi("KG000002", "Mehmet", "Ayşe", 5);

        gonderiler[2] = new EkspresGonderi("KG000003", "Can", "Ece", 2, true);
        gonderiler[3] = new EkspresGonderi("KG000004", "Mert", "Zeynep", 4, false);

        gonderiler[4] = new SogukZincirGonderi("KG000005", "Burak", "Elif", 3, -10);
        gonderiler[5] = new SogukZincirGonderi("KG000006", "Emre", "Deniz", 5, 4);

//        gonderiler[6] = new UluslararasiGonderi("KG000007", "Ali", "John", 4, "Almanya", 100);
//        gonderiler[7] = new UluslararasiGonderi("KG000008", "Ahmet", "David", 6, "İngiltere", 150);

        double toplamCiro = 0;
        double toplamGun = 0;
        double enPahaliUcret = 0;
        String enPahaliTakipNo = "";

        for (int i = 0; i < gonderiler.length; i++) {

            gonderiler[i].etiketYazdir();

            double ucret = gonderiler[i].ucretHesapla();

            toplamCiro = toplamCiro + ucret;
            toplamGun = toplamGun + gonderiler[i].teslimGunu();

            if (ucret > enPahaliUcret) {
                enPahaliUcret = ucret;
                enPahaliTakipNo = gonderiler[i].getTakipNo();
            }
        }

        double ortalama = toplamGun / gonderiler.length;

        System.out.println("Toplam ciro: " + toplamCiro);
        System.out.println("En pahalı gönderi: " + enPahaliTakipNo);
        System.out.println("Ortalama teslim günü: " + ortalama);

        int ayniGunSayisi = 0;

        for (int i = 0; i < gonderiler.length; i++) {

            if (gonderiler[i] instanceof EkspresGonderi) {

                EkspresGonderi ekspres = (EkspresGonderi) gonderiler[i];

                if (ekspres.isAyniGun() == true) {
                    ayniGunSayisi = ayniGunSayisi + 1;
                }
            }
        }

        System.out.println("Aynı gün gönderi sayısı: " + ayniGunSayisi);

        double indirimliUcret = gonderiler[0].ucretHesapla(15);

        System.out.println("İndirimli ücret: " + indirimliUcret);

        // Gonderi gonderi = new Gonderi("KG000009", "Ali", "Ayşe", 2.0);
    }
}