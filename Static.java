package Basics;

public class Static {

	public static void add() {                                    //static
		System.out.println("static void without parametarized");
	}
	
	public static int  add1(int b) {                                    //static without void
		System.out.println("static void with parametarized");
		return b;
	}
	
	public static int add2(int a) {                                 //nonvoid with static
		System.out.println("static nonvoid with parametarized:"+ " "  + a);
		return a;
				
	}
	
	public static void add3() {                                 //void with static
		System.out.println("static nonvoid without parametarized");
		
				
	}
	public static void main(String[] args) {
		Static.add();
		Static.add1(20);
		Static.add2(20);
		Static.add3();
		
	}
	
	
}
