package assignment1;

public class Librarian {
    private String name;
    private double salary;
    private boolean onDuty;

    public Librarian() {
        this("Unknown", 0.0, false);
    }

    public Librarian(String name, double salary, boolean onDuty) {
        this.name = name;
        setSalary(salary);
        this.onDuty = onDuty;
    }

    public String getName() { return name; }
    public double getSalary() { return salary; }
    public boolean isOnDuty() { return onDuty; }

    public void setName(String name) { this.name = name; }
    public void setOnDuty(boolean onDuty) { this.onDuty = onDuty; }

    public void setSalary(double salary) {
        if (salary >= 0) {
            this.salary = salary;
        } else {
            System.out.println("Error: salary cannot be negative.");
        }
    }

    public double getYearlySalary() {
        return salary * 12;
    }

    public void raiseSalary(double percent) {
        if (percent > 0) {
            salary += salary * percent / 100;
        }
    }
}