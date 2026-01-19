package InheritanceTask;
class Parent11{
    int byteAddition(byte a,byte b){
        return a+b;
    }
}
class Child11 extends Parent11{
    int shortAddition(short a,short b){
        return a+b;
    }
}
class Child22 extends Parent11{
    int charAddition(char a,char b){
        return a+b;
    }
}
public class Hierarchical8 {
    public static void main(String[] args) {
        Child11 obj=new Child11();
        byte a=10;
        byte b=20;
        System.out.println(obj.byteAddition(a,b));
        short a1=1;
        short b1=2;
        System.out.println(obj.shortAddition(a1,b1));


        Child22 obj2=new Child22();
        System.out.println(obj2.byteAddition(a,b));
        char c='a';
        char d='b';
        System.out.println(obj2.charAddition(c,d));


    }
}
