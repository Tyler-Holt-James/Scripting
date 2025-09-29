package po;

import dto.Input;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.DriverManager;

import java.util.List;

import static utils.Element.scroll;
import static utils.StringUtils.getCurrentDirectory;

public class HomePage extends DriverManager
{
    private final String URL = "https://scriptng.com/practise-site/selenium-form-automation-practice/";
    private final By FIRSTNAME = By.id("form-field-field_be967aa");
    private final By LASTNAME = By.id("form-field-last_name");
    private final By EMAIL = By.id("form-field-email");
    private final By GENDER = By.cssSelector("[type='radio']");
    private final By DOB = By.id("form-field-dob");
    private final By MOBILE = By.id("form-field-mobile");
    private final By HOBBIES = By.cssSelector("[type='checkbox']");
    private final By SUBJECT = By.id("form-field-subject");
    private final By PICTURE = By.id("form-field-Picture");
    private final By ADDRESS = By.id("form-field-address1");
    private final By CITY = By.id("form-field-city");
    private final By STATE = By.id("form-field-field_a1f76da");
    private final By ZIP = By.id("form-field-zip");
    private final By NEXT_BUTTON = By.xpath("//button[contains(text(), 'Next')]");
    private final By COMMENT = By.id("form-field-comments");
    private final By CONFIRMATION = By.tagName("h2");
    String CONFIRMATION_MESSAGE = "Student registration form";

    public void go() {
        webDriver.get(URL);
    }

    public void populate(Input input) {
        webDriver.findElement(FIRSTNAME).sendKeys(input.getFirstName());
        webDriver.findElement(LASTNAME).sendKeys(input.getLastName());
        webDriver.findElement(EMAIL).sendKeys(input.getEmail());
        WebElement gender = webDriver.findElement(By.xpath("//label[contains(text(),'"+ input.getGender() +"')]"));
        scroll(gender);
        gender.click();
//        List<WebElement> genderElements = webDriver.findElements(GENDER);
//        switch (input.getGender().toLowerCase()) {
//            case "male": {
//                genderElements.get(0).click();
//                break;
//            }
//            case "female": {
//                genderElements.get(1).click();
//                break;
//            }
//            case "other": {
//                genderElements.get(2).click();
//                break;
//            }
//            default:
//            {
//                throw new IllegalArgumentException("Not an option!");
//            }
//        }
        //add SimpleDateFormat later
        webDriver.findElement(DOB).sendKeys(input.getDob());
        WebElement nextButton = webDriver.findElement(NEXT_BUTTON);
        scroll(nextButton);
        nextButton.click();
        webDriver.findElement(MOBILE).sendKeys(input.getMobile());
        List<WebElement> hobbyElements = webDriver.findElements(HOBBIES);
        switch (input.getHobbies().toLowerCase()) {
            case "sports": {
                hobbyElements.get(0).click();
                break;
            }
            case "reading": {
                hobbyElements.get(1).click();
                break;
            }
            case "music": {
                hobbyElements.get(2).click();
                break;
            }
            default:
            {
                throw new IllegalArgumentException("Not an option!");
            }
        }
        WebElement subjectDropDown = webDriver.findElement(SUBJECT);
        subjectDropDown.click();
        List<WebElement> subjectOptions = subjectDropDown.findElements(By.tagName("option"));
        for (WebElement option: subjectOptions)
        {
            if(option.getText().equalsIgnoreCase(input.getSubject()))
            {
                option.click();
                break;
            }
        }
        String fileName = getCurrentDirectory() + "\\img\\" + input.getPicture();
        webDriver.findElement(PICTURE).sendKeys(fileName);
        webDriver.findElement(ADDRESS).sendKeys(input.getAddress());
        webDriver.findElement(CITY).sendKeys(input.getCity());
        webDriver.findElement(STATE).sendKeys(input.getState());
        webDriver.findElement(ZIP).sendKeys(input.getZip());
        List<WebElement> buttons = webDriver.findElements(NEXT_BUTTON);
        scroll(buttons.get(1));
        buttons.get(1).click();
        webDriver.findElement(COMMENT).sendKeys(input.getComment());
    }
    public boolean confirm()
    {
        return webDriver.findElement(CONFIRMATION).getText().equals(CONFIRMATION_MESSAGE);
    }
}
