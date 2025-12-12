package aqa_control_work.core;

import org.openqa.selenium.WebElement;

public class Label extends BaseElement {
    public Label(WebElement wrappedElement) {
        super(wrappedElement);
    }

    public double getNumericText() {
        String text = getText();
        text = text.replaceAll("[^0-9.-]", "");
        return text.isEmpty() ? 0.0 : Double.parseDouble(text);
    }
}