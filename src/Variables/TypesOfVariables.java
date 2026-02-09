package Variables;

import java.lang.reflect.Type;

public class TypesOfVariables {
    int a=10; //instance variable
    static int b=100;
    void m1(){
        String name="Abc"; //local Variable
        System.out.println("Local variable : "+name);
        System.out.println("Static variable : "+b);
        System.out.println("Instance variable : "+a);
        System.out.println("===================================");
    }
    static  void staticMethod(){
        System.out.println("Static variable : "+b);
        //instance variables needs an object to access
        TypesOfVariables obj=new TypesOfVariables();
        System.out.println("Instance variable : "+obj.a);
    }

    public static void main(String[] args) {
        TypesOfVariables obj=new TypesOfVariables();
        obj.m1();
        //we can access static variables with class name no need to create object
        staticMethod();
    }
}
