package Constant;
import org.openqa.selenium.WebDriver;
public class Constant {
    public static WebDriver WEBDRIVER;
    public static final String DDI_URL="https://ddi.danaweb.vn/";
    public static final String VALID_USERNAME="Test123";
    public static final String EmailVALID_USERNAME="d.diem2004@gmail.com";
    public static final String VALID_PASSWORD ="Cc^S-Uvn";
    public static final String EMPTY_USERNAME ="";
    public static final String EMPTY_PASSWORD ="";
    public static final String INVALID_USERNAME = "NV@@@";
    public static final String WRONG_PASSWORD = "@@@@@@";
    public static final String INACTIVE_USERNAME = "NV001";
    public static final String INACTIVE_Email = "test@gmail.com";
    public static final String INACTIVE_PASSWORD = "12345678";

    public static final String LOGIN_FAIL_PARTIAL_MESSAGE = "Đăng nhập thất bại, hệ thống không tìm thấy tài khoản nào phù hợp với thông tin mà bạn khai báo.";
    //====== QLKH Locators ======
    public static final String INVALID_NAME = "12345678";
    public static final String VALID_PHONE = "0912345678";
    public static final String INVALID_PHONE = "SDT";
    public static final String EMPTY_PHONE = "";
    public static final String ABILITY = "5 %";
    public static final String FEEDBACK = "Khách yêu cầu báo giá";
    public static final String EMPTY_FEEDBACK = "";
    public static final String DIFFICULT = "Không biết lựa chọn gói nào";
    public static final String EMPTY_DIFFICULT = "";
    public static final String OFFER = "Giảm giá 20%";
    public static final String EMPTY_OFFER = "";
    public static final String MEETING = "Chưa";
    public static final String EMPTY_MEETING = "";
    public static final String MEETING_REASON = "Khách bận";
    public static final String EMPTY_MEETING_REASON = "";
    public static final String NOTE = "Đã gửi email chăm sóc";
    public static final String EMPTY_NOTE = "";

    public static final String EMPTY_NAME = "";
    public static final String VALID_NAME = "Nguyen Van A";
    public static final String EMPTY_DATE = "";
    public static final String SUCCESS_MESSAGE = "Đã thêm dữ liệu thành công";
    public static final String VALID_PHONE_WITH_SPACES = "  0941929996  ";
    public static final String SEARCH_NAME_CASE_INSENSITIVE = "Nguyễn Trọng Quang";
    public static final String SEARCH_SPECIAL_CHARACTERS = "!@#$%^&*";
    public static final String SEARCH_NAME_NO_ACCENTS = "Nguyen trong quang";

    public static final String RESET_BUTTON_XPATH = "//button[@type='reset' and @class='btn btn-warning btn-round' and text()='Nhập lại']";
    public static final String EXIT_BUTTON_XPATH = "//button[text()='Thoát']";
    public static final String POPUP_CONFIRM_XPATH = "//div[@class='zzBoxes_ok' and text()='Xác nhận']";
    public static final String POPUP_CANCEL_XPATH = "//div[@class='zzBoxes_cancel' and text()='Hủy bỏ']";
    public static final String CUSTOMER_LIST_TITLE_XPATH = "//a[contains(text(), 'Danh sách khách hàng')]";
    public static final String CUSTOMER_ADD_URL = "https://ddi.danaweb.vn/customer/customer-add";

    public static final String EDITED_NAME = "Nguyen Van A"; // Dữ liệu chỉnh sửa
    public static final String EDITED_PHONE = "0901234567"; // Dữ liệu chỉnh sửa
    public static final String EDITED_ABILITY = "4"; // Dữ liệu chỉnh sửa
    public static final String EDITED_FEEDBACK = "Đã báo giá"; // Dữ liệu chỉnh sửa
    public static final String EDITED_DIFFICULT = "Chưa quyết định"; // Dữ liệu chỉnh sửa
    public static final String EDITED_OFFER = "Giảm giá 10%"; // Dữ liệu chỉnh sửa
    public static final String EDITED_MEETING = "Đã gặp"; // Dữ liệu chỉnh sửa
    public static final String EDITED_MEETING_REASON = "Đã hẹn lại"; // Dữ liệu chỉnh sửa
    public static final String EDITED_NOTE = "Đã gọi điện"; // Dữ liệu chỉnh sửa
    public static final String EDIT_SUCCESS_MESSAGE = "Đã chỉnh sửa dữ liệu thành công";

    // ====== QLDA Locators ======
    public static final String MENU_DU_AN = "//a[contains(@href,'/product/product-project') and contains(., 'Dự án')]";
    public static final String BTN_THEM_DU_AN = "//a[contains(@href,'product-project-add') and contains(., 'Thêm dự án')]";
    public static final String INPUT_MA_DU_AN = "//input[@name='code']";
    public static final String INPUT_TEN_DU_AN = "//input[@name='title']";
    public static final String INPUT_NGAY_MO_BAN = "//input[@name='sale_date']";
    public static final String DROPDOWN_CHU_DAU_TU = "//button[@data-toggle='dropdown' and contains(@title, 'Chọn')]";
    public static final String OPTION_CHU_DAU_TU = "//a//span[contains(text(),'Phúc Thịnh')]";
    public static final String INPUT_GIU_CHO_KTV = "//input[@name='p_nlot']";
    public static final String INPUT_GIU_CHO_CTV = "//input[@name='p_lot']";
    public static final String INPUT_DIA_CHI = "//textarea[@name='address']";
    public static final String BTN_LUU_LAI = "//button[@type='submit' and contains(., 'Lưu lại')]";
    public static final String LINK_THONG_TIN_DU_AN ="//a[@title='Thông tin Dự án']";
    public static final String SEARCH_GLOBAL = "//input[@type='search' and @name='search']";
    public static final String SEARCH_MA_DU_AN = "//input[@data-column='1']";
    public static final String POPUP_XAC_NHAN = "//div[@class='zzBoxes_ok']";
    public static final String POPUP_HUY_BO = "//div[@class='zzBoxes_cancel']";
    public static final String POPUP_MESSAGE = "//div[contains(@class,'zzBoxes_mess')]";
    public static final String VALIDATE_MA_DU_AN = "//input[@name='code'][@required]";
    public static final String SAMPLE_MA_DU_AN = "test";
    public static final String EMPTY_MA_DU_AN = "";
    public static final String SPECIAL_MA_DU_AN = "@@@";
    public static final String TRIM_MA_DU_AN = "  test";
    public static final String SAMPLE_TEN_DU_AN = "Dự án thử nghiệm";
    public static final String EMPTY_TEN_DU_AN = "";

    public static final String SAMPLE_DIA_CHI = "123 ABC";
    public static final String EMPTY_DIA_CHI = "";
    public static final String SAMPLE_GIU_CHO_KTV = "2";
    public static final String SAMPLE_GIU_CHO_CTV = "3";
    public static final String EMPTY_GIU_CHO_CTV = "";
    public static final String TRIM_TEN_DU_AN = "  Tam Kỳ Central City ";
    public static final String NEGATIVE_VALUE = "-5";
    public static final String TOO_LONG_VALUE = "1000000000000"; // 13 digits
    public static final String TEXT_VALUE = "abc";



}

