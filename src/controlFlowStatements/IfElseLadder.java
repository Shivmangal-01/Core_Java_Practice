package controlFlowStatements;

public class IfElseLadder {
    public static void main(String[] args) {
        int marks=92;
        if(marks>=90 && marks<=100 ){
            System.out.println("Distinction");
        } else if (marks>=75 && marks<90) {
            System.out.println("First class");
        } else if (marks >=50 && marks<75) {
            System.out.println("Second class");
        }else if(marks>=35 && marks<50){
            System.out.println("Pass");
        } else if (marks<35) {
            System.out.println("FAIL");
        }
    }
}
