package API._8_jdk8_time;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;


public class period_duration {
    public static void main(String[] args) {

        LocalDate start = LocalDate.of(2029, 8, 10);
        LocalDate end = LocalDate.of(2029, 12, 15);

        // 1、创建Period对象，封装两个日期对象。
        Period period = Period.between(start, end);

        // 2、通过period对象获取两个日期对象相差的信息。
        System.out.println(period.getYears());
        System.out.println(period.getMonths());
        System.out.println(period.getDays());



        LocalDateTime start2 = LocalDateTime.of(2025, 11, 11, 11, 10, 10);
        LocalDateTime end2   = LocalDateTime.of(2025, 11, 11, 11, 11, 11);

        // 1、得到Duration对象
        Duration duration = Duration.between(start2, end2);

        // 2、获取两个时间对象间隔的信息
        System.out.println(duration.toDays());      // 间隔多少天
        System.out.println(duration.toHours());     // 间隔多少小时
        System.out.println(duration.toMinutes());   // 间隔多少分
        System.out.println(duration.toSeconds());   // 间隔多少秒
        System.out.println(duration.toMillis());    // 间隔多少毫秒
        System.out.println(duration.toNanos());     // 间隔多少纳秒
    }
}
