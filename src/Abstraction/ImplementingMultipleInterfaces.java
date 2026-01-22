package Abstraction;
interface AA1{
    void a();
}
interface B{
    void b();
}
interface  C{
    void c();
}
public class ImplementingMultipleInterfaces implements AA1,B,C{
    @Override
    public void a() {
        System.out.println("Interface AA1 method");
    }

    @Override
    public void b() {
        System.out.println("Interface B method");
    }

    @Override
    public void c() {
        System.out.println("Interface C method");
    }

    public static void main(String[] args) {
        ImplementingMultipleInterfaces obj=new ImplementingMultipleInterfaces();
        obj.a();
        obj.b();
        obj.c();
    }
}
