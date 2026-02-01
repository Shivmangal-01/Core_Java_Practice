package Constructor;
class ParentConstructorChainingTest{
    ParentConstructorChainingTest(){

        System.out.println("No- arg constructor parent");
    }
    ParentConstructorChainingTest(int a,String s){
        this();
        System.out.println("2-arg constructor parent");
    }
}
public class ConstructorChainingTest extends ParentConstructorChainingTest {
    ConstructorChainingTest(){
        this(1,2);
        System.out.println("No-arg constructor child");
    }
    ConstructorChainingTest(int a,int b){
        super(1,"java");
        System.out.println("2 arg constructor child");
    }

    public static void main(String[] args) {
        ConstructorChainingTest obj=new ConstructorChainingTest();
    }
}
