package InheritanceTask;
class AAAA{
    void sum(int a,int b){
        System.out.println("Addition  : "+(a+b));
    }
}
class BBBB extends AAAA{
    void sub(int a,int b){
        System.out.println("Subtraction : "+(a-b) );
    }
}
class CCCC extends AAAA{
    void mul(int a,int b){
        System.out.println("Multiplication : "+(a*b));
    }
}
class DDDD extends AAAA{
    void div(int a,int b){
        System.out.println("Division : "+(a/b));
    }
}
public class Hierarchical10 {
    public static void main(String[] args) {
        DDDD obj=new DDDD();
        obj.sum(1,2);
        obj.div(10,7);
        System.out.println("-----------------------------");

        CCCC obj2=new CCCC();
        obj2.sum(100,200);
        obj2.mul(10,20);
        System.out.println("-----------------------------");

        BBBB obj3=new BBBB();
        obj3.sum(10,250);
        obj3.sub(100,50);
    }
}
