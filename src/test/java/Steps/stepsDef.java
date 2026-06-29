package Steps;

import Pages.HomePage;
import Pages.RegisterPage;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class stepsDef extends Base {
    // registerPage is initialized in Base via PageFactory; do not re-instantiate here

    @Given("I am on the login page")
    public void I_am_on_the_login_page() {
        homePage.clickLoginButton();
        loginPage.verifyLoginPageIsDisplayed();
    }

    @And("I enter email (.*)$")
    public void I_enter_email(String email) {
        loginPage.enterEmail(email);
    }

    @And("I enter password (.*)$")
    public void I_enter_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("I click login button")
    public void I_click_login_button() {
        loginPage.clickLoginButton();
    }

    @Then("I should be logged in successfully")
    public void I_should_be_logged_in_successfully() {
        dashboardPage.verifyDashboardPageIsDisplayed();
    }


    @After
    public void closeBrowser() {
    }

    @And("I click on the logged in user")
    public void iClickOnTheLoggedInUser() {
        dashboardPage.clickUserMenuButton();
    }

    @And("I click on the admin panel")
    public void iClickOnTheAdminPanel() {
        dashboardPage.clickAdminPanelButton();
    }

    @And("I click on the groups tab")
    public void iClickOnTheGroupsTab() {

        manageGroupsPage.clickGroupsButton();
    }

    @And("I click on the create group button")
    public void iClickOnTheCreateGroupButton() {
        manageGroupsPage.clickCreateNewGroup();
    }

    @And("I enter group name (.*)$")
    public void iEnterGroupNameGroupName(String groupName) throws InterruptedException {
        manageGroupsPage.groupNameInput(groupName);
    }

    @And("I enter group description (.*)$")
    public void iEnterGroupDescriptionGroupDescription(String groupDescription) throws InterruptedException {
        manageGroupsPage.groupDescriptionArea(groupDescription);
    }


    @And("I enter max capacity (.*)$")
    public void iEnterMaxCapacityMaxCapacity(String maxCapacity) {
        manageGroupsPage.enterMaxCapacity(maxCapacity);
    }

    @And("I enter start date (.*)$")
    public void iEnterStartDateStartDate(String startDate) {
        manageGroupsPage.enterStartDate(startDate);
    }

    @And("I enter end date (.*)$")
    public void iEnterEndDateEndDate(String endDate) {
        manageGroupsPage.enterEndDate(endDate);
    }

    @And ("I click on the create button")
    public void iClickOnTheCreateButton() {
        manageGroupsPage.clickCreateGroupButton();
    }

    @Then("I should see the group created successfully (.*)$")
    public void iShouldSeeTheGroupCreatedSuccessfully(String groupName) {

      Assert.assertTrue(manageGroupsPage.isGroupCreated(groupName), "Group was NOT created: " + groupName);
    }

    @And ("I click BackToWebsite button")
    public void iClickBackToWebsiteButton() {
        manageGroupsPage.clickBackToWebsiteButton();
    }

  /*  @And ("I click on the logged in user again")
    public void iClickOnTheLoggedInUserAgain() {
        manageGroupsPage.clickMenuButton();
    } */

    @And("I click on the logged in user again")
    public void iClickOnLoggedInUserMenuAgain() {
        manageGroupsPage.clickMenuButton();
    }

    @And ("I click logout button")
    public void iClickLogoutButton() {
        manageGroupsPage.clickLogoutButton();
    }

    @And ("I click on the login button again")
    public void iClickLoginButton() {
        homePage.clickLoginButton();
    }

    @And ("I click SignUpHere button")
    public void iClickSignUpHereButton() {
        homePage.clickSignUpHereButton();
    }

    @And("I select group (.*)$")
    public void iSelectGroup(String groupName) {
        boolean isFound = registerPage.selectGroupFromDropdown(groupName);
        Assert.assertTrue(isFound, "Group not found in dropdown: " + groupName);
    }

    @And("I verify that the group is visible in the list of groups (.*)$")
    public void iVerifyThatTheGroupIsVisibleInTheListOfGroups(String groupName) {
        boolean isFound = manageGroupsPage.isGroupCreated(groupName + " (2026)");
        System.out.print("This is what is stored in isFound : " + isFound);

        Assert.assertTrue(isFound, "Group not found in the list of groups: " + groupName + " (2026)");
    }

    @AfterStep
    public void addScreenshots(Scenario scenario) {
        if (scenario.isFailed()) {
            byte[] screenshots = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshots, "image/png", "image");
        }
    }
}