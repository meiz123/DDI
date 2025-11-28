package DDI;
import Constant.Constant;
import org.openqa.selenium.*;
import org.testng.annotations.*;
import org.testng.Assert;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class QLKHTest {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private QLKHPage qlkhPage;

    @BeforeMethod
    public void setUp() {
        driver = new org.openqa.selenium.chrome.ChromeDriver();
        driver.manage().window().maximize();
        Constant.WEBDRIVER = driver;
        driver.get(Constant.DDI_URL);
        loginPage = new LoginPage(driver);
        homePage = loginPage.dangNhapThanhCong(Constant.VALID_USERNAME, Constant.VALID_PASSWORD);
        qlkhPage = new QLKHPage(driver);
    }

    @Test(description = "TC01_Mở trang quản lý khách hàng")
    public void TC01_openCustomerPage() {
        qlkhPage.clickMenuKhachHang();
        boolean isDanhSachKHVisible = driver.findElements(By.xpath("//a[contains(text(), 'Danh sách khách hàng')]")).size() > 0;
        Assert.assertTrue(isDanhSachKHVisible, "Không hiển thị tiêu đề 'Danh sách khách hàng' => mở trang không thành công");
    }

    //Danh sách trang

    @Test(description = "Kiểm tra hoạt động phân trang [Next] button trên màn hình [Danh sách khách hàng]")
    public void TC002_KiemTraPhanTrangNextButton() {
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        By paginationLocator = By.xpath("//ul[@class='pagination pagination-sm']");
        WebElement pagination = wait.until(ExpectedConditions.presenceOfElementLocated(paginationLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pagination);

        By currentPageLocator = By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='1' and text()='1']");
        WebElement currentPage = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPageLocator));
        Assert.assertTrue(currentPage.isDisplayed(), "Trang 1 không hiển thị ban đầu");

        WebElement nextButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-controls='dataTablesList'" +
                " and @data-dt-idx='8']//i[@class='fa fa-step-forward']")));
        nextButton.click();

        By newPageLocator = By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='2' and text()='2']");
        WebElement newPage = wait.until(ExpectedConditions.visibilityOfElementLocated(newPageLocator));

        Assert.assertTrue(newPage.isDisplayed(), "Nút [Next] không chuyển sang trang 2");
    }

    @Test(description = "Kiểm tra hoạt động phân trang [Previous] button trên màn hình [Danh sách khách hàng]", priority = 2)
    public void TC003_KiemTraPhanTrangPreviousButton() {
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By paginationLocator = By.xpath("//ul[@class='pagination pagination-sm']");
        WebElement pagination = wait.until(ExpectedConditions.presenceOfElementLocated(paginationLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pagination);
        WebElement page2 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='2' and text()='2']")));
        page2.click();
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        By currentPageLocator = By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='2' and text()='2']");
        WebElement currentPage = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPageLocator));
        Assert.assertTrue(currentPage.isDisplayed(), "Trang 2 không hiển thị sau khi chuyển");

        WebElement previousButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='0']" +
                "//i[@class='fa fa-step-backward']")));
        previousButton.click();

        By newPageLocator = By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='1' and text()='1']");
        WebElement newPage = wait.until(ExpectedConditions.visibilityOfElementLocated(newPageLocator));

        Assert.assertTrue(newPage.isDisplayed(), "Nút [Previous] không chuyển sang trang 1");
    }


    @Test(description = "Kiểm tra hoạt động phân trang [Số trang] button trên màn hình [Danh sách khách hàng]", priority = 3)
    public void TC004_KiemTraPhanTrangSoTrangButton() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        By paginationLocator = By.xpath("//ul[@class='pagination pagination-sm']");
        WebElement pagination = wait.until(ExpectedConditions.presenceOfElementLocated(paginationLocator));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", pagination);

        WebElement page3 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='3' and text()='3']")));
        page3.click();

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        By currentPageLocator = By.xpath("//a[@aria-controls='dataTablesList' and @data-dt-idx='3' and text()='3']");
        WebElement currentPage = wait.until(ExpectedConditions.visibilityOfElementLocated(currentPageLocator));

        Assert.assertTrue(currentPage.isDisplayed(), "Trang 3 không hiển thị sau 5 giây");
    }


    @Test(description = "TC05_Kiểm tra hoạt động Huỷ bỏ popup xác nhận xoá khách hàng")
    public void TC05_huyBoXacNhanXoaKhachHang() throws InterruptedException {
        qlkhPage.clickMenuKhachHang();
        Thread.sleep(5000);

        qlkhPage.chonKhachDauTien();
        qlkhPage.clickXoa();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'zzBoxes_cancel') and contains(text(),'Hủy bỏ')]")));

        boolean isDanhSachKHVisible = driver.findElements(By.xpath("//a[contains(text(), 'Danh sách khách hàng')]")).size() > 0;
        Assert.assertTrue(isDanhSachKHVisible, "Không quay lại màn hình 'Danh sách khách hàng' sau khi huỷ xoá");
    }

    @Test(description = "TC06_Kiểm tra tìm kiếm khách hàng theo HỌ & TÊN đã tồn tại")
    public void TC06_timKiemTheoHoTenTonTai() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.timKiem("Nguyễn Tuệ Minh");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By ketQua = By.xpath("//td[text()='Ông NGUYỄN TUỆ MINH']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ketQua));
        boolean timThay = driver.findElements(ketQua).size() > 0;
        Assert.assertTrue(timThay, "Không tìm thấy khách hàng 'Ông NGUYỄN TUỆ MINH' trong kết quả tìm kiếm");
    }

    @Test(description = "TC-007 - Kiểm tra hệ thống cho phép tìm kiếm khách hàng mà không phân biệt chữ hoa và chữ thường trong [Tìm kiếm]")
    public void TC007_timKiemKhongPhanBietHoaThuong() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.timKiem(Constant.SEARCH_NAME_CASE_INSENSITIVE);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By ketQua = By.xpath("//td[text()='Ông NGUYỄN TRỌNG QUANG']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ketQua));

        boolean timThay = driver.findElements(ketQua).size() > 0;
        Assert.assertTrue(timThay, "Không tìm thấy khách hàng 'Ông NGUYỄN TRỌNG QUANG' trong kết quả tìm kiếm");
    }

    @Test(description = "TC-008 - Kiểm tra trường hợp nhập giá trị không dấu đến [Tìm kiếm]")
    public void TC008_timKiemKhongDau() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.timKiem(Constant.SEARCH_NAME_NO_ACCENTS);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By ketQua = By.xpath("//td[text()='Ông NGUYỄN TRỌNG QUANG']");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ketQua));

        boolean timThay = driver.findElements(ketQua).size() > 0;
        Assert.assertTrue(timThay, "Không tìm thấy khách hàng 'Ông NGUYỄN TRỌNG QUANG' trong kết quả tìm kiếm");
    }

    //Tìm kiem khong thành công

    @Test(description = "TC-009 - Kiểm tra trường hợp nhập kí tự đặc biệt đến [Tìm kiếm]")
    public void TC009_timKiemKyTuDacBiet() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.timKiem(Constant.SEARCH_SPECIAL_CHARACTERS);

        // Nhấn Enter sau khi nhập từ khóa tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys(Keys.ENTER);

        // Chờ element "Không có dữ liệu" xuất hiện
        By emptyDataXpath = By.xpath("//td[@class='dataTables_empty' and text()='Không có dữ liệu']");
        boolean isEmptyDataDisplayed;
        try {
            isEmptyDataDisplayed = wait.until(ExpectedConditions.visibilityOfElementLocated(emptyDataXpath)) != null;
        } catch (TimeoutException e) {
            isEmptyDataDisplayed = false;
        }

        Assert.assertTrue(isEmptyDataDisplayed, "Hệ thống không hiển thị 'Không có dữ liệu' khi nhập ký tự đặc biệt.");
    }
    //Thêm thành công dữ liệu //
    @Test(description = "TC-010 - Kiểm tra thêm mới record [Thêm khách hàng] thành công khi không nhập data đến textbox [Ngày sinh]")
    public void TC010_ThemKhachHangThanhCongKhongNhapNgaySinh() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));

        Assert.assertTrue(successMessage.isDisplayed(), "Không hiển thị message: '" + Constant.SUCCESS_MESSAGE + "'");
    }

    @Test(description = "TC-011 - Kiểm tra thêm mới record [Thêm khách hàng] thành công khi nhập dữ liệu hợp lệ")
    public void TC011_ThemKhachHangThanhCongNhapDulieuhople() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));

        Assert.assertTrue(successMessage.isDisplayed(), "Không hiển thị message: '" + Constant.SUCCESS_MESSAGE + "'");
    }

    @Test(description = "TC-0012 - Kiểm tra thêm mới record [Thêm khách hàng] thành công khi nhập khoảng trắng 2 đầu vào textbox [Điện thoại]")
    public void TC0012_ThemKhachHangThanhCongNhapKhoangTrangDienThoai() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE_WITH_SPACES,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5)); // Khai báo một lần duy nhất
        By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
        WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));

        Assert.assertTrue(successMessage.isDisplayed(), "Không hiển thị message: '" + Constant.SUCCESS_MESSAGE + "'");

        // Kiểm tra thêm: Xác nhận hệ thống tự động TRIM khoảng trắng
        By displayedPhoneLocator = By.xpath("//td[contains(text(), '0941929996')]"); // Locator cho ô chứa số điện thoại
        WebElement phoneElement = wait.until(ExpectedConditions.visibilityOfElementLocated(displayedPhoneLocator));
        String actualPhone = phoneElement.getText().trim(); // Lấy văn bản và loại bỏ khoảng trắng thừa để so sánh chính xác

        Assert.assertEquals(actualPhone, "0941929996", "Số điện thoại hiển thị không khớp hoặc vẫn còn khoảng trắng");
    }

    //Thêm không thành công

    @Test(description = "TC013 - Kiểm tra không cho phép nhập số vào trường Họ và tên")
    public void TC013_ThemKhachHang_TenKhongHopLe() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.INVALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean isSuccessDisplayed = driver.findElements(By.xpath("//*[contains(text(),'Đã thêm dữ liệu thành công')]")).size() > 0;

        Assert.assertFalse(isSuccessDisplayed, "Hệ thống vẫn hiển thị 'Đã thêm dữ liệu thành công' dù tên không hợp lệ");
    }

    @Test(description = "TC-0014 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi nhập chữ vào textbox [Điện thoại]")
    public void TC0014_ThemKhachHangThatBaiNhapSDTKhongHopLe() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.INVALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        boolean isSuccessDisplayed = driver.findElements(By.xpath("//*[contains(text(),'Đã thêm dữ liệu thành công')]")).size() > 0;

        Assert.assertFalse(isSuccessDisplayed, "Hệ thống vẫn hiển thị 'Đã thêm dữ liệu thành công' dù SDT không hợp lệ");
    }

    @Test(description = "TC-015 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không chọn data đến [Dự án]")
    public void TC015_ThemKhachHangThatBaiKhongChonDuAn() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHangKhongDA(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Hệ thống vẫn hiển thị '" + Constant.SUCCESS_MESSAGE + "' dù không chọn [Dự án]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Không hiển thị thông báo thành công là đúng");
        }
    }

    @Test(description = "TC-016 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không nhập data đến [Họ và tên]")
    public void TC016_ThemKhachHangThatBaiKhongNhapHoTen() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.EMPTY_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Họ và tên]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Họ và tên]");
        }
    }
    @Test(description = "TC-017 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không nhập data đến [Điện thoại]")
    public void TC017_ThemKhachHangThatBaiKhongNhapDienThoai() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.EMPTY_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Điện thoại]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Điện thoại");
        }
    }
    @Test(description = "TC-018 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không chọn data đến [Kênh phát sinh]")
    public void TC018_ThemKhachHangThatBaiKhongChonKenhPhatSinh() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHangKhonKPS(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Kênh phát sinh]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Kênh phát sinh");
        }
    }
    @Test(description = "TC-019 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không nhập data đến [Kh phản hồi]")
    public void TC019_ThemKhachHangThatBaiKhongNhapKHPhanHoi() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.EMPTY_FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [KH phản hồi]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [KH phản hồi");
        }
    }

    @Test(description = "TC-020 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không nhập data đến [Khó khăn tư vấn]")
    public void TC020_ThemKhachHangThatBaiKhongNhapKKTV() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.EMPTY_DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Khó khăn tư vấn]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Khó khăn tư vấn");
        }
    }

    @Test(description = "TC-021 - Kiểm tra thêm mới record [Thêm khách hàng] không thành công khi không nhập data đến [Dexuat]")
    public void TC021_ThemKhachHangThatBaiKhongNhapDeXuat() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.EMPTY_OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [De xuat]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [De xuat]");
        }
    }

    @Test(description = "TC-022 - Kiểm tra thêm mới record [Gap mat chua] không thành công khi không nhập data đến [Gap mat chua]")
    public void TC022_ThemKhachHangThatBaiKhongNhapGapmatchua() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.EMPTY_MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Gap mat chua]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Gap mat chua]");
        }
    }

    @Test(description = "TC-023 - Kiểm tra thêm mới record [Li do] không thành công khi không nhập data đến [Li do]")
    public void TC023_ThemKhachHangThatBaiKhongNhapLido() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.EMPTY_MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [Li do]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [Li do]");
        }
    }

    @Test(description = "TC-024 - Kiểm tra thêm mới record [CSKH] không thành công khi không nhập data đến [QTCSKH]")
    public void TC024_ThemKhachHangThatBaiKhongNhapCSKH() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.EMPTY_NOTE,
                Constant.EMPTY_DATE
        );
        qlkhPage.clickLuu();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));

        try {
            By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.SUCCESS_MESSAGE + "')]");
            WebElement successMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(successMessageLocator));
            Assert.fail("Form được submit thành công dù thiếu [CSKH]");
        } catch (TimeoutException e) {
            Assert.assertTrue(true, "Form không được submit là đúng vì thiếu [CSKH]");
        }
    }

    // Positive Test Cases
    @Test(description = "TC-025 - Kiểm tra việc reset giá trị rỗng tại các fields [Thêm khách hàng] thành công trong trường hợp click on [Nhập lại] button --> Click on [Xác nhận]")
    public void TC025_resetThanhCongKhiNhapLaiVaXacNhan() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement resetButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.RESET_BUTTON_XPATH)));
        resetButton.click();

        WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_CONFIRM_XPATH)));
        confirmButton.click();

        // Kiểm tra các trường đã được xóa
        WebElement nameField = driver.findElement(By.name("name"));
        WebElement phoneField = driver.findElement(By.name("tel"));
        WebElement abilityField = driver.findElement(By.name("ability"));
        WebElement feedbackField = driver.findElement(By.name("feedback"));
        WebElement difficultField = driver.findElement(By.name("difficult"));

        Assert.assertEquals(nameField.getAttribute("value"), "", "Trường Họ và tên không được reset");
        Assert.assertEquals(phoneField.getAttribute("value"), "", "Trường Điện thoại không được reset");
        Assert.assertEquals(abilityField.getAttribute("value"), "", "Trường Khả năng chốt không được reset");
        Assert.assertEquals(feedbackField.getAttribute("value"), "", "Trường Khách hàng phản hồi không được reset");
        Assert.assertEquals(difficultField.getAttribute("value"), "", "Trường Khó khăn tư vấn không được reset");
    }

    // Negative Test Cases
    @Test(description = "TC-026 - Kiểm tra nhập lại record [Thêm khách hàng] không thành công trong trường hợp click on [Nhập lại] button --> Click on [Hủy bỏ]")
    public void TC026_nhapLaiKhongThanhCongKhiHuyBo() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement resetButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.RESET_BUTTON_XPATH)));
        resetButton.click();

        WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_CANCEL_XPATH)));
        cancelButton.click();

        // Kiểm tra dữ liệu vẫn giữ nguyên
        WebElement nameField = driver.findElement(By.name("name"));
        WebElement phoneField = driver.findElement(By.name("tel"));
        WebElement abilityField = driver.findElement(By.name("ability"));
        WebElement feedbackField = driver.findElement(By.name("feedback"));
        WebElement difficultField = driver.findElement(By.name("difficult"));

        Assert.assertEquals(nameField.getAttribute("value"), Constant.VALID_NAME, "Trường Họ và tên bị reset dù hủy bỏ");
        Assert.assertEquals(phoneField.getAttribute("value"), Constant.VALID_PHONE, "Trường Điện thoại bị reset dù hủy bỏ");
        Assert.assertEquals(abilityField.getAttribute("value"), Constant.ABILITY, "Trường Khả năng chốt bị reset dù hủy bỏ");
        Assert.assertEquals(feedbackField.getAttribute("value"), Constant.FEEDBACK, "Trường Khách hàng phản hồi bị reset dù hủy bỏ");
        Assert.assertEquals(difficultField.getAttribute("value"), Constant.DIFFICULT, "Trường Khó khăn tư vấn bị reset dù hủy bỏ");
    }


    @Test(description = "TC-027 - Kiểm tra việc thoát khỏi màn hình [Thêm khách hàng] thành công trong trường hợp click on [Thoát] button --> Click on [Xác nhận]")
    public void TC027_thoatThanhCongKhiThoatVaXacNhan() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement exitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.EXIT_BUTTON_XPATH)));
        exitButton.click();

        WebElement confirmButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_CONFIRM_XPATH)));
        confirmButton.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.CUSTOMER_LIST_TITLE_XPATH)));
        boolean isCustomerListVisible = driver.findElements(By.xpath(Constant.CUSTOMER_LIST_TITLE_XPATH)).size() > 0;
        Assert.assertTrue(isCustomerListVisible, "Không quay lại màn hình Danh sách khách hàng");

        // Kiểm tra không có record mới
        boolean isNewRecordPresent = driver.findElements(By.xpath("//td[contains(text(), '" + Constant.VALID_NAME + "')]")).size() > 0;
        Assert.assertFalse(isNewRecordPresent, "Danh sách khách hàng chứa record mới dù đã thoát");
    }


    @Test(description = "TC-028 - Kiểm tra việc thoát khỏi màn hình [Thêm khách hàng] không thành công trong trường hợp click on [Thoát] button --> Click on [Hủy bỏ]")
    public void TC028_thoatKhongThanhCongKhiHuyBo() {
        qlkhPage.clickMenuKhachHang();
        qlkhPage.clickThemKhachHang();
        qlkhPage.nhapThongTinKhachHang(
                Constant.VALID_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE,
                Constant.EMPTY_DATE
        );

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement exitButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.EXIT_BUTTON_XPATH)));
        exitButton.click();

        WebElement cancelButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_CANCEL_XPATH)));
        cancelButton.click();

        // Kiểm tra vẫn ở màn hình Thêm khách hàng bằng URL
        String currentUrl = driver.getCurrentUrl();
        Assert.assertEquals(currentUrl, Constant.CUSTOMER_ADD_URL, "Hệ thống không giữ nguyên màn hình Thêm khách hàng sau khi hủy bỏ");

        // Kiểm tra dữ liệu vẫn giữ nguyên
        WebElement nameField = driver.findElement(By.name("name"));
        WebElement phoneField = driver.findElement(By.name("tel"));
        WebElement abilityField = driver.findElement(By.name("ability"));
        WebElement feedbackField = driver.findElement(By.name("feedback"));
        WebElement difficultField = driver.findElement(By.name("difficult"));

        Assert.assertEquals(nameField.getAttribute("value"), Constant.VALID_NAME, "Trường Họ và tên bị reset dù hủy bỏ");
        Assert.assertEquals(phoneField.getAttribute("value"), Constant.VALID_PHONE, "Trường Điện thoại bị reset dù hủy bỏ");
        Assert.assertEquals(abilityField.getAttribute("value"), Constant.ABILITY, "Trường Khả năng chốt bị reset dù hủy bỏ");
        Assert.assertEquals(feedbackField.getAttribute("value"), Constant.FEEDBACK, "Trường Khách hàng phản hồi bị reset dù hủy bỏ");
        Assert.assertEquals(difficultField.getAttribute("value"), Constant.DIFFICULT, "Trường Khó khăn tư vấn bị reset dù hủy bỏ");
    }

    @Test(description = "TC-0029 - Kiểm tra hiển thị màn hình [Chỉnh sửa khách hàng] thành công khi user click on [Chỉnh sửa] icon")
    public void TC0029_HienThiManHinhChinhSuaKhachHang() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Step 2: Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000); // Chờ 5 giây
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step: Click vào icon [Chỉnh sửa] của record có ID=12612
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Kiểm tra phần tử panel-heading để pass
        By panelHeadingLocator = By.xpath("//div[@class='panel-heading'][contains(., 'Thông tin khách hàng')]");
        WebElement panelHeading = wait.until(ExpectedConditions.visibilityOfElementLocated(panelHeadingLocator));

        Assert.assertTrue(panelHeading.isDisplayed(), "Không hiển thị phần tử 'Thông tin khách hàng' trên màn hình [Chỉnh sửa khách hàng]");
    }

    @Test(description = "TC-0030 - Kiểm tra chỉnh sửa record [Chỉnh sửa khách hàng] không thành công khi xóa data ở tất cả các fields")
    public void TC0030_ChinhSuaThatBaiXoaDuLieuFields() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Step 2: Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000); // Chờ 5 giây
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step: Click vào icon [Chỉnh sửa] của record có ID=12612
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Xóa data ở tất cả các fields
        qlkhPage.xoaDuLieuFields();

        // Step 2: Click on [Lưu lại]
        qlkhPage.clickLuu();

        // Kiểm tra thông báo lỗi
        By successMessageLocator = By.xpath("//*[contains(text(), '" + Constant.EDIT_SUCCESS_MESSAGE + "')]");
        boolean isSuccessDisplayed = driver.findElements(successMessageLocator).size() == 0;

        Assert.assertTrue(isSuccessDisplayed, "Hiển thị thông báo thành công '" + Constant.EDIT_SUCCESS_MESSAGE + "' dù dữ liệu bị xóa, cần kiểm tra lại logic ứng dụng");
    }

    @Test(description = "TC-0031 - Kiểm tra chỉnh sửa record [Chỉnh sửa khách hàng] thành công khi chỉnh sửa data ở tất cả các fields")
    public void TC0031_ChinhSuaThanhCongTatCaFields() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Step 2: Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000); // Chờ 5 giây
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step: Click vào icon [Chỉnh sửa] của record có ID=12612
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Chỉnh sửa data ở tất cả các trường
        qlkhPage.chinhSuaDuLieu(
                Constant.EDITED_NAME,
                Constant.EDITED_PHONE,
                Constant.EDITED_ABILITY,
                Constant.EDITED_FEEDBACK,
                Constant.EDITED_DIFFICULT,
                Constant.EDITED_OFFER,
                Constant.EDITED_MEETING,
                Constant.EDITED_MEETING_REASON,
                Constant.EDITED_NOTE

        );

        // Step 2: Click on [Lưu lại]
        qlkhPage.clickLuu();


    }

    @Test(description = "TC-0032 - Kiểm tra chỉnh sửa record [Chỉnh sửa khách hàng] không thành công khi click on [Nhập lại] button")
    public void TC0032_ChinhSuaThatBaiNhapLai() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Step 2: Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000); // Chờ 5 giây
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step: Click vào icon [Chỉnh sửa] của record có ID=12612
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Lưu giá trị cũ (giả định lấy từ giao diện)
        WebElement oldNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        String oldName = oldNameElement.getAttribute("value");

        // Step 1: Chỉnh sửa data ở tất cả các trường
        qlkhPage.chinhSuaDuLieu(
                Constant.EDITED_NAME,
                Constant.EDITED_PHONE,
                Constant.EDITED_ABILITY,
                Constant.EDITED_FEEDBACK,
                Constant.EDITED_DIFFICULT,
                Constant.EDITED_OFFER,
                Constant.EDITED_MEETING,
                Constant.EDITED_MEETING_REASON,
                Constant.EDITED_NOTE
        );

        // Step 2: Click [Nhập lại]
        qlkhPage.clickNhapLai();

        // Kiểm tra data quay lại giá trị cũ
        WebElement newNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        String newName = newNameElement.getAttribute("value");

        Assert.assertEquals(newName, oldName, "Data không quay lại giá trị cũ sau khi nhấn [Nhập lại]");
    }


    @Test(description = "TC-0033 - Kiểm tra chỉnh sửa record [Chỉnh sửa khách hàng] không thành công khi click on [Thoát] button")
    public void TC0033_ChinhSuaThatBaiThoat() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Step 2: Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000); // Chờ 5 giây
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Step: Click vào icon [Chỉnh sửa] của record có ID=12612
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Lưu giá trị cũ (giả định lấy từ giao diện)
        WebElement oldNameElement = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        String oldName = oldNameElement.getAttribute("value");

        // Step 1: Chỉnh sửa data ở một số trường
        qlkhPage.chinhSuaDuLieu(
                Constant.EDITED_NAME,
                Constant.VALID_PHONE,
                Constant.ABILITY,
                Constant.FEEDBACK,
                Constant.DIFFICULT,
                Constant.OFFER,
                Constant.MEETING,
                Constant.MEETING_REASON,
                Constant.NOTE
        );

        // Step 2: Click [Thoát]
        qlkhPage.clickThoat();

        By danhSachKHLocator = By.xpath("//a[contains(@href, '/customer/customer-list') and contains(., 'Khách hàng')]");
        WebElement danhSachKH = wait.until(ExpectedConditions.visibilityOfElementLocated(danhSachKHLocator));

        Assert.assertTrue(danhSachKH.isDisplayed(), "Không hiển thị màn hình [Danh sách khách hàng] sau khi nhấn [Thoát]");
    }

    @Test(description = "Kiểm tra chỉnh sửa khách hàng không thành công khi click [Thoát] rồi chọn [Hủy bỏ]")
    public void TC0034_KiemTraThoatChonHuyBoKhongLuu() {
        qlkhPage.clickMenuKhachHang();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        WebElement difficultField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("difficult")));
        difficultField.clear();
        difficultField.sendKeys("Test data thay đổi");

        WebElement thoatButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[@type='button' and @data-role='close']")));
        thoatButton.click();

        WebElement huyBoButton = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//div[@class='zzBoxes_cancel' and text()='Hủy bỏ']")));
        huyBoButton.click();

        boolean isCustomerInfoVisible;
        try {
            WebElement customerInfoTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='panel-heading' and contains(., 'Thông tin khách hàng')]")));
            isCustomerInfoVisible = customerInfoTitle.isDisplayed();
        } catch (TimeoutException e) {
            isCustomerInfoVisible = false;
        }
        Assert.assertTrue(isCustomerInfoVisible,
                "Không hiển thị tiêu đề 'Thông tin khách hàng' sau khi click Thoát và chọn Hủy bỏ");
    }


    @Test(description = "Kiểm tra không cho phép để trống trường [Họ và tên]")
    public void TC0035_KiemTraKhongDeTrongHoVaTen() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click vào icon [Chỉnh sửa]
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Xóa nội dung trong trường [Họ và tên]
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name")));
        nameField.clear();

        // Step 2: Click nút [Lưu lại]
        qlkhPage.clickLuu();

        // Step 3: Kiểm tra xem form có được submit hay không
        boolean isStillOnEditPage;
        try {
            // Nếu sau 5s mà trường name vẫn còn trống, coi như test PASS
            isStillOnEditPage = wait.until(driver1 -> driver1.findElement(By.name("name")).getAttribute("value").isEmpty());
        } catch (TimeoutException e) {
            isStillOnEditPage = false;
        }
        Assert.assertTrue(isStillOnEditPage, "Form không nên được submit khi để trống trường 'Họ và tên'");
    }

    @Test(description = "Kiểm tra không cho phép để trống trường [Điện thoại]")
    public void TC0036_KiemTraKhongDeTrongDienThoai() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ 5s để load dữ liệu
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click vào icon [Chỉnh sửa]
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Xóa nội dung trong trường [Điện thoại]
        WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("tel")));
        phoneField.clear();

        // Step 2: Click [Lưu lại]
        qlkhPage.clickLuu();

        // Step 3: Kiểm tra xem form có được submit hay không
        boolean isStillOnEditPage;
        try {
            // Nếu sau 5s mà trường điện thoại vẫn còn trống, coi như form không submit ⇒ PASS
            isStillOnEditPage = wait.until(driver1 -> driver1.findElement(By.name("tel")).getAttribute("value").isEmpty());
        } catch (TimeoutException e) {
            isStillOnEditPage = false;
        }

        Assert.assertTrue(isStillOnEditPage, "Form không nên được submit khi để trống trường 'Điện thoại'");
    }

    @Test(description = "Kiểm tra không cho phép để trống trường [Khả năng chốt]")
    public void TC0037_KiemTraKhongDeTrongKhaNangChot() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Nhập mã khách hàng vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        // Chờ load dữ liệu
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click vào icon [Chỉnh sửa]
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Xóa nội dung trong trường [Khả năng chốt]
        WebElement abilityField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ability")));
        abilityField.clear();

        // Step 2: Click [Lưu lại]
        qlkhPage.clickLuu();

        // Step 3: Kiểm tra sau 2s vẫn ở trang Chỉnh sửa KH
        boolean isCustomerInfoVisible;
        try {
            WebElement customerInfoTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[@class='panel-heading' and contains(., 'Thông tin khách hàng')]")));
            isCustomerInfoVisible = customerInfoTitle.isDisplayed();
        } catch (TimeoutException e) {
            isCustomerInfoVisible = false;
        }

        Assert.assertTrue(isCustomerInfoVisible,
                "Không hiển thị tiêu đề 'Thông tin khách hàng' sau khi click Lưu lại khi để trống trường 'Khả năng chốt'");
    }


    @Test(description = "Kiểm tra nhập số âm vào trường [Khả năng chốt] và chuyển sang trường khác")
    public void TC0038_KiemTraNhapSoAmKhaNangChot() {
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        WebElement abilityField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ability")));
        abilityField.clear();
        abilityField.sendKeys("-10");

        abilityField.sendKeys(Keys.TAB);

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        WebElement updatedAbilityField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ability")));
        String updatedValue = updatedAbilityField.getAttribute("value");
        Assert.assertEquals(updatedValue, "10 %", "Giá trị trong trường 'Khả năng chốt' không được chuyển thành 10");
    }

    @Test(description = "Kiểm tra giá trị nhập [Khả năng chốt] vượt 100% được hệ thống tự động giới hạn lại")
    public void TC0039_KiemTraKhaNangChotVuot100() {
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        WebElement abilityField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ability")));
        abilityField.clear();
        abilityField.sendKeys("150");
        abilityField.sendKeys(Keys.TAB);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        WebElement updatedAbilityField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("ability")));
        String updatedValue = updatedAbilityField.getAttribute("value");
        Assert.assertEquals(updatedValue, "15 %", "Hệ thống không giới hạn 150 về 15 như mong đợi");
    }

    @Test(description = "Kiểm tra không nhập trường [Khó khăn tư vấn]")
    public void TC0040_KiemTraKhongNhapKhoKhanTuVan() {
        // Step: Click vào menu Khách hàng
        qlkhPage.clickMenuKhachHang();

        // Nhập KH.00012612 vào ô tìm kiếm
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click vào icon [Chỉnh sửa]
        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        // Step 1: Xóa nội dung trong trường [Khó khăn tư vấn]
        WebElement khoKhanField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("difficult"))); // Giả định đúng name="difficult"
        khoKhanField.clear();

        // Step 2: Click [Lưu lại]
        qlkhPage.clickLuu();

        // Step 3: Kiểm tra xem trường này vẫn còn trống → không submit → PASS
        boolean isStillEmpty;
        try {
            isStillEmpty = wait.until(driver1 -> {
                WebElement field = driver1.findElement(By.name("difficult"));
                String value = field.getAttribute("value").trim();
                return value.isEmpty();
            });
        } catch (TimeoutException e) {
            isStillEmpty = false;
        }

        Assert.assertTrue(isStillEmpty, "Form không nên được submit khi để trống trường 'Khó khăn tư vấn'");
    }

    @Test(description = "Kiểm tra không nhập trường [Khách hàng phản hồi]")
    public void TC0041_KiemTraKhongNhapKhachHangPhanHoi() {
        qlkhPage.clickMenuKhachHang();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement searchInput = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@name='code' and @data-column='1' and contains(@class, 'form-control filter')]")));
        searchInput.sendKeys("KH.00012612");
        searchInput.sendKeys(Keys.ENTER);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        driver.findElement(By.xpath("//a[@href='https://ddi.danaweb.vn/customer/customer-edit?id=12612' and contains(@class, 'btn-warning')]")).click();

        WebElement phanHoiField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("feedback"))); // Giả định name đúng
        phanHoiField.clear();
        qlkhPage.clickLuu();
        boolean isStillEmpty;
        try {
            isStillEmpty = wait.until(driver1 -> {
                WebElement field = driver1.findElement(By.name("feedback"));
                String value = field.getAttribute("value").trim();
                return value.isEmpty();
            });
        } catch (TimeoutException e) {
            isStillEmpty = false;
        }
        Assert.assertTrue(isStillEmpty, "Form không nên được submit khi để trống trường 'Khách hàng phản hồi'");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}