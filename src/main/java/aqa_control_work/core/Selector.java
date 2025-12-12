package aqa_control_work.core;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class Selector extends BaseElement {
    public Selector(WebElement wrappedElement) {
        super(wrappedElement);
    }

    public void selectByVisibleText(String text) {
        new Select(this).selectByVisibleText(text);
    }
}