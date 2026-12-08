package F2_2;

public class EmployeeTest {
    public static void main(String[] args) {
        System.out.println("========== 实验2：员工管理系统 ==========\n");

        // 多态：父类引用指向子类对象
        Employee manager = new Manager("张伟", "M001", 12000.0, 5000.0);
        Employee developer = new Developer("李娜", "D001", 10000.0, 1.3);

        System.out.println("--- 通过父类引用调用子类方法 ---");
        System.out.printf("经理 %s 工资 = %.2f 元%n",
                manager.getName(), manager.calculateSalary());   // 17000
        System.out.printf("开发人员 %s 工资 = %.2f 元%n",
                developer.getName(), developer.calculateSalary()); // 13000

        System.out.println("\n" + manager);
        System.out.println(developer);

        System.out.println("\n--- 多态数组 ---");
        Employee[] staff = {
                new Manager("王强", "M002", 15000, 8000),
                new Developer("赵敏", "D002", 9000, 1.5),
                new Employee("周杰", "E001", 6000)
        };
        for (Employee e : staff) {
            System.out.printf("%s | 工号=%s | 实发=%.2f%n",
                    e.getName(), e.getEmployeeId(), e.calculateSalary());
        }
    }
}