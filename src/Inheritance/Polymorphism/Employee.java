package Inheritance.Polymorphism;

public /*final*/ class Employee {

    int salary = 45000;
    void empWork()
    {
        System.out.println("empWork");
    }

    /*final*/ void calculateSalary()
    {
        System.out.println("calculateSalary Employee");
    }
}

class Programmer extends Employee
{
    int bonus = 25000;
    void programmerWork()
    {
        System.out.println("programmerWork");
    }

    void calculateSalary()
    {
        System.out.println("calculateSalary Programmer");
    }
    public static void main(String[] args) {
        Programmer p = new Programmer();
        System.out.println(p.bonus);
        p.programmerWork();

        System.out.println(p.salary);
        p.empWork();

        Programmer p1;

        Employee e = new Programmer(); // upcasting
        e.calculateSalary(); // over ridden method

        /*int a1;
        int a2;*/
    }
}
