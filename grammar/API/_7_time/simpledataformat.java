package API._7_time;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class simpledataformat {
    public static void main(String[] args) throws ParseException {
        // 目标：掌握SimpleDateFormat的使用。
        // 准备一些时间
        Date d = new Date();
        System.out.println(d);

        long time = d.getTime();
        System.out.println(time);

        // 格式化日期对象，和时间 毫秒值。
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss EEE a");

        String rs = sdf.format(d);
        System.out.println(rs);
        System.out.println(sdf.format(time));

        String dateStr = "2022-12-12 12:12:11";
        //创建简单日期格式化对象，指定的时间格式必须与被解析的时间格式一模一样，否则程序会出 bug。
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date d2 = sdf2.parse(dateStr);
        System.out.println(d2);
    }
}
