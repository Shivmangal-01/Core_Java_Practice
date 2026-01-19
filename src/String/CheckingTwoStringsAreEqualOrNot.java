package String;

public class CheckingTwoStringsAreEqualOrNot {
    public static void main(String[] args) {
        String s1="java";
        String s2="JAVA";
        System.out.println("Two strings are equal : "+s1.equalsIgnoreCase(s2)); //checks the content
        String s3="";
        System.out.println("Is string empty "+s3.isEmpty());
        System.out.println("If length is 0 then string is empty : "+s3.length());

        String str="java programming";
        System.out.println("No of characters in the string  : "+str.length());
        System.out.println(str.replace("java","python"));
        System.out.println(str);
        System.out.println(str.charAt(3));//a
        System.out.println(str.charAt(0));//j

        String s5="      hey       how are         you        ";
        System.out.println(s5.trim());//trim() only removes spaces from beginning and ending.




    }

}
