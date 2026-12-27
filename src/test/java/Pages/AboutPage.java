package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class AboutPage {
    Page page;
    String qaurl;
    String nav = "#menu-item-6129";
    String text = "(//p)[4]";

    public AboutPage(Page page)
    {
        this.page = page;
    }

    public void AboutPageText()
    {
        page.locator(nav).click();
        Locator bio = page.locator(text);
        assertThat(bio).isVisible();
        assertThat(bio).containsText("TV anchor");
        System.out.println("Title = " + page.title());
        //Assert.assertTrue(page.title().contains("Empower"));
        assertThat(page).hasTitle(java.util.regex.Pattern.compile("Suits", java.util.regex.Pattern.CASE_INSENSITIVE));
    }
}
