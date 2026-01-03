package conditional_statements;
import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your nationality");
		String nationality = sc.nextLine();
		
		switch (nationality) {
		case "Indian": {
			System.out.println("Enter your age");
			int age = sc.nextInt();
			if (age > 18) {
				System.out.println("Eligible to Vote");
			} else {
				System.out.println("Not Eligible to Vote");
			}
		}
		break;
		default:
			System.out.println("Not Eligible because you are not Indian");
		}
		sc.close();

	}

}
