package InheritanceTask;
class Hierarchical6Parent{
    Hierarchical6Parent(){
        System.out.println("PArent Constructor");
    }
}
class Hierarchical6Child1 extends Hierarchical6Parent{
    void name(String name){
        System.out.println("Name : "+name);
    }
}
class Hierarchical6Child2 extends Hierarchical6Parent{
    void name(String name){
        System.out.println("Name : "+name);
    }
}
public class Hierarchical6 {
    public static void main(String[] args) {
        Hierarchical6Child1 obj=new Hierarchical6Child1();
        obj.name("ABC");
        Hierarchical6Child2 obj2=new Hierarchical6Child2();
        obj2.name("XYZ");
    }
}

