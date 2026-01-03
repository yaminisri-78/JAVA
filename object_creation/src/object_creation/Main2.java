package object_creation;

public class Main2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student2 s1 = new Student2();
		s1.roll= 101;
		s1.name= "Yamini";
		s1.age=22;
		s1.phone = 9876548788L;
		s1.marks=89;
		s1.percentage=80;
		System.out.println("The student details are: ");
		s1.display();
		System.out.println();
		
		Student2 s2 = new Student2();
		s2.roll= 102;
		s2.name= "Sri";
		s2.age=24;
		s2.phone = 8643456987L;
		s2.marks=95;
		s2.percentage=90;
		System.out.println("The student details are: ");
		s2.display();
	}

}
