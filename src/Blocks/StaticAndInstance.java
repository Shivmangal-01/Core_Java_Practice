package Blocks;
class Parent{
    Parent(){
        System.out.println("Parent Constructor");
    }
    static {
        System.out.println("Parent static block");
    }
    {
        System.out.println("Parent instance block");
    }
}
public class StaticAndInstance  extends Parent{
    StaticAndInstance(){
        System.out.println("Child constructor..");
    }
    static {
        System.out.println("Child static block");
    }
    {
        System.out.println("Child instance block");
    }
    public static void main(String[] args) {
        StaticAndInstance obj=new StaticAndInstance();

    }
}
