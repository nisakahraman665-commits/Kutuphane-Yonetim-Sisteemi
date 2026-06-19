import java.util.ArrayList;
import java.util.Scanner;
class Kitap{
	private String kitapAdi;
	private String yazar;
	
	public Kitap(String kitapAdi, String yazar) {
		this.kitapAdi = kitapAdi;
		this.yazar = yazar;
	}
	public String getKitapAdi() {return kitapAdi;}
	public String getYazar() {return yazar;}
}
public class Main {
    public static void main(String[] args) {
        ArrayList<Kitap> kutuphane = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Örnek kitapları listeye ekliyoruz
        kutuphane.add(new Kitap("Nutuk", "Mustafa Kemal Atatürk"));
        kutuphane.add(new Kitap("Simyacı", "Paulo Coelho"));

        while (true) {
            System.out.println("\n--- KÜTÜPHANE YÖNETİM SİSTEMİ ---");
            System.out.println("1. Kitapları Listele");
            System.out.println("2. Yeni Kitap Ekle");
            System.out.println("3. Sistemden Çıkış");
            System.out.print("Seçiminiz: ");
            
            int secim = scanner.nextInt();
            scanner.nextLine(); // Satır atlama hatasını engellemek için temizlik

            if (secim == 1) {
                System.out.println("\n--- Kütüphanedeki Kitaplar ---");
                for (Kitap k : kutuphane) {
                    System.out.println("Kitap: " + k.getKitapAdi() + " | Yazar: " + k.getYazar());
                }
            } else if (secim == 2) {
                System.out.print("Kitap Adı Giriniz: ");
                String ad = scanner.nextLine();
                System.out.print("Yazar Adı Giriniz: ");
                String yazar = scanner.nextLine();
                
                kutuphane.add(new Kitap(ad, yazar));
                System.out.println("Kitap başarıyla kütüphaneye eklendi!");
            } else if (secim == 3) {
                System.out.println("Sistemden çıkılıyor... İyi günler!");
                break;
            } else {
                System.out.println("Geçersiz seçim, tekrar deneyin.");
            }
        }
        scanner.close();
    } // Ana metodun (main) gerçek kapanış kapısı burası
} // Sınıfın (Main) gerçek kapanış kapısı burası