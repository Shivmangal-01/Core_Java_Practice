package Constructor;

public class ConstructorChainingDemo {
    ConstructorChainingDemo(){
        System.out.println("Default constructor");

    }
    ConstructorChainingDemo(int a){
        this();
        System.out.println("One argument constructor");
    }
    ConstructorChainingDemo(String name,int a){
        this(10);
        System.out.println("2 argument constructor");
    }

    public static void main(String[] args) {
        ConstructorChainingDemo obj=new ConstructorChainingDemo("Hey",10);

    }
}
