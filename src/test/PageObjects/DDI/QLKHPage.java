package DDI;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class QLKHPage {
    private WebDriver driver;

    public QLKHPage(WebDriver driver) {
        this.driver = driver;
    }

    // ======= MENU, DANH SÁCH KHÁCH HÀNG =======

    private final By menuKhachHang = By.xpath("//a[contains(@href, '/customer/customer-list') and contains(.,'Khách hàng')]");
    private final By firstCheckbox = By.xpath("//input[@type='checkbox' and @name='tick[]']");
    private final By btnXoa = By.xpath("//button[@name='delete']");
    private final By btnThemKhachHang = By.xpath("//a[contains(@href, 'customer-add')]");
    private final By searchBox = By.name("search");

    // ======= FORM THÊM KHÁCH HÀNG =======

    private final By fieldNgayPhatSinh = By.xpath("//input[@name='created']");
    private final By dropdownDuAn = By.xpath("(//button[@data-toggle='dropdown'])[1]");
    private final By fieldTen = By.name("name");
    private final By dropdownXungHo = By.xpath("(//button[@data-toggle='dropdown'])[2]");
    private final By fieldDienThoai = By.name("tel");
    private final By dropdownKenhPhatSinh = By.xpath("(//button[@data-toggle='dropdown'])[3]");
    private final By dropdownKhuVuc = By.xpath("(//button[@data-toggle='dropdown'])[4]");
    private final By fieldKhaNangChot = By.name("ability");
    private final By dropdownPhanLoai = By.xpath("(//button[@data-toggle='dropdown'])[5]");
    private final By fieldPhanHoi = By.name("feedback");
    private final By fieldKhoKhăn = By.name("difficult");
    private final By fieldOffer = By.name("offer");
    private final By fieldMeeting = By.name("meeting");
    private final By fieldMeetingReason = By.name("meeting_reason");
    private final By fieldGhiChu = By.name("note");

    private final By btnLuu = By.xpath("//button[@type='submit']");

    // ======= FORM CHỈNH SỬA KHÁCH HÀNG =======
    private final By btnNhapLai = By.xpath("//button[contains(text(), 'Nhập lại')]");
    private final By btnThoat = By.xpath("//button[contains(text(), 'Thoát')]");

    // ======= PHƯƠNG THỨC TƯƠNG TÁC =======

    public void clickMenuKhachHang() {
        driver.findElement(menuKhachHang).click();
    }

    public void clickThemKhachHang() {
        driver.findElement(btnThemKhachHang).click();
    }

    public void nhapThongTinKhachHang(String ten, String dienThoai, String khaNang, String phanHoi, String khoKhan,
                                      String offer, String meeting, String meetingReason, String ghiChu, String ngayPhatSinh) {
        driver.findElement(fieldTen).sendKeys(ten);
        driver.findElement(fieldDienThoai).sendKeys(dienThoai);
        driver.findElement(fieldKhaNangChot).sendKeys(khaNang);
        driver.findElement(fieldPhanHoi).sendKeys(phanHoi);
        driver.findElement(fieldKhoKhăn).sendKeys(khoKhan);
        driver.findElement(fieldOffer).sendKeys(offer);
        driver.findElement(fieldMeeting).sendKeys(meeting);
        driver.findElement(fieldMeetingReason).sendKeys(meetingReason);
        driver.findElement(fieldGhiChu).sendKeys(ghiChu);

        if (!ngayPhatSinh.isEmpty()) {
            driver.findElement(fieldNgayPhatSinh).sendKeys(ngayPhatSinh);
        }

        driver.findElement(dropdownDuAn).click();
        driver.findElement(By.xpath("//span[@class='text' and contains(text(),'Dự án Khu đô thị Thiên Ân')]")).click();

        driver.findElement(dropdownXungHo).click();

        driver.findElement(dropdownKenhPhatSinh).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Tờ Bấm']")).click();

        driver.findElement(dropdownKhuVuc).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Bắc Giang']")).click();

        driver.findElement(dropdownPhanLoai).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Đầu tư']")).click();
    }

    public void nhapThongTinKhachHangKhongDA(String ten, String dienThoai, String khaNang, String phanHoi, String khoKhan,
                                             String offer, String meeting, String meetingReason, String ghiChu, String ngayPhatSinh) {
        driver.findElement(fieldTen).sendKeys(ten);
        driver.findElement(fieldDienThoai).sendKeys(dienThoai);
        driver.findElement(fieldKhaNangChot).sendKeys(khaNang);
        driver.findElement(fieldPhanHoi).sendKeys(phanHoi);
        driver.findElement(fieldKhoKhăn).sendKeys(khoKhan);
        driver.findElement(fieldOffer).sendKeys(offer);
        driver.findElement(fieldMeeting).sendKeys(meeting);
        driver.findElement(fieldMeetingReason).sendKeys(meetingReason);
        driver.findElement(fieldGhiChu).sendKeys(ghiChu);

        if (!ngayPhatSinh.isEmpty()) {
            driver.findElement(fieldNgayPhatSinh).sendKeys(ngayPhatSinh);
        }

        driver.findElement(dropdownXungHo).click();

        driver.findElement(dropdownKenhPhatSinh).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Tờ Bấm']")).click();

        driver.findElement(dropdownKhuVuc).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Bắc Giang']")).click();

        driver.findElement(dropdownPhanLoai).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Đầu tư']")).click();
    }

    public void nhapThongTinKhachHangKhonKPS(String ten, String dienThoai, String khaNang, String phanHoi, String khoKhan,
                                             String offer, String meeting, String meetingReason, String ghiChu, String ngayPhatSinh) {
        driver.findElement(fieldTen).sendKeys(ten);
        driver.findElement(fieldDienThoai).sendKeys(dienThoai);
        driver.findElement(fieldKhaNangChot).sendKeys(khaNang);
        driver.findElement(fieldPhanHoi).sendKeys(phanHoi);
        driver.findElement(fieldKhoKhăn).sendKeys(khoKhan);
        driver.findElement(fieldOffer).sendKeys(offer);
        driver.findElement(fieldMeeting).sendKeys(meeting);
        driver.findElement(fieldMeetingReason).sendKeys(meetingReason);
        driver.findElement(fieldGhiChu).sendKeys(ghiChu);

        if (!ngayPhatSinh.isEmpty()) {
            driver.findElement(fieldNgayPhatSinh).sendKeys(ngayPhatSinh);
        }

        driver.findElement(dropdownDuAn).click();
        driver.findElement(By.xpath("//span[@class='text' and contains(text(),'Dự án Khu đô thị Thiên Ân')]")).click();

        driver.findElement(dropdownXungHo).click();

        driver.findElement(dropdownKhuVuc).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Bắc Giang']")).click();

        driver.findElement(dropdownPhanLoai).click();
        driver.findElement(By.xpath("//span[@class='text' and text()='Đầu tư']")).click();
    }

    public void clickLuu() {
        WebElement btn = driver.findElement(btnLuu);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", btn);
        btn.click();
    }

    public void timKiem(String tuKhoa) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(tuKhoa);
    }

    public void chonKhachDauTien() {
        driver.findElement(firstCheckbox).click();
    }

    public void clickXoa() {
        driver.findElement(btnXoa).click();
    }

    // Phương thức mới cho TC-0027: Xóa dữ liệu ở tất cả các fields
    public void xoaDuLieuFields() {
        driver.findElement(fieldTen).clear();
        driver.findElement(fieldDienThoai).clear();
        driver.findElement(fieldKhaNangChot).clear();
        driver.findElement(fieldPhanHoi).clear();
        driver.findElement(fieldKhoKhăn).clear();
        driver.findElement(fieldOffer).clear();
        driver.findElement(fieldMeeting).clear();
        driver.findElement(fieldMeetingReason).clear();
        driver.findElement(fieldGhiChu).clear();
        driver.findElement(fieldNgayPhatSinh).clear();
    }

    // Phương thức mới cho TC-0028 và TC-0029: Chỉnh sửa dữ liệu trong các fields
    public void chinhSuaDuLieu(String ten, String dienThoai, String khaNang, String phanHoi, String khoKhan,
                               String offer, String meeting, String meetingReason, String ghiChu) {
        driver.findElement(fieldTen).clear();
        driver.findElement(fieldTen).sendKeys(ten);
        driver.findElement(fieldDienThoai).clear();
        driver.findElement(fieldDienThoai).sendKeys(dienThoai);
        driver.findElement(fieldKhaNangChot).clear();
        driver.findElement(fieldKhaNangChot).sendKeys(khaNang);
        driver.findElement(fieldPhanHoi).clear();
        driver.findElement(fieldPhanHoi).sendKeys(phanHoi);
        driver.findElement(fieldKhoKhăn).clear();
        driver.findElement(fieldKhoKhăn).sendKeys(khoKhan);
        driver.findElement(fieldOffer).clear();
        driver.findElement(fieldOffer).sendKeys(offer);
        driver.findElement(fieldMeeting).clear();
        driver.findElement(fieldMeeting).sendKeys(meeting);
        driver.findElement(fieldMeetingReason).clear();
        driver.findElement(fieldMeetingReason).sendKeys(meetingReason);
        driver.findElement(fieldGhiChu).clear();
        driver.findElement(fieldGhiChu).sendKeys(ghiChu);
    }
    // Phương thức mới cho TC-0029: Click nút Nhập lại
    public void clickNhapLai() {
        driver.findElement(btnNhapLai).click();
    }

    // Phương thức mới cho TC-0030: Click nút Thoát
    public void clickThoat() {
        driver.findElement(btnThoat).click();
    }
}