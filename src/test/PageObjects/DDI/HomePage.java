package DDI;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // ===== LOCATORS =====
    private final By lblTenNguoiDung = By.xpath("//a[contains(@class,'username')]/span");

    // Menu bên trái
    private final By menuTrangChu = By.xpath("//ul[@id='nav-accordion']//a[contains(@href,'/home')]");

    // Các thành phần giao diện chính
    private final By iconLogo = By.xpath("//a[@class='logo logo-sm']");
    private final By iconMenu = By.xpath("//div[@class='sidebar-toggle-box']");
    private final By btnChiTietThongBao = By.xpath("//a[contains(text(),'Chi tiết')]");
    private final By btnXemThemThongBao = By.xpath("//a[contains(text(),'Xem thêm')]");
    private final By btnPrev = By.cssSelector("button.fc-prev-button");
    private final By btnNext = By.cssSelector("button.fc-next-button");
    private final By btnHomNay = By.xpath("//button[contains(text(),'Hôm nay')]");
    private final By btnThang = By.xpath("//button[contains(text(),'Tháng')]");
    private final By btnTuan = By.xpath("//button[contains(text(),'Tuần')]");
    private final By btnNgay = By.xpath("//button[contains(text(),'Ngày')]");
    private final By ngaySo15 = By.xpath("//a[contains(@class,'fc-day-number') and text()='15']");

    // ===== Constructor =====
    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Elements =====
    private WebElement tenNguoiDung() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(lblTenNguoiDung));
    }

    private WebElement logoDDI() {
        return wait.until(ExpectedConditions.elementToBeClickable(iconLogo));
    }

    private WebElement iconMenuBenTrai() {
        return wait.until(ExpectedConditions.elementToBeClickable(iconMenu));
    }

    private WebElement nutChiTietThongBao() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnChiTietThongBao));
    }

    private WebElement nutXemThemThongBao() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnXemThemThongBao));
    }

    private WebElement nutPrev() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnPrev));
    }

    private WebElement nutNext() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnNext));
    }

    private WebElement nutHomNay() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(btnHomNay));
    }

    private WebElement nutThang() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnThang));
    }

    private WebElement nutTuan() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnTuan));
    }

    private WebElement nutNgay() {
        return wait.until(ExpectedConditions.elementToBeClickable(btnNgay));
    }

    private WebElement nutNgay15() {
        return wait.until(ExpectedConditions.elementToBeClickable(ngaySo15));
    }

    // ===== Methods =====
    public String layTenNguoiDung() {
        return tenNguoiDung().getText().trim();
    }

    public void clickLogoDDI() {
        logoDDI().click();
    }

    public void toggleMenuBenTrai() {
        iconMenuBenTrai().click();
    }

    public void clickChiTietThongBao() {
        nutChiTietThongBao().click();
    }

    public void clickXemThemThongBao() {
        nutXemThemThongBao().click();
    }

    public void clickPrev() {
        nutPrev().click();
    }

    public void clickNext() {
        nutNext().click();
    }

    public void clickHomNay() {
        if (nutHomNay().isEnabled()) {
            nutHomNay().click();
        }
    }

    public boolean nutHomNayDisable() {
        return !nutHomNay().isEnabled();
    }

    public boolean nutHomNayEnable() {
        return nutHomNay().isEnabled();
    }

    public void clickThang() {
        nutThang().click();
    }

    public void clickTuan() {
        nutTuan().click();
    }

    public void clickNgay() {
        nutNgay().click();
    }

    public void clickNgay15() {
        nutNgay15().click();
    }
}
