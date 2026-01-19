package operators;

public class DecrementDemo {
    public static void main(String[] args) {
        int a=10;
        System.out.println(a--);//10
        System.out.println(a);//9
        System.out.println(--a);//8
        System.out.println(a--);//8
        System.out.println(a);//7
        System.out.println(a + a--);//14
        System.out.println(a);//6

    }
}
