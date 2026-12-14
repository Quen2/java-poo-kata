package inheritance;

import lombok.Getter;

@Getter
public class Intern extends Employee {
    private int monthsInterned;

    public Intern(String name, double baseSalary, int monthsInterned) {
        super(name, baseSalary);
        this.monthsInterned = monthsInterned;
    }

    public double calculateSalary() {
        return this.getBaseSalary() * 0.5;
    }

    public String getDetails() {
        return this.getName() + " (Intern) - Salary: " + calculateSalary() + ", Months: " + monthsInterned;
    }
}
