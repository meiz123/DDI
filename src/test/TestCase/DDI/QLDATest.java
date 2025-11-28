package DDI;

import Constant.Constant;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.util.List;
import static java.lang.Thread.sleep;

public class QLDATest {
    private WebDriver driver;
    private LoginPage loginPage;
    private HomePage homePage;
    private QLDAPage qldaPage;

    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        Constant.WEBDRIVER = driver;
        driver.get(Constant.DDI_URL);
        loginPage = new LoginPage(driver);
        homePage = loginPage.dangNhapThanhCong(Constant.VALID_USERNAME, Constant.VALID_PASSWORD);
        qldaPage = new QLDAPage(driver);
    }
    @Test public void TC_001_HienThiManHinhDuAnThanhCong() {
        qldaPage.vaoTrangQuanLyDuAn();

        try {
            sleep(2000); // Chờ thủ công 2s để trang load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Kiểm tra hiển thị link "Thông tin Dự án"
        WebElement linkThongTinDuAn = driver.findElement(
                By.xpath("//a[@href='https://ddi.danaweb.vn/product/product-project' and text()='Thông tin Dự án']"));

        Assert.assertTrue(linkThongTinDuAn.isDisplayed(), "Không hiển thị link 'Thông tin Dự án'");
    }

    @Test public void TC_002_KiemTraNutChiTietHoatDong() {
        qldaPage.vaoTrangQuanLyDuAn();

        try {
            sleep(2000); // Chờ trang load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Xác định dòng STT = 1
        WebElement dongSTT1 = driver.findElement(By.xpath("//table[@id='dataTablesList']//tbody/tr[1]"));

        // Tìm nút Chi tiết trong dòng đó
        WebElement nutChiTiet = dongSTT1.findElement(By.xpath(".//button[@name='show']"));
        nutChiTiet.click();

        try {
            sleep(1000); // Chờ popup hiển thị
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Kiểm tra tiêu đề popup "Chi tiết dự án"
        WebElement popupChiTiet = driver.findElement(By.xpath("//h4[contains(text(),'Chi tiết dự án')]"));
        Assert.assertTrue(popupChiTiet.isDisplayed(), "Không hiển thị popup Chi tiết dự án");
    }

    @Test public void TC_003_KiemTraNutXoa_HuyBo_XoaDuAn() {
        qldaPage.vaoTrangQuanLyDuAn();

        try {
            sleep(2000); // Chờ trang load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Nhập từ khóa "test" vào filter mã dự án (data-column='1') và nhấn Enter
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys("test", Keys.ENTER);

        try {
            sleep(2000); // Chờ lọc dữ liệu
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click nút Xóa trong dòng đầu tiên
        WebElement nutXoa = driver.findElement(By.xpath("//table[@id='dataTablesList']//tbody/tr[1]//button[@name='delete']"));
        nutXoa.click();

        try {
            sleep(1000); // Chờ popup hiện ra
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Click nút Hủy bỏ trong popup xác nhận
        WebElement nutHuyBo = driver.findElement(By.xpath("//div[@class='zzBoxes_cancel' and text()='Hủy bỏ']"));
        nutHuyBo.click();

        // Kiểm tra vẫn đang ở trang danh sách dự án
        String urlHienTai = driver.getCurrentUrl();
        Assert.assertTrue(urlHienTai.contains("/product/product-project"), "Không còn ở màn hình danh sách Dự án sau khi hủy xóa");
    }

    @Test
    public void TC_004_TimKiem_GiaTriKhongTonTai() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("abc");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertEquals(rows.size(), 1, "Có nhiều hơn 1 dòng được hiển thị.");
        Assert.assertTrue(rows.get(0).getText().contains("Không có dữ liệu"), "Không hiển thị thông báo không có dữ liệu.");
    }

    @Test
    public void TC_005_TimKiem_MaDuAn_TonTai() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("TA");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().contains("TA")), "Không tìm thấy record có MÃ DỰ ÁN là 'TA'");
    }

    @Test
    public void TC_006_TimKiem_TenDuAn_TonTai() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("Nera Garden");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().contains("Nera Garden")), "Không tìm thấy TÊN DỰ ÁN là 'Nera Garden'");
    }

    @Test
    public void TC_007_TimKiem_TinhTrang_TonTai() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("Đang thi công");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().contains("Đang thi công")), "Không tìm thấy TÌNH TRẠNG 'Đang thi công'");
    }

    @Test
    public void TC_008_TimKiem_ChuDauTu_TonTai() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("Công ty cổ phần TOYOTA Huế");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().contains("TOYOTA Huế")), "Không tìm thấy CHỦ ĐẦU TƯ 'TOYOTA Huế'");
    }

    @Test
    public void TC_009_TimKiem_KhongPhanBietHoaThuong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("NERA GARDEN");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().toLowerCase().contains("nera garden")),
                "Không tìm thấy khi nhập chữ HOA.");
    }

    @Test
    public void TC_0010_TimKiem_KiTuDacBiet() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("!@#$%^&*");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertEquals(rows.size(), 1, "Có nhiều hơn 1 dòng.");
        Assert.assertTrue(rows.get(0).getText().contains("Không có dữ liệu"), "Không hiển thị thông báo không có dữ liệu.");
    }

    @Test
    public void TC_0011_TimKiem_KhongDau() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.timKiemToanCuc("Cong ty co phan TOYOTA Hue");
        sleep(2000);
        if (qldaPage.coLoiAjax()) Assert.fail("Lỗi Ajax khi tìm kiếm.");

        List<WebElement> rows = driver.findElements(By.xpath("//table[@id='dataTablesList']//tbody/tr"));
        Assert.assertTrue(rows.stream().anyMatch(r -> r.getText().toLowerCase().contains("toyota")),
                "Không tìm thấy CHỦ ĐẦU TƯ khi tìm bằng không dấu.");
    }

    @Test
    public void TC_0012_HienThiFormThemDuAn() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        WebElement inputMaDuAn = driver.findElement(By.xpath(Constant.INPUT_MA_DU_AN));
        Assert.assertTrue(inputMaDuAn.isDisplayed(), "Không hiển thị form Thêm dự án");
    }

    @Test
    public void TC_0013_KhongNhapDuLieu_BatBuoc() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.clickLuuDuAn();
        WebElement maDuAnRequired = driver.findElement(By.xpath(Constant.INPUT_MA_DU_AN));
        WebElement tenDuAnRequired = driver.findElement(By.xpath(Constant.INPUT_TEN_DU_AN));
        Assert.assertTrue(maDuAnRequired.isDisplayed() && tenDuAnRequired.isDisplayed(), "Không hiện cảnh báo bắt buộc nhập");
    }

    @Test
    public void TC_0014_NhapDayDuThongTin_ThemThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);

        boolean hienThiLinkThongTinDuAn = qldaPage.kiemTraHienThiThongTinDuAn();
        Assert.assertTrue(hienThiLinkThongTinDuAn, "Không hiển thị link 'Thông tin Dự án' sau khi thêm mới.");
    }


    @Test
    public void TC_0015_NhapThongTinBatBuoc_ThemThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        Thread.sleep(3000);
        boolean hienThiLinkThongTinDuAn = qldaPage.kiemTraHienThiThongTinDuAn();
        Assert.assertTrue(hienThiLinkThongTinDuAn, "Không hiển thị link 'Thông tin Dự án' sau khi thêm mới.");
    }

    @Test
    public void TC_0016_KhongNhapMaDuAn() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.EMPTY_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        WebElement maDuAnRequired = driver.findElement(By.xpath(Constant.VALIDATE_MA_DU_AN));
        Assert.assertTrue(maDuAnRequired.isDisplayed());
    }

    @Test
    public void TC_0017_NhapKyTuDacBiet_MaDuAn_KhongThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SPECIAL_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        List<WebElement> thongTinDuAnLinks = driver.findElements(By.xpath(Constant.LINK_THONG_TIN_DU_AN));
        Assert.assertTrue(thongTinDuAnLinks.isEmpty(), "Hệ thống vẫn cho lưu khi nhập ký tự đặc biệt vào mã dự án.");
    }

    @Test
    public void TC_0018_NhapKhoangTrang_MaDuAn_TrimThanhCong() throws InterruptedException {
        String maDuAnTrimmed = "test";
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.TRIM_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        List<WebElement> thongTinDuAnLinks = driver.findElements(By.xpath(Constant.LINK_THONG_TIN_DU_AN));
        Assert.assertFalse(thongTinDuAnLinks.isEmpty(), "Không quay lại trang danh sách sau khi thêm thành công");

        // Kiểm tra mã dự án dòng đầu tiên đã được trim
        WebElement maDuAnCell = driver.findElement(By.xpath("//table[@id='dataTablesList']//tbody/tr[1]/td[2]"));
        String maDuAnThucTe = maDuAnCell.getText().trim();
        Assert.assertEquals(maDuAnThucTe, maDuAnTrimmed, "Mã dự án không được trim đúng như mong đợi");
    }

    @Test
    public void TC_0019_TrungMaDuAn_KhongThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        List<WebElement> thongTinDuAnLink = driver.findElements(By.xpath(Constant.LINK_THONG_TIN_DU_AN));
        Assert.assertTrue(thongTinDuAnLink.isEmpty(), "Hệ thống cho phép thêm mã dự án đã tồn tại (FAIL)");
    }

    @Test
    public void TC_0020_KhongNhapTenDuAn_KhongThanhCong() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.EMPTY_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickLuuDuAn();
        WebElement tenDuAnRequired = driver.findElement(By.xpath(Constant.INPUT_TEN_DU_AN));
        Assert.assertTrue(tenDuAnRequired.isDisplayed());
    }

    @Test
    public void TC_0021_TrimTenDuAn_ThemThanhCong() throws InterruptedException {
        String tenDuAnTrimmed = "Tam Kỳ Central City";
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.TRIM_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );

        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        WebElement maDuAnCell = driver.findElement(By.xpath("//table[@id='dataTablesList']//tbody/tr[1]/td[3]"));
        String maDuAnThucTe = maDuAnCell.getText().trim();
        Assert.assertEquals(maDuAnThucTe, tenDuAnTrimmed, "Tên dự án không được trim đúng như mong đợi");
    }

    @Test
    public void TC_0022_KhongNhapDiaChi_ThemThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.EMPTY_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );

        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.xpath(Constant.LINK_THONG_TIN_DU_AN)).isDisplayed());
    }

    @Test
    public void TC_0023_NhapSoAm_KTV_KhongChoNhap() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputKTV = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_KTV));
        inputKTV.sendKeys(Constant.NEGATIVE_VALUE);

        String actualValue = inputKTV.getAttribute("value");
        Assert.assertFalse(actualValue.contains("-"), "Trường KTV cho phép nhập dấu âm, không đúng yêu cầu");
    }

    @Test
    public void TC_0024_NhapQua12So_KTV_TuDongFormatDung12So() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputKTV = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_KTV));
        inputKTV.sendKeys(Constant.TOO_LONG_VALUE);

        String actualValue = inputKTV.getAttribute("value");
        String expectedValue = "100.000.000.000"; // định dạng sau khi cắt và format

        Assert.assertEquals(actualValue, expectedValue, "Giá trị thực tế sau khi nhập không đúng định dạng mong muốn");
    }

    @Test
    public void TC_0025_NhapChu_KTV_KhongChoNhap() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputKTV = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_KTV));
        inputKTV.sendKeys(Constant.TEXT_VALUE);

        String actualValue = inputKTV.getAttribute("value");

        // Trường hợp pass: hệ thống không cho nhập -> chuỗi trống hoặc "0"
        Assert.assertTrue(actualValue.equals("") || actualValue.equals("0"),
                "Trường KTV vẫn cho phép nhập chữ hoặc không tự động xóa chữ. Giá trị hiện tại: " + actualValue);
    }

    @Test
    public void TC_0026_KhongNhapCVT_ThemThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.EMPTY_GIU_CHO_CTV
        );

        qldaPage.clickLuuDuAn();
        Thread.sleep(3000);
        Assert.assertTrue(driver.findElement(By.xpath(Constant.LINK_THONG_TIN_DU_AN)).isDisplayed());
    }

    @Test
    public void TC_0027_NhapSoAm_CVT_KhongThanhCong() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputCVT = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_CTV));
        inputCVT.sendKeys(Constant.NEGATIVE_VALUE);

        String actualValue = inputCVT.getAttribute("value");

        // Trường hợp pass: field không cho nhập dấu âm
        Assert.assertFalse(actualValue.contains("-"),
                "Trường CVT vẫn cho nhập số âm. Giá trị hiện tại: " + actualValue);
    }


    @Test
    public void TC_0028_NhapQua12So_CVT_KhongThanhCong() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputCVT = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_CTV));
        inputCVT.sendKeys(Constant.TOO_LONG_VALUE);

        String actualValue = inputCVT.getAttribute("value");
        System.out.println("Giá trị thực tế trong ô CVT: " + actualValue);

        // Kết quả mong muốn: hệ thống chỉ cho nhập tối đa 12 số
        Assert.assertEquals(actualValue, "100.000.000.000",
                "Giá trị vượt quá 12 số không bị cắt bớt hoặc xử lý đúng.");
    }

    @Test
    public void TC_0029_NhapChu_CVT_KhongThanhCong() {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();

        WebElement inputCVT = driver.findElement(By.xpath(Constant.INPUT_GIU_CHO_CTV));
        inputCVT.sendKeys(Constant.TEXT_VALUE);

        String actualValue = inputCVT.getAttribute("value");
        System.out.println("Giá trị thực tế trong ô CVT: '" + actualValue + "'");

        // Mong muốn: trường không nhận chữ → giá trị thực tế phải là rỗng hoặc "0"
        Assert.assertTrue(actualValue.equals("") || actualValue.equals("0"),
                "Trường CTV không chặn chữ, giá trị: " + actualValue);
    }

    @Test
    public void TC_0030_ResetNhapLai_ThanhCong() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickNhapLai();
        qldaPage.clickXacNhanPopup();

        Assert.assertEquals(qldaPage.getTextMaDuAn(), "", "Trường mã dự án không được reset.");
        Assert.assertEquals(qldaPage.getTextTenDuAn(), "", "Trường tên dự án không được reset.");
        Assert.assertEquals(qldaPage.getTextDiaChi(), "", "Trường địa chỉ không được reset.");
        Assert.assertEquals(qldaPage.getTextGiuChoKTV(), "0", "Trường giữ chỗ KTV không được reset.");
        Assert.assertEquals(qldaPage.getTextGiuChoCTV(), "0", "Trường giữ chỗ CTV không được reset.");
    }

    @Test
    public void TC_0031_ResetNhapLai_HuyBo() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickNhapLai();
        qldaPage.clickHuyBoPopup();

        Assert.assertEquals(qldaPage.getTextMaDuAn(), Constant.SAMPLE_MA_DU_AN);
        Assert.assertEquals(qldaPage.getTextTenDuAn(), Constant.SAMPLE_TEN_DU_AN);
        Assert.assertEquals(qldaPage.getTextDiaChi(), Constant.SAMPLE_DIA_CHI);
        Assert.assertEquals(qldaPage.getTextGiuChoKTV(), Constant.SAMPLE_GIU_CHO_KTV);
        Assert.assertEquals(qldaPage.getTextGiuChoCTV(), Constant.SAMPLE_GIU_CHO_CTV);
    }

    @Test
    public void TC_0032_Thoat_ThanhCong_XacNhan() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );

        // Scroll xuống cuối trang
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");

        // Click nút Thoát
        WebElement btnThoat = driver.findElement(By.xpath(Constant.EXIT_BUTTON_XPATH));
        btnThoat.click();

        // Click Xác nhận trong popup
        qldaPage.clickXacNhanPopup();

        // Chờ 2s để trang load
        Thread.sleep(2000);

        // Kiểm tra đã quay lại màn hình danh sách dự án (không còn link Thông tin Dự án nữa)
        boolean isBackToDanhSach = driver.findElements(By.xpath("//li[@class='active']/a[text()='Thông tin Dự án']")).size() > 0;
        Assert.assertTrue(isBackToDanhSach, "Không quay lại danh sách dự án sau khi bấm Thoát và Xác nhận.");
    }


    @Test
    public void TC_0033_Thoat_HuyBo() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        qldaPage.clickThemDuAn();
        qldaPage.dienThongTinDuAn(
                Constant.SAMPLE_MA_DU_AN,
                Constant.SAMPLE_TEN_DU_AN,
                Constant.SAMPLE_DIA_CHI,
                Constant.SAMPLE_GIU_CHO_KTV,
                Constant.SAMPLE_GIU_CHO_CTV
        );
        qldaPage.clickThoat();
        qldaPage.clickHuyBoPopup();

        Assert.assertEquals(qldaPage.getTextMaDuAn(), Constant.SAMPLE_MA_DU_AN);
        Assert.assertEquals(qldaPage.getTextTenDuAn(), Constant.SAMPLE_TEN_DU_AN);
        Assert.assertEquals(qldaPage.getTextDiaChi(), Constant.SAMPLE_DIA_CHI);
        Assert.assertEquals(qldaPage.getTextGiuChoKTV(), Constant.SAMPLE_GIU_CHO_KTV);
        Assert.assertEquals(qldaPage.getTextGiuChoCTV(), Constant.SAMPLE_GIU_CHO_CTV);
    }

    @Test
    public void TC_0034_HienThi_ChinhSuaDuAn() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        // Nhập mã dự án vào ô tìm kiếm theo cột
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);

        // Chờ 2s cho dữ liệu lọc xong
        Thread.sleep(2000);

        // Click icon chỉnh sửa
        WebElement iconChinhSua = driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]"));
        iconChinhSua.click();

        // Kiểm tra xem tiêu đề "Nội dung dự án" có hiển thị không
        boolean isEditPageVisible = driver.findElements(By.xpath("//div[@class='panel-heading' and contains(.,'Nội dung dự án')]")).size() > 0;
        Assert.assertTrue(isEditPageVisible, "Không hiển thị trang chỉnh sửa dự án.");
    }

    @Test
    public void TC_0035_ChinhSua_KhongThanhCong_XoaToanBo() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);

        Thread.sleep(2000); // Đợi bảng load

        // Click icon chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Xóa toàn bộ các trường bắt buộc
        qldaPage.dienThongTinDuAn("", "", "", "", "");

        qldaPage.clickLuuDuAn();

        // Lấy các input bắt buộc
        WebElement maDuAnInput = driver.findElement(By.xpath("//input[@name='code']"));
        WebElement tenDuAnInput = driver.findElement(By.xpath("//input[@name='title']"));

        // Kiểm tra validation message
        String maValidation = (String)((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", maDuAnInput);
        String tenValidation = (String)((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", tenDuAnInput);

        Assert.assertTrue(!maValidation.isEmpty(), "Không có cảnh báo HTML5 cho trường Mã Dự Án.");
        Assert.assertTrue(!tenValidation.isEmpty(), "Không có cảnh báo HTML5 cho trường Tên Dự Án.");
    }

    @Test
    public void TC_0036_KhongChoTrong_MaDuAn() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        // Lọc theo mã dự án
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);

        Thread.sleep(2000); // Đợi dữ liệu hiển thị

        // Click icon chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Chỉ xóa Mã Dự Án
        qldaPage.dienThongTinDuAn("", Constant.SAMPLE_TEN_DU_AN, Constant.SAMPLE_DIA_CHI, "1", "1");

        // Click lưu lại
        qldaPage.clickLuuDuAn();

        // Lấy input Mã Dự Án
        WebElement maDuAnInput = driver.findElement(By.xpath("//input[@name='code']"));

        // Kiểm tra validationMessage bằng JS
        String maValidation = (String)((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", maDuAnInput);

        Assert.assertTrue(!maValidation.isEmpty(), "Không hiển thị cảnh báo required cho trường Mã Dự Án.");
    }

    @Test
    public void TC_0037_KhongChoTrong_TenDuAn() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        // Lọc theo mã dự án
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);

        Thread.sleep(2000); // Đợi dữ liệu hiển thị

        // Click icon chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Chỉ xóa Tên Dự Án
        qldaPage.dienThongTinDuAn(Constant.SAMPLE_MA_DU_AN, "", Constant.SAMPLE_DIA_CHI, "1", "1");

        // Click lưu lại
        qldaPage.clickLuuDuAn();

        // Lấy input Tên Dự Án
        WebElement tenDuAnInput = driver.findElement(By.xpath("//input[@name='title']"));

        // Kiểm tra validationMessage bằng JavaScript
        String tenValidation = (String)((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validationMessage;", tenDuAnInput);

        Assert.assertTrue(!tenValidation.isEmpty(), "Không hiển thị cảnh báo required cho trường Tên Dự Án.");
    }

    @Test
    public void TC_0038_ChinhSua_MaDuAn() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        // Lọc dự án cần chỉnh sửa
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);
        Thread.sleep(2000);

        // Click biểu tượng chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Chỉnh sửa mã dự án
        String newMaDuAn = Constant.SAMPLE_MA_DU_AN + "_EDITED";
        qldaPage.dienThongTinDuAn(newMaDuAn, Constant.SAMPLE_TEN_DU_AN, Constant.SAMPLE_DIA_CHI, "1", "1");

        qldaPage.clickLuuDuAn();
        Thread.sleep(2000);

        // Quay lại trang danh sách và kiểm tra
        qldaPage.vaoTrangQuanLyDuAn();
        WebElement oLocMaDuAnMoi = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAnMoi.clear();
        oLocMaDuAnMoi.sendKeys(newMaDuAn + Keys.ENTER);
        Thread.sleep(2000);

        // Kiểm tra dự án mới được hiển thị
        boolean isUpdatedMaDuAnVisible = driver.findElements(By.xpath("//td[contains(text(),'" + newMaDuAn + "')]")).size() > 0;
        Assert.assertTrue(isUpdatedMaDuAnVisible, "Không tìm thấy mã dự án đã chỉnh sửa: " + newMaDuAn);
    }

    @Test
    public void TC_0039_ChinhSua_TenDuAn() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        // Lọc theo mã dự án đã biết
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);
        Thread.sleep(2000);

        // Nhấn chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Nhập tên dự án mới
        String newTenDuAn = Constant.SAMPLE_TEN_DU_AN + "_EDITED";
        qldaPage.dienThongTinDuAn(Constant.SAMPLE_MA_DU_AN, newTenDuAn, Constant.SAMPLE_DIA_CHI, "1", "1");

        // Lưu và chờ xử lý
        qldaPage.clickLuuDuAn();
        Thread.sleep(2000);

        // Quay lại danh sách dự án
        qldaPage.vaoTrangQuanLyDuAn();

        // Lọc theo tên dự án mới
        WebElement oLocTenDuAn = driver.findElement(By.xpath("//input[@data-column='2']"));
        oLocTenDuAn.clear();
        oLocTenDuAn.sendKeys(newTenDuAn + Keys.ENTER);
        Thread.sleep(2000);

        // Kiểm tra xem tên dự án đã cập nhật có hiển thị không
        boolean isUpdatedTenDuAnVisible = driver.findElements(By.xpath("//td[contains(text(),'" + newTenDuAn + "')]")).size() > 0;
        Assert.assertTrue(isUpdatedTenDuAnVisible, "Không tìm thấy tên dự án đã chỉnh sửa: " + newTenDuAn);
    }

    @Test
    public void TC_0040_KhongReset_NhapLai_HuyBo() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();
        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);
        Thread.sleep(2000);

        // Nhấn chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        qldaPage.clickNhapLai();
        qldaPage.clickHuyBoPopup();

        boolean isEditFormVisible = driver.findElements(By.xpath("//div[@class='panel-heading' and contains(.,'Nội dung dự án')]")).size() > 0;
        Assert.assertTrue(isEditFormVisible, "Không còn ở trang chỉnh sửa sau khi nhấn Hủy bỏ.");
    }

    @Test
    public void TC_0041_ChinhSua_Thoat_XacNhan_QuayVeDanhSach() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);
        Thread.sleep(2000);

        // Nhấn chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Click nút Thoát + xác nhận
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement btnThoat = driver.findElement(By.xpath(Constant.EXIT_BUTTON_XPATH));
        btnThoat.click();
        qldaPage.clickXacNhanPopup();

        Thread.sleep(2000);
        boolean isOnDanhSach = driver.findElements(By.xpath(Constant.LINK_THONG_TIN_DU_AN)).size() > 0;
        Assert.assertTrue(isOnDanhSach, "Không quay lại danh sách dự án sau khi thoát khỏi chỉnh sửa.");
    }

    @Test
    public void TC_0042_ChinhSua_Thoat_HuyBo() throws InterruptedException {
        qldaPage.vaoTrangQuanLyDuAn();

        WebElement oLocMaDuAn = driver.findElement(By.xpath("//input[@data-column='1']"));
        oLocMaDuAn.clear();
        oLocMaDuAn.sendKeys(Constant.SAMPLE_MA_DU_AN + Keys.ENTER);
        Thread.sleep(2000);

        // Nhấn biểu tượng chỉnh sửa
        driver.findElement(By.xpath("//a[@class='btn btn-xs btn-round btn-warning' and contains(@href,'product-project-edit')]")).click();

        // Scroll xuống cuối trang và click nút Thoát
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        WebElement btnThoat = driver.findElement(By.xpath(Constant.EXIT_BUTTON_XPATH));
        btnThoat.click();

        // Click Hủy bỏ popup xác nhận
        qldaPage.clickHuyBoPopup();

        // Kiểm tra form Chỉnh sửa vẫn còn hiển thị
        boolean isEditFormVisible = driver.findElements(By.xpath("//div[@class='panel-heading' and contains(.,'Nội dung dự án')]")).size() > 0;
        Assert.assertTrue(isEditFormVisible, "Không còn ở trang chỉnh sửa sau khi nhấn Hủy bỏ.");
    }






    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}