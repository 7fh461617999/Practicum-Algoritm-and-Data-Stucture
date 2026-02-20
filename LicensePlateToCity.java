import java.util.Scanner;

public class LicensePlateToCity {
    
    static char[] CODE = {'A', 'B', 'D', 'E', 'F', 'G', 'H', 'L', 'N', 'T'};
    
    static String[][] KOTA = {
        {"BANTEN"},        // A
        {"JAKARTA"},       // B
        {"BANDUNG"},       // D
        {"CIREBON"},       // E
        {"BOGOR"},         // F
        {"PEKALONGAN"},    // G
        {"SEMARANG"},      // H
        {"SURABAYA"},      // L
        {"MALANG"},        // N
        {"TEGAL"}          // T
    };
    
    public static String findCityByCode(char code) {
        for (int i = 0; i < CODE.length; i++) {
            if (CODE[i] == code) {
                return KOTA[i][0];
            }
        }
        return "Code not found";
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== LICENSE PLATE TO CITY NAME ===");
        System.out.print("Enter license plate code: ");
        String codeInput = input.nextLine().toUpperCase();
        
        if (codeInput.length() > 0) {
            char code = codeInput.charAt(0);
            String city = findCityByCode(code);
            System.out.println("License plate code " + code + ": " + city);
        } else {
            System.out.println("No input provided");
        }
        
        // Display all codes and cities for reference
        System.out.println("\n=== REFERENCE ===");
        for (int i = 0; i < CODE.length; i++) {
            System.out.println(CODE[i] + " : " + KOTA[i][0]);
        }
    }
}