package examples;

import utils.Stopwatch;
import utils.Time;

import java.text.SimpleDateFormat;
import java.util.Date;

import static utils.Time.sleep;

public class DateTimeString
{
    public static void main(String[] args)
    {
        //////////////////
        // DayMonthYear //
        //////////////////

        SimpleDateFormat dayMonthYear = new SimpleDateFormat("E dd/MM/yyyy HH:mm:ss:SSS z");
        String todayDayMonthYear = dayMonthYear.format(new Date());
        System.out.println("\n");
        System.out.println("DayMonthYear:");
        System.out.println(todayDayMonthYear);

        //////////////////
        // MonthDayYear //
        //////////////////

        SimpleDateFormat monthDayYear = new SimpleDateFormat("E MM/dd/yyyy HH:mm:ss:SSS z");
        String todayMonthDayYear = monthDayYear.format(new Date());
        System.out.println("\n");
        System.out.println("MonthDayYear:");
        System.out.println(todayMonthDayYear);

        //////////////////
        // YearMonthDay //
        //////////////////

        SimpleDateFormat yearMonthDay = new SimpleDateFormat("E yyyy/MM/dd HH:mm:ss:SSS z");
        String todayYearMonthDay = yearMonthDay.format(new Date());
        System.out.println("\n");
        System.out.println("YearMonthDay:");
        System.out.println(todayYearMonthDay);

        ///////////////
        // Stopwatch //
        ///////////////

        System.out.println("\n");
        System.out.println("Stopwatch:");
        Stopwatch stopwatch = new Stopwatch();
        stopwatch.start();
        sleep(1);
        stopwatch.stop();
        stopwatch.duration();

        //////////
        // Time //
        //////////

        Time.christmas();
    }
}
