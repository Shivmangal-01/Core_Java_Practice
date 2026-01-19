package InheritanceTask;
class ABC{
    void m1(){
        System.out.println("ABC method");
    }
}
class FirstChild extends ABC {
    void m2(){
        System.out.println("FirstChild method");
    }

}
class SecondChild extends ABC {
    void m3(){
        System.out.println("SecondChild method");
    }
}
public class HierarchicalInheritance5 {
    public static void main(String[] args) {
        FirstChild obj1=new FirstChild();
        obj1.m1(); //parent method
        obj1.m2();//own method

        SecondChild obj2=new SecondChild();
        obj2.m1();//parent method
        obj2.m3();//own method
    }
}
