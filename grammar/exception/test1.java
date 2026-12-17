package exception;

public class test1 {
    static void main() {
        try {
            saveage(160);
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            saveage2(256);
        } catch (AgeillgalException e) {
            e.printStackTrace();
        }
    }

    static void saveage(int age)
    {
        if(age>0&&age<150) System.out.println("年龄成功被保存"+age);
        else
        {
            throw new AgeillegalRumtimeException("you age is illegal" + age);
        }
    }

    static void saveage2(int age) throws AgeillgalException
    {
        if(age>0&&age<150) System.out.println("年龄成功被保存"+age);
        else
        {
            throw new AgeillgalException("you age is illegal" + age);
        }
    }
}
