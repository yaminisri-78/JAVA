package this_keyword;

class Customer {
	private int cid;
	private String name;
	private int phone;
	
	Customer(int cid, String name, int phone) {
		this.cid = cid;
		this.name = name;
		this.phone = phone;
	}

	public int getCid() {
		return cid;
	}

	public String getName() {
		return name;
	}


	public int getPhone() {
		return phone;
	}

	
}
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Customer c1 = new Customer(101,"Yamini",123456);
		System.out.println(c1.getCid());
		System.out.println(c1.getName());
		System.out.println(c1.getPhone());

	}

}
