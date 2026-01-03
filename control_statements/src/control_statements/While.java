package control_statements;

public class While {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int factorial = 1;
		int num = 5;
		while (num > 0) {
			factorial *= num;
			num--;
		}
		System.out.println(factorial);

	}

}
