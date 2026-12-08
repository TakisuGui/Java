package F2_2;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, String employeeId, double baseSalary, double bonus) {
        super(name, employeeId, baseSalary); // 调用父类构造
        setBonus(bonus);
    }

    public double getBonus() { return bonus; }

    public void setBonus(double bonus) {
        if (bonus < 0) {
            throw new IllegalArgumentException("奖金不能为负数");
        }
        this.bonus = bonus;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() + bonus; // 基本工资 + 奖金
    }

    @Override
    public String toString() {
        return String.format("经理[姓名=%s, 工号=%s, 基本工资=%.2f, 奖金=%.2f, 实发=%.2f]",
                getName(), getEmployeeId(), getBaseSalary(), bonus, calculateSalary());
    }
}
