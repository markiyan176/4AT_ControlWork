package aqa_control_work.business;

import aqa_control_work.core.WebElementWrapper;
import aqa_control_work.pages.TransferPage;
import aqa_control_work.data.TransferData;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class TransferBO {

    private WebDriver driver;
    private TransferPage transferPage;
    private WebElementWrapper elementWrapper;
    private WebDriverWait wait;

    public TransferBO(WebDriver driver, TransferPage transferPage) {
        this.driver = driver;
        this.transferPage = transferPage;
        this.elementWrapper = new WebElementWrapper(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void login(TransferData data) {
        elementWrapper.type(transferPage.getUsername(), data.getUsername());
        elementWrapper.type(transferPage.getPassword(), data.getPassword());
        elementWrapper.click(transferPage.getLoginBtn());
    }

    // ЗМІНА: Метод тепер повертає boolean (true/false)
    public boolean processTransferAndVerify(TransferData data) throws InterruptedException {
        // --- КРОК 1: Зберігаємо баланси ДО переказу ---
        elementWrapper.click(transferPage.getAccountsOverviewBtn());

        // Чекаємо, поки з'явиться перший елемент таблиці
        WebElement firstNumber = wait.until(ExpectedConditions.visibilityOf(transferPage.getfirstNumber()));
        String firstAccountNum = firstNumber.getText().trim();
        double initialFirstBill = elementWrapper.getNumericText(transferPage.getfirstBill());

        WebElement secondNumber = wait.until(ExpectedConditions.visibilityOf(transferPage.getsecondNumber()));
        String secondAccountNum = secondNumber.getText().trim();
        double initialSecondBill = elementWrapper.getNumericText(transferPage.getsecondBill());

        // --- КРОК 2: Виконуємо переказ ---
        elementWrapper.click(transferPage.getTransferFunds());
        wait.until(ExpectedConditions.visibilityOf(transferPage.getAmount()));
        elementWrapper.type(transferPage.getAmount(), data.getValue());

        double transferAmount = Double.parseDouble(data.getValue());

        WebElement fromDropdownElement = wait.until(ExpectedConditions.elementToBeClickable(transferPage.getFromAccount()));
        Select fromSelect = new Select(fromDropdownElement);
        fromSelect.selectByVisibleText(firstAccountNum);

        WebElement toDropdownElement = wait.until(ExpectedConditions.elementToBeClickable(transferPage.getToAccount()));
        Select toSelect = new Select(toDropdownElement);
        toSelect.selectByVisibleText(secondAccountNum);

        elementWrapper.click(transferPage.getTransfer());

        // --- КРОК 3: Отримуємо баланси ПІСЛЯ переказу ---
        // 1. Клікаємо на огляд рахунків
        elementWrapper.click(transferPage.getAccountsOverviewBtn());

        // !!! ВАЖЛИВЕ ВИПРАВЛЕННЯ ТУТ !!!
        // Ми повинні почекати, поки елемент з балансом стане видимим після перезавантаження сторінки.
        // Без цього wait Selenium шукає елемент у пустій таблиці або на старій сторінці.
        wait.until(ExpectedConditions.visibilityOf(transferPage.getfirstBill()));

        // Тепер безпечно беремо текст
        double finalFirstBill = elementWrapper.getNumericText(transferPage.getfirstBill());
        double finalSecondBill = elementWrapper.getNumericText(transferPage.getsecondBill());

        // --- КРОК 4: Логіка перевірки ---
        boolean isDebitCorrect = Math.abs(finalFirstBill - (initialFirstBill - transferAmount)) < 0.01;
        boolean isCreditCorrect = Math.abs(finalSecondBill - (initialSecondBill + transferAmount)) < 0.01;

        return isDebitCorrect && isCreditCorrect;
    
    }
}