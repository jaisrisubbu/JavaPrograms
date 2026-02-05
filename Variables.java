package Basics;

public class Variables {
 
	 //static variable
//	static int a=10;
//	static Integer b=20;
	
	//instance variable
	Integer a=10;
	int b=10;
	
	public static void main(String[] args) {
//		System.out.println(Variables.a);   //static variable by using class name
//		System.out.println(Variables.b);
		Variables obj=new Variables();
//		System.out.println(obj.a);   //instance variable by using obj name  
//		System.out.println(obj.b);
		
		//local variable
		int a=10;
		Integer b=20;
		System.out.println(a);
		System.out.println(b);
	
	}
	
}
