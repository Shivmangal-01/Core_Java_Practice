package Constructor;

public class ConstructorDemo {
    ConstructorDemo(){
        System.out.println("Zero argument constructor...");
    }
    ConstructorDemo(int a){
        System.out.println("One argument constructor");
    }
    ConstructorDemo(int a,int b){
        System.out.println("Two argument constructor");
    }

    public static void main(String[] args) {
        ConstructorDemo obj=new ConstructorDemo();//calling default constructor
        ConstructorDemo obj2=new ConstructorDemo(10);//calling single argument constructor
        ConstructorDemo obj3=new ConstructorDemo(10,20);//calling two argument constructor
    }
}
