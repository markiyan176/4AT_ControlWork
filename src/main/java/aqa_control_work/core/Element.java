package aqa_control_work.core;

import org.openqa.selenium.WebElement;

public interface Element extends WebElement {
    boolean isDisplayedSafely();
}