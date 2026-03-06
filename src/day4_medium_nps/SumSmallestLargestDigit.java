package day4_medium_nps;

import java.util.Scanner;

public class SumSmallestLargestDigit {
	public static int largest(int n) {
		int temp=n;
		int max=0;
		while(temp!=0) {
			int digit=temp%10;
			
			if(digit>max) {
				max=digit;
			}
			temp=temp/10;
		}
		return max;
	}
	public static int smallest(int n) {
		int temp=n;
		int min=9;
		while(temp!=0) {
			int digit=temp%10;
			
			if(digit<min) {
				min=digit;
			}
			temp=temp/10;
		}
		return min;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();
        int largest=largest(num);
       int smallest= smallest(num);
        System.out.println(smallest+largest);
	}
}
/*Enter a number: 12345
6*/