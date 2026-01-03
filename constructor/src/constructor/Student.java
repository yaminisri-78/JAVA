package constructor;

public class Student {
	int rollNo;
	String name;
	long phone;
	
	public Student() {
		rollNo = 1;
		name = "Yamini";
		phone = 987654326L;
	}
	
	public Student(int rollNo,String name,long phone) {
		this.rollNo = rollNo;
		this.name = name;
		this.phone = phone;
	}
	
	public Student(int rollNo) {
		this.rollNo = rollNo;
	}
	
	public Student(String name) {
		this.name = name;
	}
	
	public Student(long phone) {
		this.phone = phone;
	}
	
	public Student(int rollNo, String name) {
		this.rollNo = rollNo;
		this.name = name;
	}
	
	public Student(int rollNo,long phone) {
		this.rollNo = rollNo;
		this.phone = phone;
	}
	
	public Student(String name,long phone) {
		this.name = name;
		this.phone = phone;
	}
	
	void display() {
		System.out.println(rollNo);
		System.out.println(name);
		System.out.println(phone);
	}

}
