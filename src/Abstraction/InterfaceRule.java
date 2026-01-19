package Abstraction;

public class InterfaceRule implements A{
    @Override
    public void test() {
        System.out.println("Test method of interface");
    }

    @Override
    public int sum(int a, int b) {
        return a+b;
    }

    public static void main(String[] args) {
        InterfaceRule obj=new InterfaceRule();
        System.out.println(obj.sum(10,20));
        obj.test();
    }
}
