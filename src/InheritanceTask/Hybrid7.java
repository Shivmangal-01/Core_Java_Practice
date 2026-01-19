package InheritanceTask;
class XX{

}
class YY extends XX{
    int sum(int a,int b){
        return a+b;
    }
}
class ZZ extends YY{
    int sub(int a,int b){
        return a-b;
    }
}
class ZZ1 extends ZZ{

}
public class Hybrid7  extends ZZ{
    public static void main(String[] args) {
        Hybrid7 obj=new Hybrid7();
        System.out.println(obj.sum(10,5));
        System.out.println(obj.sub(10,5));

    }
}
