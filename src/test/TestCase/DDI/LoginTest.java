package DDI;

import Constant.Constant;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class LoginTest {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Constant.WEBDRIVER = driver;
    }

    @Test(description = "TC01: Người dùng có thể đăng nhập thành công với email hợp lệ")
    public void TC01_DangNhapThanhCong_EmailHopLe() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        HomePage homePage = loginPage.dangNhapThanhCong(Constant.EmailVALID_USERNAME, Constant.VALID_PASSWORD);
        String actualTenNguoiDung = homePage.layTenNguoiDung();
        Assert.assertEquals(actualTenNguoiDung, "Doãn Diễm", "Tên người dùng không khớp sau khi đăng nhập.");
    }

    @Test(description = "TC02: Người dùng có thể đăng nhập thành công với MVN hợp lệ")
    public void TC02_DangNhapThanhCong_MNVHople() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        HomePage homePage = loginPage.dangNhapThanhCong(Constant.VALID_USERNAME, Constant.VALID_PASSWORD);
        String actualTenNguoiDung = homePage.layTenNguoiDung();
        Assert.assertEquals(actualTenNguoiDung, "Doãn Diễm", "Tên người dùng không khớp sau khi đăng nhập.");
    }

    @Test(description = "TC03: Đăng nhập khi để trống cả tên đăng nhập và mật khẩu")
    public void TC03_deTrongTenDangNhapVaMatKhau() {
        LoginPage loginPage = new LoginPage(driver);

        driver.get(Constant.DDI_URL);

        loginPage.dangNhapThieuThongTin(Constant.EMPTY_USERNAME, Constant.EMPTY_PASSWORD);

    }
    @Test(description = "TC04: Đăng nhập khi chỉ nhập tên đăng nhập")
    public void TC04_chiNhapTenDangNhap() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        loginPage.dangNhapThieuThongTin(Constant.VALID_USERNAME, "");

        String actualPasswordError = loginPage.layLoiPasswordTrong();
        Assert.assertEquals(actualPasswordError.trim(), "Hãy điền mật khẩu.");
    }
    @Test(description = "TC05: Đăng nhập khi chỉ nhập mật khẩu")
    public void TC05_chiNhapMatKhau() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        loginPage.dangNhapThieuThongTin("", Constant.VALID_PASSWORD);

        String actualUsernameError = loginPage.layLoiUsernameTrong();
        Assert.assertEquals(actualUsernameError.trim(), "Hãy điền tên đăng nhập.");
    }

    @Test(description = "TC06: Đăng nhập thất bại với tài khoản chưa kích hoạt")
    public void TC06_DangNhapThatBai_TaiKhoanChuaKichHoat() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        String actualThongBaoLoi = loginPage.dangNhapSaiThongTin(Constant.INACTIVE_USERNAME, Constant.INACTIVE_PASSWORD);
        Assert.assertTrue(
                actualThongBaoLoi.contains(Constant.LOGIN_FAIL_PARTIAL_MESSAGE),
                "Thông báo lỗi không khớp hoặc không chứa nội dung mong đợi.");
    }

    @Test(description = "TC07: Đăng nhập với mật khẩu sai")
    public void TC07_matKhauSai() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        String actualError = loginPage.dangNhapSaiThongTin(Constant.VALID_USERNAME, "sai123");
        Assert.assertTrue(actualError.contains("Đăng nhập thất bại"), "Không hiển thị thông báo thất bại.");
    }

    @Test(description = "TC08: Đăng nhập với tên đăng nhập sai định dạng")
    public void TC08_tenDangNhapSaiDinhDang() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        String actualError = loginPage.dangNhapSaiThongTin(Constant.INVALID_USERNAME,Constant.VALID_PASSWORD);
        Assert.assertTrue(actualError.contains("Đăng nhập thất bại"), "Không hiển thị thông báo thất bại.");
    }

    @Test(description = "TC09: Giới hạn số lần đăng nhập sai")
    public void TC09_gioiHanSoLanDangNhapSai() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        for (int i = 1; i <= 10; i++) {
            loginPage.dangNhapSaiThongTin(Constant.VALID_USERNAME, Constant.WRONG_PASSWORD);
        }

        String actualError = loginPage.dangNhapSaiThongTin(Constant.VALID_USERNAME, "sai123");
        Assert.assertTrue(actualError.contains("Tài khoản tạm khóa") || actualError.contains("đăng nhập sai quá số lần"),
                "Không hiển thị thông báo khóa tài khoản.");
    }

    @Test(description = "TC10: Gửi yêu cầu quên mật khẩu với email không tồn tại")
    public void TC10_quenMatKhau_EmailKhongTonTai() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        loginPage.moFormQuenMatKhau();
        loginPage.guiMatKhauMoi(Constant.INACTIVE_Email);

        String thongBao = loginPage.layThongBaoQuenMatKhau();
        System.out.println("Thông báo hiển thị: " + thongBao);

        Assert.assertEquals(thongBao.trim(), "Tài khoản bạn nhập không tồn tại trong hệ thống.");

        loginPage.dongPopupThongBao();
    }
    @Test(description = "TC12: Xử lý khi nhập mã nhân viên/Email không tồn tại ở màn hình Thiết lập mật khẩu")
    public void TC12_thietLapMatKhau_EmailKhongTonTai() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);
        loginPage.moFormQuenMatKhau();
        loginPage.guiMatKhauMoi("test@@@");
        String thongBao = loginPage.layThongBaoQuenMatKhau();
        Assert.assertEquals(thongBao.trim(), "Tài khoản bạn nhập không tồn tại trong hệ thống.",
                "Thông báo popup không đúng khi nhập email/mã nhân viên không tồn tại.");
        loginPage.dongPopupThongBao();
    }

    @Test(description = "TC11: Quay lại trang đăng nhập từ màn hình quên mật khẩu")
    public void TC11_quayLaiTrangDangNhapTuQuenMatKhau() {
        LoginPage loginPage = new LoginPage(driver);
        driver.get(Constant.DDI_URL);

        loginPage.moFormQuenMatKhau();
        loginPage.quayLaiFormDangNhap();

        Assert.assertTrue(loginPage.formDangNhapHienThi(), "Form đăng nhập không hiển thị lại.");
    }
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
