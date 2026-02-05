package Basics;

public class Upcastingnddown extends Child {
	public void child2() {
		System.out.println("no1");
	}
public static void main(String[] args) {
	
    Child a=new Upcastingnddown();
    a.child1();
//    
//    Upcastingnddown a1=(Upcastingnddown)new Child();
//    a1.child1();
//    a1.child2();
    
	
	
	}
}
