package JavaBasics;

public class SameMethodsInDifferentClasses {
    void m1(){
        System.out.println("Method in class A");
    }

//    public static void main(String[] args) {
//        SameMethodsInDifferentClasses obj=new SameMethodsInDifferentClasses();
//        obj.m1();
//    }
}
class AnotherClass extends SameMethodsInDifferentClasses{
    void m1(){
        super.m1();
        System.out.println("Method in class B");
    }

    public static void main(String[] args) {
        AnotherClass obj2=new AnotherClass();
        obj2.m1();
    }
}
