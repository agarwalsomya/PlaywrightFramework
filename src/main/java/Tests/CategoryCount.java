package Tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CategoryCount {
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
        page.locator("(//nav//a)[3]").click();
        Locator category = page.locator(".elementor-animation-shrink");
        category.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(category.count());
        //assertThat(testimonial).isVisible();
        //assertThat(testimonial).containsText("Pathbreaker, trailblazer");

    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}