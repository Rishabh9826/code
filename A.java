package mypack;   // declare package

public class A {
    public void display() {
        System.out.println("Hello from class A");
    }
}
package otherpack;   // another package

import mypack.A;     // import class A from mypack

public class B {
    public static void main(String[] args) {
        A obj = new A();      // create object of A
        obj.display();        // call method
    }
}
