
public class MultipleStatic {
	static {
		System.out.println("Static Block 1");
	}
	
	static {
		System.out.println("Static Block 2");
	}
	
	{
		System.out.println("Non Static Block 1");
	}
	
	{
		System.out.println("Non Static Block 2");
	}

}
