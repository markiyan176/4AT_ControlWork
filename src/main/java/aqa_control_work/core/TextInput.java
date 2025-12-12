package aqa_control_work.core;

import org.openqa.selenium.WebElement;

public class TextInput extends BaseElement {
    public TextInput(WebElement wrappedElement) {
        super(wrappedElement);
    }

    public void type(String text) {
        clear();
        sendKeys(text);
    }
}