package Abstraction;
abstract  class Demo implements A{
    @Override
    public void test() {
        System.out.println("Test method");
    }

    //here sum() never implemented
}
public class InterfaceRule2  extends Demo{
    @Override
    public int sum(int a, int b) {
        return a+b+200;
    }

    public static void main(String[] args) {
        InterfaceRule2 obj=new InterfaceRule2();
        obj.test();
        System.out.println(obj.sum(10,20));
    }
}
