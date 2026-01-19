package Constructor;

public class InitializingInstanceVariables {
    String  name;
    int age;
    //first way
     public InitializingInstanceVariables(String name,int age){
        this.name=name;
        this.age=age;
         System.out.println("your name is "+name +" and you are "+ age +" years old");
    }

    //second way
//    InitializingInstanceVariables(String s,int a){
//         name=s;
//         age=a;
//    }

    public static void main(String[] args) {
        InitializingInstanceVariables obj=new InitializingInstanceVariables("shiv",24);

    }
}
