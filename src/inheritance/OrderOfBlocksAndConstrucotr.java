package inheritance;

public class OrderOfBlocksAndConstrucotr {
    OrderOfBlocksAndConstrucotr(){
        System.out.println("Parent class constructor");
    }
    static {
        System.out.println("Parent - static block");
    }
    {
        System.out.println("Parent -Instance block");
    }
}
class ClassB extends OrderOfBlocksAndConstrucotr{
    ClassB(){
        System.out.println("Child class constructor");
    }
    static{
        System.out.println("Child - static block");
    }
    {
        System.out.println("Child -  instance block");
    }

    public static void main(String[] args) {
        ClassB b=new ClassB();

    }

}
