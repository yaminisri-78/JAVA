package operations;

public class Logical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* System.out.println(true&&true);  //AND
		   System.out.println(true&&false);
		   System.out.println(false&&true);
		   System.out.println(false&&false);
		   System.out.println(true||true);  //OR
		   System.out.println(true||false);
		   System.out.println(false||true);
		   System.out.println(false||false);
		   System.out.println(!true);      //NOT
		   System.out.println(!false); */
		
		var a=5;
		var b=2;
		System.out.println((a>b) && (b==2));
		System.out.println((a<b) || (a<10));
		System.out.println(!(a<b));
	}

}
