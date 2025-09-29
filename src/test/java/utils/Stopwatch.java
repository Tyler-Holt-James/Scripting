package utils;

import java.time.LocalDate;
import java.util.Calendar;
import java.util.Date;

import static java.lang.System.currentTimeMillis;

public class Stopwatch
{
    private long startTime;
    private long endTime;

    public void start()
    {
        startTime = currentTimeMillis();
    }

    public void stop()
    {
        endTime = currentTimeMillis();
    }

    public void duration()
    {
        System.out.println(endTime - startTime);
    }
}
