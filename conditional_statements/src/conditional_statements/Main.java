package conditional_statements;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) { //if-else
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your age: ");
		int age = sc.nextInt();
		
		if(age>18) {
			System.out.println("Adult");
		} else {
			System.out.println("Not Adult");
		}
		sc.close();
	}

}
