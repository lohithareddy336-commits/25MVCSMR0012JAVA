package labprograms.StackHeapDemo02;

class Employee{

    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    void display(){
        System.out.println("id:"+id);
        System.out.println("Name:"+ name);
        System.out.println("salary:"+salary);
        System.out.println("--------------------------------------------------------------");
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {
        Employee e1=new Employee(1,"meghana",90000);
        Employee e2=new Employee(2,"lohitha",850000);
        Employee e3=new Employee(3,"indu",80000);

        e1.display();
        e2.display();
        e3.display();

    }
}