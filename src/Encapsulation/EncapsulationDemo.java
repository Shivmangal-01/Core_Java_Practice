package Encapsulation;

public class EncapsulationDemo {
    private int id=101;
    private String name="Shiv";

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
class Testing{
    public static void main(String[] args) {
        EncapsulationDemo obj=new EncapsulationDemo();
        obj.setId(120);
        int id=obj.getId();
        System.out.println("Id : "+id);
        obj.setName("Vishu");
        String name=obj.getName();
        System.out.println("Name : "+name);
    }
}
