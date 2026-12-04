package oopfundamentals;

public class Employee {

    private String name;
    private  double salary;

    //no args constructor
    public Employee(){
        this.name="new hire";
        this.salary=30000.0;
    }

    //overloaded constrctor
    public Employee(String name){
        this(name,40000.0);
    }

    //parameretised constructr
    public Employee(String name, double v) {
        this.salary=v;
        this.name=name;
    };

    //instance method
    public  void promote(double raise){
        if(raise >0){
            this.salary+=raise;
        }
    }
    public void displayInfo(){
        System.out.println("the name is "+ this.name+" . and the salary is "+ String.valueOf(this.salary));
    }
}
