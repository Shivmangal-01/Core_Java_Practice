package InheritanceTask;
class Hybrid6GrandParent{
    Hybrid6GrandParent(){
        System.out.println("Grandparent method");
    }
}
class Hybrid6Parent{
    Hybrid6Parent(){
        System.out.println("Parent method");
    }
}
class Hybrid6Child1 extends Hybrid6Parent{
    Hybrid6Child1(){
        System.out.println("Child-1 constructor");
    }
}
class Hybrid6Child2 extends Hybrid6Parent{
    Hybrid6Child2(){
        System.out.println("Child-2 constructor");
    }
}
public class Hybrid6 {
    public static void main(String[] args) {
        Hybrid6Child1 obj=new Hybrid6Child1();
        Hybrid6Child2 obj2=new Hybrid6Child2();

    }
}
