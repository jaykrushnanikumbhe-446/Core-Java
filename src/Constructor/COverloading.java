package Constructor;

class Employee{
    String name;
    int Salary;

    Employee(String name){
        this.name=name;
        System.out.println(name);
    }

    //Now Overloading

    Employee(String name,int Salary){
        this.name=name;
        this.Salary = Salary;
    }
    void Show(){
        System.out.println(name);
        System.out.println(Salary);
    }
}
public class COverloading {
    public static void main(String[] args) {

        Employee E = new Employee("Pranav");

        System.out.println("Overloaded !!");
        Employee E2 = new Employee("Jay",1000000);
        E2.Show();
    }
}
