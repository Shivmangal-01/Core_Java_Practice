package Blocks;

public class HowManyTimesInstanceBlockExecuted {
    static {
        System.out.println("Static block -1");
    }
    static {
        System.out.println("static block -2");
    }
    {
        System.out.println("Instance block -1");
    }
    {
        System.out.println("Instance block -2");
    }

    public static void main(String[] args) {
        HowManyTimesInstanceBlockExecuted obj=new HowManyTimesInstanceBlockExecuted();
        HowManyTimesInstanceBlockExecuted obj2=new HowManyTimesInstanceBlockExecuted();
    }
}
