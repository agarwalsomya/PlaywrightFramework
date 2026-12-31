package Tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.assertions.PageAssertions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class DonateNow {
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
        page.locator("//li[@id='menu-item-5949']//a[1]").click();
        page.locator("(//button[normalize-space()='Custom Amount'])[1]").click();
        page.locator("(//input[@id='give-amount'])[1]").fill("100.00");
        page.locator("//input[@id='give-first']").fill("John");
        page.locator("//input[@id='give-last']").fill("Doe");
        page.locator("//input[@id='give-email']").fill("abc@yopmail.com");
        page.locator("//input[@id='give-purchase-button']").click();
        assertThat(page).hasURL(Pattern.compile("paypal\\.com/donate"),
                new PageAssertions.HasURLOptions().setTimeout(30_000));





    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}