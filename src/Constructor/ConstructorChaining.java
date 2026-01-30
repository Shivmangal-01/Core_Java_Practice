package Constructor;
class Parent{
    Parent(){
        System.out.println("Parent No-Arg constructor");
    }
}
public class ConstructorChaining  extends Parent{
    ConstructorChaining(String name){
        System.out.println("Child class Parameterized constructor");
        System.out.println(name);
    }

    public static void main(String[] args) {
        ConstructorChaining obj=new ConstructorChaining("Java");

    }
}
