package utils;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Element extends DriverManager
{
    public static void scroll(WebElement webElement)
    {
        new Actions(webDriver).scrollToElement(webElement).perform();
    }
}
