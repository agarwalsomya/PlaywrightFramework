package Tests;

import com.microsoft.playwright.*;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AboutPage {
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
        page.locator("#menu-item-6129").click();
        Locator bio = page.locator("(//p)[4]");
        assertThat(bio).isVisible();
        assertThat(bio).containsText("TV anchor");

    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}