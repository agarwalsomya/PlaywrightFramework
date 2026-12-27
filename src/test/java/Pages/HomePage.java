package Pages;

import com.microsoft.playwright.Page;
import org.testng.Assert;

public class HomePage {
    Page page;
    String qaurl;

    public HomePage(Page page,String qaurl)
    {
        this.page = page;
        this.qaurl = qaurl;
    }

    public void SiteLaunch()
    {
        page.navigate(qaurl);
        Assert.assertTrue(page.title().contains("Empower"));
    }
}
