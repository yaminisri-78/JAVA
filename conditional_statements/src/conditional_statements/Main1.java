package conditional_statements;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your Age: ");
		int age = sc.nextInt();
		
		if(age>=0 && age <= 18) {
			System.out.println("Junior");
		} else if(age > 18 && age < 60) {
			System.out.println("Adult");
		}else if(age >= 60) {
			System.out.println("Senior");
		}else {
			System.out.println("Invalid Age");
		}
		sc.close();
	}

}
