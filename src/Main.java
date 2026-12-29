
import java.util.Scanner;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean devam = true;

        do {
            menuGoster();

            String secim = islemSec();

            BigDecimal sayi1 = sayiAl("Birinci sayiyi girin: ");
            BigDecimal sayi2 = sayiAl("Ikinci sayiyi girin: ");

            BigDecimal sonuc = hesapla(secim, sayi1, sayi2);

            if (sonuc != null) {
                System.out.println("------------------");
                System.out.println("Sonuc: " + sonuc);
            }

            devam = tekrarSor();

        } while (devam);

        System.out.println("Program kapatiliyor...");
    }

    // Menü gösterme metodu
    static void menuGoster() {

        System.out.println("\nJAVA HESAP MAKINESI");
        System.out.println("------------------");

        System.out.println("1 - Toplama");
        System.out.println("2 - Cikarma");
        System.out.println("3 - Carpma");
        System.out.println("4 - Bolme");
    }

    // İşlem seçimini kontrol etme metodu
    static String islemSec() {

        while (true) {

            System.out.print("Islem secin: ");
            String secim = scanner.nextLine();

            if (secim.equals("1") || secim.equals("2") ||
                    secim.equals("3") || secim.equals("4")) {

                return secim;
            }

            System.out.println("Gecersiz islem! 1-4 arasinda secim yapin.");
        }
    }

    // Kullanıcıdan geçerli sayı alma metodu
    static BigDecimal sayiAl(String mesaj) {

        while (true) {

            System.out.print(mesaj);

            try {
                return new BigDecimal(scanner.nextLine());
            }
            catch (NumberFormatException e) {
                System.out.println("Hatali giris! Tekrar sayi girin.");
            }
        }
    }

    // Hesaplama metodu
    static BigDecimal hesapla(String secim, BigDecimal sayi1,
                              BigDecimal sayi2) {

        switch (secim) {

            case "1":
                return sayi1.add(sayi2);

            case "2":
                return sayi1.subtract(sayi2);

            case "3":
                return sayi1.multiply(sayi2);

            case "4":
                if (sayi2.compareTo(BigDecimal.ZERO) == 0) {
                    System.out.println("Hata: Sifira bolme yapilamaz!");
                    return null;
                }

                return sayi1.divide(sayi2, 2, RoundingMode.HALF_UP);

            default:
                return null;
        }
    }

    // Tekrar işlem yapma metodu
    static boolean tekrarSor() {

        while (true) {

            System.out.print("\nTekrar islem yapmak ister misiniz? (E/H): ");

            String cevap = scanner.nextLine().trim();

            if (cevap.equalsIgnoreCase("E")) {
                return true;
            }
            else if (cevap.equalsIgnoreCase("H")) {
                return false;
            }
            else {
                System.out.println("Hatali secim! Lutfen E veya H girin.");
            }
        }
    }
}
