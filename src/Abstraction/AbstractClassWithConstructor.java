package Abstraction;
abstract class ABC{
    String name;
    ABC(String name){
        System.out.println("Abstract class constructor");
        System.out.println("Name : "+name);
    }
    abstract void abc();
}
public class AbstractClassWithConstructor extends ABC{
    AbstractClassWithConstructor(){
        super("Java");
        System.out.println("subclass Constructor");
    }

    @Override
    void abc(){
        System.out.println("Abstract method in interface");
    }

}
