package oops_Concepts;


class Parent123 {
    public final void child3(int a, int b) {
        System.out.println("Parent123: " + a + ", " + b);
    }
}

class Father123 extends Parent123 {   //If we make father123 as final we cannot inherit the properties of this class to final keyword calss.
 
    public final void child3() {
        System.out.println("Trying to override - Not allowed in finalkeyword class");
    }

    // Overloading final method - allowed
    public void child3(int a, int b, int c) {
        System.out.println("Overloaded in Father123: " + a + ", " + b + ", " + c);
    }
}
public class FinalKeyword extends Father123{
	// Overriding final method - not allowed, will cause compile-time error
   /* public final void child3() {
        System.out.println("Trying to override - Not allowed!");
    }
 */
    public static void main(String[] args) {
        final int a = 20;
        System.out.println("Final variable: " + a);

        FinalKeyword f = new FinalKeyword();
        f.child3(); // Calls final method from FinalKeyword
        f.child3(20, 50);
        f.child3(20, 20, 20);
        
    }
}
