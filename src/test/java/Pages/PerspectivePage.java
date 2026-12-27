package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;

public class PerspectivePage {
    Page page;
    String qaurl;

    String menu = "(//nav//a)[7]";
    String counting = ".elementor-post__thumbnail";
    public PerspectivePage(Page page)
    {
        this.page = page;
    }

    public void ImageCount()
    {
        page.locator(menu).click();
        Locator thumbnail = page.locator(counting);
        thumbnail.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(thumbnail.count());
    }
}
