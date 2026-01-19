package inheritance;

public class InheritanceDemo {
    void show(){
        System.out.println("Method in Class A");
    }
}
class B extends InheritanceDemo{
    public static void main(String[] args) {
        B b =new B();
        b.show();
    }
}
