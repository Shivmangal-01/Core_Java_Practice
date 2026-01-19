package ArrayTask;
import java.util.*;
public class ConvertingArrayToArrayList {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5};
        ArrayList<Integer>list=new ArrayList<>();
        for(Integer i:arr){
            list.add(i);
        }
        //ArrayList
        System.out.println(list);


        String []arr2={"A","B","C"};
        ArrayList<String> li=new ArrayList<>(Arrays.asList(arr2));
        System.out.println(li);


    }
}
