package Variables;

public class IdentifierRules {
    public static void main(String[] args) {
        //1. Cannot start with digits
        int abc1=10;
        //int 10abc=10;  //C.E Identifier expected not a statement

        //2.allowed only alphanumeric characters and _ and $
        int abc4$=10;
        int _abc=20;
        //int abc#=20;    //C.E Illegal character

        //3.reserved words can not use as identifiers
        //int int a=20;  //C.E Identifier expected

        //4.we can use class name and interface name as identifier but it is not recomended.
        int String=25;
        System.out.println(String);

        //5.Case sensitive
        int a=10;
        int A=20;
        System.out.println(a);
        System.out.println(A);

        //no length limit for variable name but it must be meaningful and readalbe


    }
}
