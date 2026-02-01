package Constructor;
class PrivateConstructorParent{
    private PrivateConstructorParent(){

        System.out.println("private default constructor in parent");
    }

    public static void main(String[] args) {
        PrivateConstructorParent obj=new PrivateConstructorParent();
    }
}
//public class PrivateConstructor extends PrivateConstructorParent{
//    PrivateConstructor(){
//        System.out.println("Private constructor");
//    }
//
//    public static void main(String[] args) {
//        PrivateConstructor obj=new PrivateConstructor();
//
//    }
//}
