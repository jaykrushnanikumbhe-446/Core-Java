package Constructor;

import java.util.Scanner;
class Car{
    Car(){
        System.out.println("Constructor.Constructor Created !!!");
    }
}
class Student{
    String Name;
    Student(String Name){
        this.Name= Name;
    }
    void show(){
        System.out.println(Name);
    }
}
class Employees{
    String name;
    int Salary;

    Employees(String name, int Salary){
        this.name=name;
        this.Salary=Salary;
    }

    void show(){
        System.out.println(name);
        System.out.println(Salary);
    }

}
public class Constructor {
    public static void main(String[] args) {
        Scanner cs = new Scanner(System.in);
        Car C = new Car();

        System.out.println("Enter Constructor.Student Name :");
        String Sname = cs.nextLine();

        System.out.println("Enter Constructor.Employee Name:");
        String Ename = cs.nextLine();
        System.out.println("Enter Constructor.Employee Salary: ");
        int Esalary = cs.nextInt();

        System.out.println("All Info:\n");
        Student S = new Student(Sname);
        S.show();
        Employees E = new Employees(Ename,Esalary);
        E.show();

    }
}
