package Blocks;

public class InstanceBlockDemo {
    InstanceBlockDemo(){
        System.out.println("Constructor demo.....");
    }
    {
        System.out.println("Insatnce  block-1");
    }
    {
        System.out.println("Instance block -2");
    }
    static {
        System.out.println("Static block");
    }

    public static void main(String[] args) {
        InstanceBlockDemo obj=new InstanceBlockDemo();
    }
}
