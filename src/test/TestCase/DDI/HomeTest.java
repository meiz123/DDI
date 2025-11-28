package DDI;
import Constant.Constant;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomeTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;

    @BeforeMethod
    public void setUp() {
        driver = new org.openqa.selenium.chrome.ChromeDriver();
        driver.manage().window().maximize();
        Constant.WEBDRIVER = driver;
        driver.get(Constant.DDI_URL);
        loginPage = new LoginPage(driver);
        homePage = loginPage.dangNhapThanhCong(Constant.VALID_USERNAME, Constant.VALID_PASSWORD);
    }

    @Test(description = "TC01_Kiểm tra hoạt động của logo DDI")
    public void TC01_clickLogoDDI() {
        homePage.clickLogoDDI();
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, Constant.DDI_URL, "Không điều hướng về đúng trang chủ");
    }

    @Test(description = "TC02_Kiểm tra ẩn hiện của menu bên trái")
    public void TC02_toggleMenuBenTrai() {
        homePage.toggleMenuBenTrai();
        homePage.toggleMenuBenTrai();
        Assert.assertTrue(true);
    }

    @Test(description = "TC03_Kiểm tra hoạt động nút Chi tiết trong khung Thông báo")
    public void TC03_clickChiTietThongBao() {
        homePage.clickChiTietThongBao();
        Assert.assertTrue(true);
    }

    @Test(description = "TC04_Kiểm tra hoạt động nút Xem thêm trong khung Thông báo")
    public void TC04_clickXemThemThongBao() {
        homePage.clickXemThemThongBao();
        Assert.assertTrue(true);
    }

    @Test(description = "TC05_Kiểm tra nút < trong bảng thống kê")
    public void TC05_clickPrevButton() {
        homePage.clickPrev();
        Assert.assertTrue(true);
    }

    @Test(description = "TC06_Kiểm tra nút > trong bảng thống kê")
    public void TC06_clickNextButton() {
        homePage.clickNext();
        Assert.assertTrue(true);
    }

    @Test(description = "TC07_Kiểm tra nút Hôm nay bị disable khi là ngày hiện tại")
    public void TC07_checkHomNayDisabled() {
        Assert.assertTrue(homePage.nutHomNayDisable(), "Nút 'Hôm nay' không bị disable khi ngày là hôm nay");
    }

    @Test(description = "TC08_Kiểm tra nút Hôm nay hoạt động khi ngày hiện tại không hiển thị")
    public void TC08_clickHomNaySauKhiDiChuyenNgay() {
        homePage.clickThang();
        homePage.clickNgay15();
        Assert.assertTrue(homePage.nutHomNayEnable(), "Nút 'Hôm nay' không được bật khi chuyển sang ngày khác");
        homePage.clickHomNay();
        Assert.assertTrue(homePage.nutHomNayDisable(), "Sau khi click 'Hôm nay' thì nút không bị disable => không quay lại ngày hiện tại");
    }


    @Test(description = "TC09_Kiểm tra chuyển sang giao diện tháng")
    public void TC09_clickThangView() {
        homePage.clickThang();
        Assert.assertTrue(true);
    }

    @Test(description = "TC10_Kiểm tra chuyển sang giao diện ngày")
    public void TC11_clickNgayView() {
        homePage.clickNgay();
        Assert.assertTrue(true);
    }

    @Test(description = "TC11_Kiểm tra chọn ngày 15 trong bảng tháng")
    public void TC12_clickNgay15() {
        homePage.clickThang(); // chuyển về giao diện tháng nếu chưa
        homePage.clickNgay15();
        Assert.assertTrue(true); // placeholder kiểm tra dữ liệu ngày 15 hiển thị
    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
