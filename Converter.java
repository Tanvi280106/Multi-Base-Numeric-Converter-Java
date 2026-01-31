import java.util.Scanner;

public class Converter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("---- Multi-Base Engineering Tool ----");
        System.out.println("1. Binary to Decimal");
        System.out.println("2. Decimal to Binary");
        System.out.println("3. Hexadecimal to Decimal");
        System.out.print("Select an option: ");
        
        String choice = input.nextLine();
        
        try {
            if (choice.equals("1")) {
                System.out.print("Enter Binary: ");
                String bin = input.nextLine();
                System.out.println("Decimal: " + Integer.parseInt(bin, 2));
                
            } else if (choice.equals("2")) {
                System.out.print("Enter Decimal: ");
                int dec = Integer.parseInt(input.nextLine());
                System.out.println("Binary: " + Integer.toBinaryString(dec));
                
            } else if (choice.equals("3")) {
                System.out.print("Enter Hex: ");
                String hex = input.nextLine();
                System.out.println("Decimal: " + Integer.parseInt(hex, 16));
                
            } else {
                System.out.println("Invalid Choice.");
            }
        } catch (Exception e) {
            System.out.println("Error: Invalid input format!");
        }
    }
}