package Pages;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.LocatorAssertions;
import com.microsoft.playwright.options.AriaRole;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.DataProviderUtils;

import java.io.IOException;
import java.util.HashMap;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomePage {
    Page page;
    String qaurl;

    //String DonateNow = "(//a[normalize-space()='Donate Now'])[1]";
    String CustomAmount = "(//button[normalize-space()='Custom Amount'])[1]";

    String GiveAmount = "(//input[@id='give-amount'])[1]";

    String FirstName = "//input[@id='give-first']";
    String LastName = "//input[@id='give-last']";
    String Email = "//input[@id='give-email']";

    String DonateButton = "//input[@id='give-purchase-button']";

    String DonateConfirmText = "(//div[@class='title-primary no-margins text-center css-16jt5za-text_body'])[1]";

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

    @DataProvider (name = "donationData")
    public Object[][] donateNow() throws IOException {
      return  DataProviderUtils.getJsonDataToMap("src/java/resources/TestData.json");

    }
    @Test(dataProvider = "donationData")
    public void DonateNow(HashMap<String,String> donationData)
    {
        page.navigate(qaurl);
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("DONATE now")).first().click();
        page.locator(CustomAmount).click();
        System.out.println(donationData);
        page.locator(GiveAmount).fill(donationData.get("amount"));
        page.locator(FirstName).fill(donationData.get("firstName"));
        page.locator(LastName).fill(donationData.get("lastName"));
        page.locator(Email).fill(donationData.get("email"));
        page.locator(DonateButton).click();
        assertThat(page.locator(DonateConfirmText)).isVisible(
                new LocatorAssertions.IsVisibleOptions().setTimeout(10_000));
        assertThat(page.locator(DonateConfirmText)).containsText("Donate to");



    }
}
