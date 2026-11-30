class Employee {
    int empId;
    String name;
    String department;

    Employee(int empId, String name, String department) {
        this.empId = empId;
        this.name = name;
        this.department = department;
    }

    void display() {
        System.out.println("Emp ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }

    double calculateSalary() {
        return 0.0;
    }
}

class FullTimeEmployee extends Employee {
    double baseSalary;
    double bonus;

    FullTimeEmployee(int empId, String name, String department, double baseSalary, double bonus) {
        super(empId, name, department);
        this.baseSalary = baseSalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return baseSalary + bonus;
    }

    void display() {
        super.display();
        System.out.println("Base Salary: " + baseSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println();
    }
}

class PartTimeEmployee extends Employee {
    int hoursWorked;
    double hourlyRate;

    PartTimeEmployee(int empId, String name, String department, int hoursWorked, double hourlyRate) {
        super(empId, name, department);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }

    double calculateSalary() {
        return hoursWorked * hourlyRate;
    }

    void display() {
        super.display();
        System.out.println("Hours Worked: " + hoursWorked);
        System.out.println("Hourly Rate: " + hourlyRate);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println();
    }
}

public class Payroll {
    public static void main(String[] args) {
        FullTimeEmployee f = new FullTimeEmployee(101, "Amit", "IT", 40000, 5000);
        PartTimeEmployee p = new PartTimeEmployee(102, "Sneha", "HR", 60, 300);

        System.out.println("--- Full Time Employee ---");
        f.display();

        System.out.println("--- Part Time Employee ---");
        p.display();
    }
}