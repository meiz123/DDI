package DDI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // === Locators ===
    private final By txtUsername = By.xpath("//input[@name='os_login_username']");
    private final By txtPassword = By.xpath("//input[@name='os_login_password']");
    private final By btnLogin = By.xpath("//button[@name='os_login']");

    private final By lblUsernameError = By.xpath("//label[@for='os_login_username' and contains(@class, 'error')]");
    private final By lblPasswordError = By.xpath("//label[@for='os_login_password' and contains(@class, 'error')]");
    private final By alertLoginError = By.cssSelector("div.alert.alert-danger");

    private final By btnForgotPassword = By.id("click-forgot-password");
    private final By formForgotPassword = By.id("forgot-password-form");
    private final By txtForgotInput = By.xpath("//form[@id='forgot-password-form']//input[@name='forgot_user_email']");
    private final By btnResetPassword = By.xpath("//form[@id='forgot-password-form']//button[@name='forgot']");
    private final By btnBackToLogin = By.id("click-sign-in");

    private final By formLoginVisible = By.xpath("//form[@id='sign-in-form' and contains(@style, 'display: block')]");

    // === Locators popup thông báo ===
    private final By popupMessageText = By.cssSelector("div.zzBoxes_mess");
    private final By popupConfirmButton = By.cssSelector("div.zzBoxes_ok");

    // === Constructor ===
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // === Elements ===
    private WebElement oUsername() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtUsername));
    }

    private WebElement oPassword() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtPassword));
    }

    private WebElement nutDangNhap() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnLogin));
    }

    private WebElement loiUsername() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblUsernameError));
    }

    private WebElement loiPassword() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblPasswordError));
    }

    private WebElement thongBaoLoiDangNhap() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(alertLoginError));
    }

    private WebElement nutQuenMatKhau() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnForgotPassword));
    }

    private WebElement formQuenMatKhau() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formForgotPassword));
    }

    private WebElement oNhapEmailQuenMatKhau() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(txtForgotInput));
    }

    private WebElement nutGuiMatKhauMoi() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnResetPassword));
    }

    private WebElement nutQuayLaiDangNhap() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnBackToLogin));
    }

    private WebElement formDangNhap() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(formLoginVisible));
    }

    private WebElement popupThongBao() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(popupMessageText));
    }

    private WebElement nutXacNhanPopup() {
        return wait.until(ExpectedConditions.elementToBeClickable(popupConfirmButton));
    }

    // === Actions ===
    public HomePage dangNhapThanhCong(String tenDangNhap, String matKhau) {
        oUsername().clear();
        oUsername().sendKeys(tenDangNhap);
        oPassword().clear();
        oPassword().sendKeys(matKhau);
        nutDangNhap().click();
        return new HomePage(driver);
    }

    public String dangNhapSaiThongTin(String tenDangNhap, String matKhau) {
        oUsername().clear();
        oUsername().sendKeys(tenDangNhap);
        oPassword().clear();
        oPassword().sendKeys(matKhau);
        nutDangNhap().click();
        return thongBaoLoiDangNhap().getText();
    }

    public void dangNhapThieuThongTin(String tenDangNhap, String matKhau) {
        oUsername().clear();
        oUsername().sendKeys(tenDangNhap);
        oPassword().clear();
        oPassword().sendKeys(matKhau);
        nutDangNhap().click();
    }

    public String layLoiUsernameTrong() {
        return loiUsername().getText();
    }

    public String layLoiPasswordTrong() {
        return loiPassword().getText();
    }

    public void moFormQuenMatKhau() {
        nutQuenMatKhau().click();
    }

    public void guiMatKhauMoi(String email) {
        oNhapEmailQuenMatKhau().clear();
        oNhapEmailQuenMatKhau().sendKeys(email);
        nutGuiMatKhauMoi().click();
    }

    public String layThongBaoQuenMatKhau() {
        return popupThongBao().getText();
    }

    public void dongPopupThongBao() {
        nutXacNhanPopup().click();
    }

    public void quayLaiFormDangNhap() {
        nutQuayLaiDangNhap().click();
    }

    public boolean formDangNhapHienThi() {
        return formDangNhap().isDisplayed();
    }
}
