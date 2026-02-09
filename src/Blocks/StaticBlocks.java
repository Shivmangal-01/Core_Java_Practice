package Blocks;

public class StaticBlocks {
    static String collegeName;
    static {
        collegeName="XYZ";
        System.out.println("Static block executed");
    }

    public static void main(String[] args) {
        System.out.println("Main method executed");
        System.out.println("College name : "+collegeName);

    }
    static{
        System.out.println("Another Static block...");
    }
}
