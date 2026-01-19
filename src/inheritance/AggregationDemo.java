package inheritance;
class Department{
    String deptName;
    Department(String deptName){
        this.deptName=deptName;
    }
}
class Employee{
    String empName;
    Department department;
    Employee(String empName,Department department){
        this.empName=empName;
        this.department=department;
    }
    void  display(){
        System.out.println("Employee : "+empName);
        System.out.println("Department : "+department.deptName);
    }
}
public class AggregationDemo {
    public static void main(String[] args) {
        //Department exists independently
        Department dept=new Department("IT");
        //Employee uses department(aggregation)
        Employee emp=new Employee("Rahul",dept);
        emp.display();
    }

}
