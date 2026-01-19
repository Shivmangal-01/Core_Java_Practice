package ArrayTask;

public class ArrayContainsElement {
    public static void main(String[] args) {
        int []arr={10,15,20,25,30,35,40};
        int element=40;
        boolean val=false;
        for(int i=0;i<arr.length;i++){
            if (arr[i]==element) {
                val=true;
            }
        }
        if(val==true){
            System.out.println("array contains this element");
        }else {
            System.out.println("array does not contain this element");
        }
    }
}
