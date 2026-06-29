package Steps;

import Pages.ManageGroupsPage;
import Pages.RegisterPage;
import Utils.BrowserFactory;
import Pages.DashboardPage;
import Pages.HomePage;
import Pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = browserFactory.startBrowser("chrome",
            "https://ndosisimplifiedautomation.vercel.app/");

    HomePage homePage = PageFactory.initElements(driver, HomePage.class);
    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
    DashboardPage dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
    ManageGroupsPage manageGroupsPage = PageFactory.initElements(driver, ManageGroupsPage.class);
    RegisterPage registerPage = PageFactory.initElements(driver, RegisterPage.class);
}
