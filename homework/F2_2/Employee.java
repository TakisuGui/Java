package F2_2;

public class Employee {
    private String name;
    private String employeeId;
    private double baseSalary;

    public Employee(String name, String employeeId, double baseSalary) {
        this.name = name;
        this.employeeId = employeeId;
        setBaseSalary(baseSalary);
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmployeeId() { return employeeId; }
    public void setEmployeeId(String employeeId) { this.employeeId = employeeId; }

    public double getBaseSalary() { return baseSalary; }

    public void setBaseSalary(double baseSalary) {
        if (baseSalary < 0) {
            throw new IllegalArgumentException("基本工资不能为负数");
        }
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }

    @Override
    public String toString() {
        return String.format("员工[姓名=%s, 工号=%s, 基本工资=%.2f, 实发=%.2f]",
                name, employeeId, baseSalary, calculateSalary());
    }
}