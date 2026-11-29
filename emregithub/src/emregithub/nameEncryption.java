package emregithub;
import java.util.Scanner;
public class nameEncryption {

		  public static void main(String[] args) {
				
		        Scanner input = new Scanner(System.in);
		        System.out.print("Enter your text: ");
		        
		        String isim = input.nextLine();
		        System.out.print("How many characters will be shifted left: ");
		        int n = input.nextInt();
		        
		        boolean gecersizKarakterVar = false;
		        
		        for (int i = 0; i < isim.length(); i++) {
		            char harf = isim.charAt(i);
		            if (harf < 'a' || harf > 'z') {
		                gecersizKarakterVar = true;
		                break;
		            }
		        }
		        
		        if (gecersizKarakterVar) {
		            System.out.println(isim
		                    + " contains character(s) different from lower case English characters");
		        } else {
		            char[] alfabe = {
		                'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j',
		                'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't',
		                'u', 'v', 'w', 'x', 'y', 'z'};
		            
		            String sifreliIsim = "";
		            
		            for (int i = 0; i < isim.length(); i++) {
		                char harf = isim.charAt(i);
		                int harfIndeksi = 0;
		                // Harfin alfabedeki indeksini bulur
		                for (int j = 0; j < alfabe.length; j++) {
		                    if (harf == alfabe[j]) {
		                        harfIndeksi = j;
		                        break;
		                    }
		                }
		                
		                for (int k = 0; k < n; k++) {
		                    if (harfIndeksi == 0) {
		                        harfIndeksi = 25;
		                    } else {
		                        harfIndeksi--;
		                    }
		                }
		                sifreliIsim = sifreliIsim + alfabe[harfIndeksi];
		            }
		            
		            System.out.println("Encrypted version of " + isim + " is:");
		            System.out.println(sifreliIsim);
		        }
		        
				input.close();
				System.out.println("\nPress Enter to continue . . .");
				
		}

	}

