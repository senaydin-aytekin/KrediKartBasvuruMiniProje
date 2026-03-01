import java.util.Scanner;

public class KrediKartıBasvuruMiniProje {

			public static void main(String[] args) {
				Scanner scanner = new Scanner(System.in);

		        // Kullanıcıdan verileri al
		        System.out.print("Yaşınızı girin: ");
		        int yas = scanner.nextInt();

		        System.out.print("Gelir durumunuzu girin (dusuk/orta/ust): ");
		        String gelir = scanner.next();

		        System.out.print("Kredi skorunuzu girin: ");
		        int krediSkoru = scanner.nextInt();

		        // Başvuru değerlendirme
		        if (yas < 18) {
		            System.out.println("Kredi kartı başvurunuz reddedildi: 18 yaşından küçüksünüz.");
		        } else if (yas >= 18) {
		            if (gelir.equalsIgnoreCase("ust") || gelir.equalsIgnoreCase("orta")) {
		                System.out.println("Kredi kartı başvurunuz onaylandı!");
		            } else if (gelir.equalsIgnoreCase("dusuk")) {
		                if (krediSkoru >= 700) {
		                    System.out.println("Kredi kartı başvurunuz onaylandı!");
		                } else {
		                    System.out.println("Kredi kartı başvurunuz reddedildi: kredi skorunuz düşük.");
		                }
		            }
		        }

		        // VIP kontrolü
		        if (yas > 60 && krediSkoru > 800) {
		            System.out.println("Tebrikler! Size özel VIP kredi kartı teklifi sunulmuştur.");
		        }

		        scanner.close();
		    
	}

}
