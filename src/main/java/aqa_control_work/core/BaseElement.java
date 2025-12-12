package aqa_control_work.core;

import aqa_control_work.driver.DriverPool;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public abstract class BaseElement implements Element {

    protected WebElement wrappedElement;

    public BaseElement(WebElement wrappedElement) {
        this.wrappedElement = wrappedElement;
    }

    protected WebDriverWait getWait() {
        return new WebDriverWait(DriverPool.getDriver(), Duration.ofSeconds(10));
    }

    @Override
    public boolean isDisplayedSafely() {
        try {
            return getWait().until(ExpectedConditions.visibilityOf(wrappedElement)).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    @Override
    public void click() {
        getWait().until(ExpectedConditions.elementToBeClickable(wrappedElement));
        wrappedElement.click();
    }

    @Override
    public void submit() {
        wrappedElement.submit();
    }

    @Override
    public void sendKeys(CharSequence... keysToSend) {
        getWait().until(ExpectedConditions.visibilityOf(wrappedElement));
        wrappedElement.sendKeys(keysToSend);
    }

    @Override
    public void clear() {
        getWait().until(ExpectedConditions.visibilityOf(wrappedElement));
        wrappedElement.clear();
    }

    @Override
    public String getTagName() {
        return wrappedElement.getTagName();
    }

    @Override
    public String getAttribute(String name) {
        return wrappedElement.getAttribute(name);
    }

    @Override
    public boolean isSelected() {
        return wrappedElement.isSelected();
    }

    @Override
    public boolean isEnabled() {
        return wrappedElement.isEnabled();
    }

    @Override
    public String getText() {
        getWait().until(ExpectedConditions.visibilityOf(wrappedElement));
        return wrappedElement.getText();
    }

    @Override
    public List<WebElement> findElements(By by) {
        return wrappedElement.findElements(by);
    }

    @Override
    public WebElement findElement(By by) {
        return wrappedElement.findElement(by);
    }

    @Override
    public boolean isDisplayed() {
        return wrappedElement.isDisplayed();
    }

    @Override
    public Point getLocation() {
        return wrappedElement.getLocation();
    }

    @Override
    public Dimension getSize() {
        return wrappedElement.getSize();
    }

    @Override
    public Rectangle getRect() {
        return wrappedElement.getRect();
    }

    @Override
    public String getCssValue(String propertyName) {
        return wrappedElement.getCssValue(propertyName);
    }

    @Override
    public <X> X getScreenshotAs(OutputType<X> target) throws WebDriverException {
        return wrappedElement.getScreenshotAs(target);
    }

    @Override
    public String getDomAttribute(String name) {
        return wrappedElement.getDomAttribute(name);
    }

    @Override
    public String getDomProperty(String name) {
        return wrappedElement.getDomProperty(name);
    }

    @Override
    public SearchContext getShadowRoot() {
        return wrappedElement.getShadowRoot();
    }
}