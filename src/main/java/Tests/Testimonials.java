package Tests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class Testimonials {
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
        page.locator("(//nav//a)[5]").click();
        Locator testimonials = page.locator("//p");
        testimonials.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(testimonials.count());
        Locator testimonial_titles = page.locator("//h3");
        testimonial_titles.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(testimonial_titles.count());
        //assertThat(testimonial).isVisible();
        //assertThat(testimonial).containsText("Pathbreaker, trailblazer");

    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}