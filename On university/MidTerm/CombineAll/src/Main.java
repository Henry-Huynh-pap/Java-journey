interface Payable {
    double getSalary();
}

abstract class Employee implements Payable {
    protected String name;

    Employee(String name) { this.name = name; }

    void info() {
        System.out.println(name + " - lương: " + getSalary());
    }
}

class FullTime extends Employee {
    double baseSalary;

    FullTime(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double getSalary() { return baseSalary; }
}

class PartTime extends Employee {
    int hours;
    double rate;

    PartTime(String name, int hours, double rate) {
        super(name);
        this.hours = hours;
        this.rate = rate;
    }

    @Override
    public double getSalary() { return hours * rate; }
}

public class Main {
    public static void main(String[] args) {
        Employee[] staff = {
                new FullTime("An", 10000000),
                new PartTime("Binh", 80, 50000)
        };

        double total = 0;
        for (Employee e : staff) {
            e.info();
            total += e.getSalary();
        }
        System.out.println("Tổng lương: " + total);
    }
}