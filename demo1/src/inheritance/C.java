package inheritance;

public class C extends B {

	public C() {
		System.out.println("Const-C");
	}
	
	public C(String s) {
		
		this();
		System.out.println("String-Const-C");	
	}
}
