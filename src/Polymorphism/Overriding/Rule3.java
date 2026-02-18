package Polymorphism.Overriding;
//Rule-3 : Return type must be same for both parent class method and child class method - in case of primitive datatype
class Rule3PArent{
    void show(){
        System.out.println("PArent show method");
    }
}
public class Rule3 extends Rule3PArent {
    @Override
    void show() {
        System.out.println("Child show method");
    }

    public static void main(String[] args) {
        Rule3 obj=new Rule3();
        obj.show();
    }
}
