package Static;
class Parent{
    static  int sum(int a,int b){
        return a+b;
    }
}
public class MethodHiding extends Parent{
    static int sum(int a,int b){
        return a-b;
    }

    public static void main(String[] args) {
        System.out.println(Parent.sum(10,20));
        System.out.println(MethodHiding.sum(10,20));
    }
}
