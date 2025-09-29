package utils;

import java.time.LocalDate;
import java.util.Date;

public class Time
{
    public static void sleep(int secs)
    {
        try
        {
            Thread.sleep(secs * 1000);
        }
        catch (InterruptedException e)
        {
            throw new RuntimeException(e);
        }
    }

    public static void christmas()
    {
        Date currentYear = new Date();
        int year = currentYear.getYear();
        LocalDate now = LocalDate.now();
        LocalDate christmas = LocalDate.of(year,12,25);
        int dayOfYearNow = now.getDayOfYear();
        int dayOfYearChristmas = christmas.getDayOfYear();
        int daysTillChristmas = dayOfYearChristmas - dayOfYearNow;
        System.out.println("There are " + daysTillChristmas + " days until christmas!");
    }
}