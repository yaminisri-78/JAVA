package constructor;

public class Main {

	public static void main(String[] args) {
		
		Student s = new Student();
		s.display();
		System.out.println("----------");
		
		Student s1 = new Student(2,"Sri",7654456);
		s1.display();
		System.out.println("----------");

		Student s2 = new Student(3);
		s2.display();
		System.out.println("----------");

		Student s3 = new Student("Rani");
		s3.display();
		System.out.println("----------");

		Student s4 = new Student(23456543);
		s4.display();
		System.out.println("----------");

		Student s5 = new Student(4,"Vani");
		s5.display();
		System.out.println("----------");

		Student s6 = new Student(5,8765456);
		s6.display();
		System.out.println("----------");

		Student s7 = new Student("Janu",4567653);
		s7.display();
		System.out.println("----------");

	}

}
