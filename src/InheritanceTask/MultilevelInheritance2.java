package InheritanceTask;
class X{
    void a(String msg){
        System.out.println(msg);
    }
}
class Y extends X{
    void b(String msg){
        System.out.println(msg);
    }
}
public class MultilevelInheritance2 extends Y {
    public static void main(String[] args) {
        MultilevelInheritance2 obj=new MultilevelInheritance2();
        obj.a("Hey");
        obj.b("How are you..?");
    }
}
