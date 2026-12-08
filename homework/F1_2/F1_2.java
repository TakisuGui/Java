package F1_2;

public class F1_2 {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student("2024001");
        Student s3 = new Student("2024002", 85.5);
        Student s4 = new Student("2024003", 59.0);

        System.out.println(s1.checkPass());
        System.out.println(s2.checkPass());
        System.out.println(s3.checkPass());
        System.out.println(s4.checkPass());
    }
}


class Student
{
    private String id;
    private double score;

    public Student()
    {
        this.id="0000";
        this.score=0.0;
    }

    public Student(String id) {
        this.id = id;
        this.score=0.0;
    }

    public Student(String id, double score) {
        this.id = id;
        this.score = score;
    }

    public String checkPass() {
        return score >= 60.0 ? "Pass" : "Fail";
    }
}
