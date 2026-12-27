package Tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;

public class SiteLaunch {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod
    public void setUp() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
        page = browser.newPage();
    }

    @Test
    public void openPlaywrightSite() {
        page.navigate("https://saristosuits.org/");
        Assert.assertTrue(page.title().contains("Empower"));
    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}