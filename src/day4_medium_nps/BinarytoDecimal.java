package day4_medium_nps;

import java.util.Scanner;

public class BinarytoDecimal {
	public static int toDecimal(int binary) {
        int decimal = 0;
        int base = 1;
        
        while (binary != 0) {
            int digit = binary % 10;  
            decimal = decimal + digit * base;
            base = base * 2;          
            binary = binary / 10;     
        }
        return decimal;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number: ");
        int binary = sc.nextInt();
        
        int decimal = toDecimal(binary);
        System.out.println("Decimal representation: " + decimal);

	}

}
