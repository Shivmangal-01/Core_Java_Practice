package Constructor;
class A2{
    A2(){
        System.out.println("A2 default constructor");
    }
    A2(int a){
        System.out.println("A2 parameterized constructor");
    }
}
class B2 extends A2{
    B2(){
        System.out.println("B2 No-Arg constructor");
    }
    B2(String s){
        System.out.println("B2 parameterized constructor");
    }
}
class ChildOne extends  B2{
    ChildOne(int i){
        System.out.println("ChildOne Parameterized constructor");
    }
}
class ChildTwo extends B2{
    ChildTwo(){
        System.out.println("Child 2 No arg constructor");
    }
}
public class ParameterizedConstructorInHybrid {
    public static void main(String[] args) {
        ChildOne obj1=new ChildOne(100);
        System.out.println("=================================");
        ChildTwo obj2=new ChildTwo();
    }
}
