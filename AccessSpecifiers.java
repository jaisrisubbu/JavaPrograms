package Basics;

public class AccessSpecifiers {

	public void add() {
		System.out.println("public");
	}
	
	private  void add1() {
		System.out.println("private");
	}
	
	 void add2() {
		System.out.println("default");
	}
	
	 protected void add3() {
			System.out.println("protected");
		}
	public static void main(String[] args) {
		AccessSpecifiers obj=new AccessSpecifiers();
		obj.add();
		obj.add1();
		obj.add2();
		obj.add3();
	}
	
	
}
