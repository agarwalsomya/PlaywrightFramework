import Pages.AboutPage;
import Pages.CategoryPage;
import Pages.HomePage;
import Pages.PerspectivePage;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import utils.DataProviderUtils;

import java.util.HashMap;

public class Framework extends TestBase {

    @Test(dataProvider = "donationData", dataProviderClass = DataProviderUtils.class)
    public void openPlaywrightSite(HashMap<String, String> data) {
        HomePage homePage = new HomePage(page,qa_url);
        homePage.SiteLaunch();
        homePage.DonateNow(data);
        AboutPage aboutPage = new AboutPage(page);
        aboutPage.AboutPageText();
        CategoryPage categoryPage = new CategoryPage(page);
        categoryPage.CategoryCount();
        PerspectivePage perspectivePage = new PerspectivePage(page);
        perspectivePage.ImageCount();

    }

    @AfterMethod
    public void tearDown() {
        browser.close();
        playwright.close();
    }
}