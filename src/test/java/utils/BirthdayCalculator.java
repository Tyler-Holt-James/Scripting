package utils;

import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

import static utils.Print.*;
import static utils.Time.sleep;

public class BirthdayCalculator
{
    Scanner scanner;
    private int birthDay;
    private int birthMonth;
    private int birthYear;
    private int year;
    private Date currentYear = new Date();

    public BirthdayCalculator()
    {
        scanner = new Scanner(System.in);
    }

    public void go()
    {
        print("Hello, I can tell you what day your birthday will fall on in a given year!");
        sleep(1);
        while (true)
        {
            print("When is your birthday?");
            sleep(1);
            prompt("Enter Day: ");
            birthDay = scanner.nextInt();
            prompt("Enter Month: ");
            birthMonth = scanner.nextInt();
            prompt("Enter Year: ");
            birthYear = scanner.nextInt();
            sleep(1);
            LocalDate birthDate = LocalDate.of(birthYear,birthMonth,birthDay);
            print("Your birthday is " + birthDate + ". Is this correct? ");
            scanner.nextLine();
            String response = scanner.nextLine();
            sleep(1);
            if (response.equalsIgnoreCase("yes"))
            {
                break;
            }
            if (!response.equalsIgnoreCase("no"))
            {
                throw new IllegalArgumentException("That isn't a yes or a no!");
            }
        }
        print("Great!");
        sleep(1);
        while (true)
        {
            print("What year would you like to look at?");
            prompt("Enter Year: ");
            year = scanner.nextInt();
            LocalDate date = LocalDate.of(year,birthMonth,birthDay);
            String birthday = date.getDayOfWeek().toString().toLowerCase();
            int thisYear = currentYear.getYear();
            if (year > birthYear)
            {
                if (year - 1900 < thisYear)
                {
                    print("Your birthday in " + year + " was on a " + birthday);
                }
                else
                {
                    print("Your birthday in " + year + " will be on a " + birthday);
                }
            }
            else
            {
                print("That was before you were born! Try another year!");
                sleep(1);
                continue;
            }
            sleep(1);
            print("Would you like to try another year?");
            scanner.nextLine();
            String response = scanner.nextLine();
            sleep(1);
            if (response.equalsIgnoreCase("no"))
            {
                print("Alright, see you next time!");
                break;
            }
            if (!response.equalsIgnoreCase("yes"))
            {
                throw new IllegalArgumentException("That isn't a yes or a no!");
            }
        }
    }
}