package oopfundamentals;

public class EmployeeDemo {
    public static void main(String[] args){
        //creating independent objs
        Employee emp1=new Employee();
        Employee emp2=new Employee("Arav");
        Employee emp3= new Employee("priya",65000.0);

        emp1.displayInfo();;
        emp2.displayInfo();
        emp3.displayInfo();

        //modifying the state
        emp2.promote(5000);
        System.out.println("After promotiomn");
        emp2.displayInfo();
    }
}
