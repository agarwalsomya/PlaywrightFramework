package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class TestimonialsPage {
    Page page;
    String qaurl;

    String menubar = "(//nav//a)[5]";
    String paragraph = "//p";
    String texts = "//h3";
    public TestimonialsPage(Page page)
    {
        this.page = page;
    }

    public void TestimonialCount()
    {
        page.locator(menubar).click();
        Locator testimonials = page.locator(paragraph);
        testimonials.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(testimonials.count());
        Locator testimonial_titles = page.locator(texts);
        testimonial_titles.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(testimonial_titles.count());
    }
}
