package aqa_control_work.core;

import aqa_control_work.driver.DriverPool; // Правильний імпорт
import org.openqa.selenium.support.PageFactory;

public class PageFactoryManager {

    public static <T> T get(Class<T> pageClass) {
        T page = PageFactory.initElements(DriverPool.getDriver(), pageClass);
        return page;
    }
}