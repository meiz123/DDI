package DDI;

import Constant.Constant;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class QLDAPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public QLDAPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ===== Elements =====
    public boolean coLoiAjax() {
        try {
            WebElement ajaxError = driver.findElement(By.xpath("//div[contains(@class,'zzBoxes_mess') and contains(text(),'Ajax error')]"));
            return ajaxError.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    private WebElement menuDuAn() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.MENU_DU_AN)));
    }

    private WebElement nutThemDuAn() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.BTN_THEM_DU_AN)));
    }

    private WebElement oMaDuAn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.INPUT_MA_DU_AN)));
    }

    private WebElement oTenDuAn() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.INPUT_TEN_DU_AN)));
    }


    private WebElement oGiuChoKTV() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.INPUT_GIU_CHO_KTV)));
    }

    private WebElement oGiuChoCTV() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.INPUT_GIU_CHO_CTV)));
    }

    private WebElement oDiaChi() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.INPUT_DIA_CHI)));
    }

    private WebElement nutLuuLai() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.BTN_LUU_LAI)));
    }

    private WebElement thanhSearchChung() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(Constant.SEARCH_GLOBAL)));
    }


    private WebElement popupXacNhan() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_XAC_NHAN)));
    }

    private WebElement popupHuyBo() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.POPUP_HUY_BO)));
    }


    private WebElement nutNhapLai() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.RESET_BUTTON_XPATH)));
    }

    private WebElement nutThoat() {
        return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Constant.EXIT_BUTTON_XPATH)));
    }

    // ===== Actions =====

    public void vaoTrangQuanLyDuAn() {
        menuDuAn().click();
    }

    public void clickThemDuAn() {
        nutThemDuAn().click();
    }

    public void dienThongTinDuAn(String ma, String ten, String diaChi, String ktv, String ctv) {
        oMaDuAn().clear();
        oMaDuAn().sendKeys(ma);
        oTenDuAn().clear();
        oTenDuAn().sendKeys(ten);
        oDiaChi().sendKeys(diaChi);
        oGiuChoKTV().clear();
        oGiuChoKTV().sendKeys(ktv);
        oGiuChoCTV().clear();
        oGiuChoCTV().sendKeys(ctv);
    }

    public boolean kiemTraHienThiThongTinDuAn() {
        try {
            return driver.findElement(By.xpath(Constant.LINK_THONG_TIN_DU_AN)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickLuuDuAn() {
        nutLuuLai().click();
    }

    public void timKiemToanCuc(String tuKhoa) {
        thanhSearchChung().clear();
        thanhSearchChung().sendKeys(tuKhoa);
    }

    public void clickNhapLai() {
        nutNhapLai().click();
    }

    public void clickThoat() {
        nutThoat().click();
    }

    public String getTextMaDuAn() {
        return oMaDuAn().getAttribute("value").trim();
    }

    public String getTextTenDuAn() {
        return oTenDuAn().getAttribute("value").trim();
    }

    public String getTextDiaChi() {
        return oDiaChi().getAttribute("value").trim();
    }

    public String getTextGiuChoKTV() {
        return oGiuChoKTV().getAttribute("value").trim();
    }

    public String getTextGiuChoCTV() {
        return oGiuChoCTV().getAttribute("value").trim();
    }
    public void clickXacNhanPopup() {
        popupXacNhan().click();
    }
    public void clickHuyBoPopup() {
        popupHuyBo().click();
    }
}
