package inheritance;

import lombok.Getter;

@Getter
public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    public double calculateSalary() {
        return getBaseSalary() + bonus;
    }

    public String getDetails() {
        return getName() + " (Manager) - Salary: " + calculateSalary();
    }
}
