package InheritanceTask;
class Hybrid10PArent{
    Hybrid10PArent(){
        System.out.println("Constructor");
    }
}
class Hybrid10Child extends Hybrid10PArent{
    void printingName(String name){
        System.out.println("Name : "+name);
    }
}
class Hybrid10GrandChild extends Hybrid10Child{
    void PrintingAge(int age){
        System.out.println("Age : "+age);
    }
}
class Hybrid10GrandChild2 extends Hybrid10Child{
    void address(String add){
        System.out.println("Address : "+add);
    }
}
public class Hybrid10 {
    public static void main(String[] args) {
        Hybrid10GrandChild2 obj=new Hybrid10GrandChild2();
        obj.printingName("Shiv");
        obj.address("Pune");

        Hybrid10GrandChild obj2=new Hybrid10GrandChild();
        obj2.printingName("XYZ");
        obj2.PrintingAge(101);
    }
}
