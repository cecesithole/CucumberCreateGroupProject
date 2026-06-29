package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class ManageGroupsPage {

    WebDriver driver;

    public ManageGroupsPage(WebDriver driver) {
        //PageFactory.initElements(driver, this);
        this.driver = driver;
    }

    //@FindBy(xpath = "//button[.//span[normalize-space()='Menu']]")
    /// html/body/div/div/nav/div[1]/div[3]/div/button/span[3]
    @FindBy(xpath = "//button[contains(.,'Menu')]")
    WebElement menu_xpath;

    @FindBy(xpath = "//button[normalize-space() = '+ Create New Group']")
    WebElement createNewGroup_xpath;
    @FindBy(xpath = "//input[@name='name']")
    WebElement groupNameInput_xpath;

    @FindBy(xpath = "//button[contains(.,'Groups')]")
    WebElement groupsButton_xpath;

    @FindBy(xpath = "//textarea[@name='description']")
    WebElement groupDescriptionArea_xpath;

    @FindBy(xpath = "//*[@name='year']")
    WebElement groupYear_xpath;

    @FindBy(xpath = "//input[@name='maxCapacity']")
    WebElement maxCapacity_xpath;

    @FindBy(xpath = "//input[@name='startDate']")
    WebElement startDate_xpath;

    @FindBy(xpath = "//input[@name='endDate']")
    WebElement endDate_xpath;

    @FindBy(xpath = "//button[contains(text(),'Create Group')]")
    WebElement createGroup_xpath;

    @FindBy(xpath = "//*[@id=\"app-root\"]/div/div[2]/div[2]/button")
    WebElement backToWebsite_xpath;

    @FindBy(xpath = "//button[.//span[text()='Logout']]")
    WebElement Logout_xpath;

    public void clickGroupsButton() {
        groupsButton_xpath.click();
    }

    public void clickCreateNewGroup() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[contains(text(), " +
                "'Create New Group')]")));

        // JavaScript click bypasses the overlay
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", createNewGroup_xpath);
    }

    public void groupNameInput(String groupName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(groupNameInput_xpath));
        groupNameInput_xpath.sendKeys(groupName);
    }

    public void groupDescriptionArea(String groupDescription) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOf(groupNameInput_xpath));
        groupDescriptionArea_xpath.sendKeys(groupDescription);
    }

    public void enterGroupYear(String year) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(groupYear_xpath));
        groupYear_xpath.click();
        groupYear_xpath.clear();
        groupYear_xpath.sendKeys(year);
    }

    public void enterStartDate(String startDate) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(startDate_xpath));
        startDate_xpath.click();
        startDate_xpath.clear();
        startDate_xpath.sendKeys(startDate);
    }

    public void enterEndDate(String date) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(endDate_xpath));
        endDate_xpath.click();
        endDate_xpath.clear();
        endDate_xpath.sendKeys(date);
    }

    public void enterMaxCapacity(String capacity) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(maxCapacity_xpath));
        maxCapacity_xpath.sendKeys(capacity);
    }

    public void clickCreateGroupButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(createGroup_xpath));
        createGroup_xpath.click();
    }

    public boolean isGroupCreated(String groupName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        By locator = By.xpath("//div[contains(text(), '" + groupName + "')]");

        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void clickBackToWebsiteButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(backToWebsite_xpath));
        backToWebsite_xpath.click();
    }

    public void clickMenuButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
        wait.until(ExpectedConditions.elementToBeClickable(menu_xpath));
        menu_xpath.click();
        menu_xpath.click();
    }

    public void clickLogoutButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.elementToBeClickable(Logout_xpath));
        Logout_xpath.click();
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
}
