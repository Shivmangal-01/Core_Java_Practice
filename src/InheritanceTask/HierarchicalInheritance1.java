package InheritanceTask;
class AA1{
    AA1(){
        System.out.println("AA1 Constructor");
    }
}
class BB1 extends AA1{
    BB1(){
        System.out.println("BB1 Constructor");
    }
}
class BB2 extends AA1{
    BB2(){
        System.out.println("BB2 Constructor");
    }
}
public class HierarchicalInheritance1 {
    public static void main(String[] args) {
        BB1 obj=new BB1();
        BB2 obj2=new BB2();
    }
}
