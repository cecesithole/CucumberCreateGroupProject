package Pages;

import org.openqa.selenium.support.ui.Select;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.testng.Assert;
import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class RegisterPage {

    WebDriver driver;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    @FindBy(id = "register-group")
    WebElement selectYourGroup_xpath;

    public boolean selectGroupFromDropdown(String groupName) {
        new WebDriverWait(driver, Duration.ofSeconds(30)).until(visibilityOf(selectYourGroup_xpath));
        Select groupDropdown = new Select(selectYourGroup_xpath);

        Assert.assertTrue(selectYourGroup_xpath.isDisplayed(),
                "Register Group dropdown is NOT visible");

        List<WebElement> options = groupDropdown.getOptions();  // ✅ ALL options

        for (WebElement option : options) {
            String text = option.getText().trim();

            if (text.contains(groupName)) {
                option.click();   // ✅ select it
                return true;
            }
        }
        return false; // not found after loop
    }
}
