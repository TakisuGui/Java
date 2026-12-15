package API._8_jdk8_time;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class local_data_time {
    public static void main(String[] args) {
        // 0、获取本地日期和时间对象。
        LocalDateTime ldt = LocalDateTime.now(); // 年 月 日 时 分 秒 纳秒
        System.out.println(ldt);

        // 1、可以获取日期和时间的全部信息
        int year = ldt.getYear();                       // 年
        int month = ldt.getMonthValue();                // 月
        int day = ldt.getDayOfMonth();                  // 日
        int dayOfYear = ldt.getDayOfYear();             // 一年中的第几天
        int dayOfWeek = ldt.getDayOfWeek().getValue();  // 获取是周几
        int hour = ldt.getHour();                       // 时
        int minute = ldt.getMinute();                   // 分
        int second = ldt.getSecond();                   // 秒
        int nano = ldt.getNano();                       // 纳秒
        System.out.println(year);
        System.out.println(hour);

        // 2、修改时间信息:
        // withYear withMonth withDayOfMonth withDayOfYear withHour withMinute withSecond withNano
        LocalDateTime ldt2 = ldt.withYear(2029);
        LocalDateTime ldt3 = ldt.withMinute(59);
        System.out.println(ldt2);
        System.out.println(ldt3);
        System.out.println(ldt);   // 不可变：原对象不变

        // 3、加多少:
        // plusYears plusMonths plusDays plusWeeks plusHours plusMinutes plusSeconds plusNanos
        LocalDateTime ldt4 = ldt.plusYears(2);
        LocalDateTime ldt5 = ldt.plusMinutes(3);
        System.out.println(ldt4);
        System.out.println(ldt5);

        // 4、减多少:
        // minusDays minusYears minusMonths minusWeeks minusHours minusMinutes minusSeconds minusNanos
        LocalDateTime ldt6 = ldt.minusYears(2);
        LocalDateTime ldt7 = ldt.minusMinutes(3);
        System.out.println(ldt6);
        System.out.println(ldt7);

        // 5、获取指定日期和时间的LocalDateTime对象:
        // public static LocalDateTime of(int year, Month month, int dayOfMonth,
        //                                int hour, int minute, int second, int nanoOfSecond)
        LocalDateTime ldt8 = LocalDateTime.of(2029, 12, 12, 12, 12, 12, 12);
        LocalDateTime ldt9 = LocalDateTime.of(2029, 12, 12, 12, 12, 12, 12);

        // 6、判断2个日期、时间对象，是否相等，在前还是在后: equals、isBefore、isAfter
        System.out.println(ldt9.equals(ldt8));  // true
        System.out.println(ldt9.isAfter(ldt));  // true（2029 年晚于当前）
        System.out.println(ldt9.isBefore(ldt)); // false

        // 7、可以把LocalDateTime转换成LocalDate和LocalTime
        // public LocalDate toLocalDate()
        // public LocalTime toLocalTime()
        // public static LocalDateTime of(LocalDate date, LocalTime time)
        LocalDate date = ldt.toLocalDate();
        LocalTime time = ldt.toLocalTime();
        System.out.println(date);
        System.out.println(time);

        // 反过来：由 LocalDate + LocalTime 组合成 LocalDateTime
        LocalDateTime combined = LocalDateTime.of(date, time);
        System.out.println(combined);
    }
}
