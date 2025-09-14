package BIG;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.*;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.*;

public class MyTestcases extends myData {

    WebDriver driver;
    String myWebSite = "https://automationteststore.com/";
    String SignupPage = "https://automationteststore.com/index.php?rt=account/create";

    // 🔹 يشتغل قبل كل التستات (فتح الموقع والإعداد)
    @BeforeTest
    public void mySetup() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        driver.get(myWebSite);
        driver.get(SignupPage);
    }

    // 🔹 التست الأول: إنشاء حساب جديد
    @Test(priority = 1)
    public void SignupTest() throws InterruptedException {
        driver.navigate().to(SignupPage);

        // عناصر الصفحة
        WebElement FirstName = driver.findElement(By.id("AccountFrm_firstname"));
        WebElement LastName  = driver.findElement(By.id("AccountFrm_lastname"));
        WebElement Email     = driver.findElement(By.id("AccountFrm_email"));
        WebElement Telephone = driver.findElement(By.id("AccountFrm_telephone"));
        WebElement TheFax    = driver.findElement(By.id("AccountFrm_fax"));
        WebElement AddressOne = driver.findElement(By.id("AccountFrm_address_1"));
        WebElement Thecountry = driver.findElement(By.id("AccountFrm_country_id"));
        WebElement TheState   = driver.findElement(By.id("AccountFrm_zone_id"));
        WebElement TheCityInput = driver.findElement(By.id("AccountFrm_city"));
        WebElement ThePostalCode = driver.findElement(By.id("AccountFrm_postcode"));
        WebElement LoginName = driver.findElement(By.id("AccountFrm_loginname"));
        WebElement ThePassword = driver.findElement(By.id("AccountFrm_password"));
        WebElement TheConfirmPassword = driver.findElement(By.id("AccountFrm_confirm"));
        WebElement AgreeCheckBox = driver.findElement(By.id("AccountFrm_agree"));
        WebElement ContinueButton = driver.findElement(By.xpath("//button[@title='Continue']"));

        // اختيار البلد والمحافظة
        Select mySelectElementForCountry = new Select(Thecountry);
        mySelectElementForCountry.selectByVisibleText("Jordan");
        Thread.sleep(2000);

        Select mySelectElementForState = new Select(TheState);
        mySelectElementForState.selectByIndex(theSelectStateIndex);

        // أخذ اسم المحافظة ونكتبه في المدينة
        List<WebElement> AllStates = TheState.findElements(By.tagName("option"));
        String theCity = AllStates.get(theSelectStateIndex).getText();

        // تعبئة البيانات
        FirstName.sendKeys(TheFirstName);
        LastName.sendKeys(TheLastName);
        Email.sendKeys(TheEmail);
        Telephone.sendKeys(TelePhone);
        TheFax.sendKeys(TheFaxNumber);
        AddressOne.sendKeys(TheAddressOne);
        TheCityInput.sendKeys(theCity);
        ThePostalCode.sendKeys(postalCode);
        LoginName.sendKeys(LOGINAME);
        ThePassword.sendKeys(Password);
        TheConfirmPassword.sendKeys(Password);
        AgreeCheckBox.click();
        ContinueButton.click();

        // التحقق من الرسالة
        Thread.sleep(5000);
        String ActualSignUpMessage = driver.findElement(By.className("maintext")).getText();
        Assert.assertEquals(ActualSignUpMessage, ExpectedTextForTheSignUp);
    }

    // 🔹 التست الثاني: تسجيل الخروج
    @Test(priority = 2, enabled = false)
    public void LogoutTest() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(By.partialLinkText("Logo")).click();
        boolean ActualValueForLogout = driver.getPageSource().contains(TheLogoutMessage);
        Assert.assertEquals(ActualValueForLogout, true);
    }

    // 🔹 التست الثالث: تسجيل الدخول
    @Test(priority = 3)
    public void Login() throws InterruptedException {
        driver.findElement(By.cssSelector("ul[id='customer_menu_top'] li a")).click();
        WebElement LoginNameInput = driver.findElement(By.id("loginFrm_loginname"));
        WebElement LoginPasswordInput = driver.findElement(By.id("loginFrm_password"));
        WebElement LoginButton = driver.findElement(By.cssSelector("button[title='Login']"));

        LoginNameInput.sendKeys(LOGINAME);
        LoginPasswordInput.sendKeys(Password);
        Thread.sleep(5000);
        LoginButton.click();

        boolean ActualValue = driver.getPageSource().contains(welcomemessage);
        Assert.assertEquals(ActualValue, true);
    }

    // 🔹 التست الرابع: إضافة منتج عشوائي للسلة
    @Test(priority = 4)
    public void AddItemToTheCart() {
        driver.navigate().to(myWebSite);
        List<WebElement> AllItems = driver.findElements(By.className("prdocutname"));
        int RandomIndexForTheItem = rand.nextInt(AllItems.size());
        AllItems.get(RandomIndexForTheItem).click();
        System.out.println(driver.getCurrentUrl());
    }

    // 🔹 يشتغل بعد كل التستات (إغلاق المتصفح)
 //   @AfterTest
   // public void AfterMyTest() {
       // if (driver != null) {
        //    driver.quit();
        
    }

