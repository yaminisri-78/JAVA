package conditional_statements;

import java.util.Scanner;

public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number: ");
		int a = sc.nextInt();
		
		if(a%3==0 && a%5!=0) {
			System.out.println("It is divisible by 3");
		}else if(a%5==0 && a%3!=0) {
			System.out.println("It is divisible by 5");
		}else if(a%3==0 && a%5==0) {
			System.out.println("It is divisible by both");
		}else {
			System.out.println("It is not divisible by both 3 or 5");
		}
		sc.close();
	}

}
