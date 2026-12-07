
class Employee {

    public String name;
    public int id;
    public String department;

    public Employee(String name, int id, String department) {
        this.name = name;
        this.id = id;
        this.department = department;
    }

    public double calculatePay() {
        return 0.0;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + calculatePay());
    }
}

class FullTimeEmployee extends Employee {

    public double fixedSalary;

    public FullTimeEmployee(String name, int id,
                            String department, double fixedSalary) {

        super(name, id, department);
        this.fixedSalary = fixedSalary;
    }

    @Override
    public double calculatePay() {
        return fixedSalary;
    }
}

class PartTimeEmployee extends Employee {

    public double hourlyRate;
    public int hoursWorked;

    public PartTimeEmployee(String name, int id,
                            String department,
                            double hourlyRate, int hoursWorked) {

        super(name, id, department);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculatePay() {
        return hourlyRate * hoursWorked;
    }
}

class ContractEmployee extends Employee {

    public String projectName;
    public double contractAmount;

    public ContractEmployee(String name, int id,
                            String department,
                            String projectName,
                            double contractAmount) {

        super(name, id, department);
        this.projectName = projectName;
        this.contractAmount = contractAmount;
    }

    @Override
    public double calculatePay() {
        return contractAmount;
    }
}

public class EmployeeInheritance{

    public static void main(String[] args) {

        Employee e1 = new FullTimeEmployee(
                "Rahim", 101, "IT", 50000
        );

        Employee e2 = new PartTimeEmployee(
                "Karim", 102, "HR", 500, 40
        );

        Employee e3 = new ContractEmployee(
                "Nadia", 103, "Development",
                "Website Project", 80000
        );

        System.out.println("Full Time Employee");
        e1.displayDetails();

        System.out.println("\nPart Time Employee");
        e2.displayDetails();

        System.out.println("\nContract Employee");
        e3.displayDetails();
    }
}
