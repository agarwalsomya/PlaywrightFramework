package Pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.WaitForSelectorState;
import org.testng.Assert;

public class CategoryPage {
    Page page;
    String qaurl;

    String navigation = "(//nav//a)[3]";
    String count = ".elementor-animation-shrink";
    public CategoryPage(Page page)
    {
        this.page = page;
    }

    public void CategoryCount()
    {
        page.locator(navigation).click();
        Locator category = page.locator(count);
        category.first().waitFor(new Locator.WaitForOptions()
                .setState(WaitForSelectorState.ATTACHED));
        System.out.println(category.count());
    }
}
