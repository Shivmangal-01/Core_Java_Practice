package Abstraction;

public interface InterfaceDemo {
    int a=100; //internally treated as public static final
    void test();  //abstract by default
    static void m1(){
        System.out.println("Static method in interface");
    }
}
