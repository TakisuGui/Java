package F2_2;

public class Developer extends Employee {
    private double performanceFactor;

    public Developer(String name, String employeeId, double baseSalary, double performanceFactor) {
        super(name, employeeId, baseSalary); // 调用父类构造
        setPerformanceFactor(performanceFactor);
    }

    public double getPerformanceFactor() { return performanceFactor; }

    public void setPerformanceFactor(double performanceFactor) {
        if (performanceFactor < 0) {
            throw new IllegalArgumentException("绩效系数不能为负数");
        }
        this.performanceFactor = performanceFactor;
    }

    @Override
    public double calculateSalary() {
        return getBaseSalary() * performanceFactor; // 基本工资 × 绩效系数
    }

    @Override
    public String toString() {
        return String.format("开发人员[姓名=%s, 工号=%s, 基本工资=%.2f, 绩效系数=%.2f, 实发=%.2f]",
                getName(), getEmployeeId(), getBaseSalary(), performanceFactor, calculateSalary());
    }
}
