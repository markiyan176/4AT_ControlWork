package aqa_control_work.core;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.pagefactory.DefaultFieldDecorator;
import org.openqa.selenium.support.pagefactory.ElementLocator;
import org.openqa.selenium.support.pagefactory.ElementLocatorFactory;

import java.lang.reflect.Field;

public class CustomFieldDecorator extends DefaultFieldDecorator {

    public CustomFieldDecorator(ElementLocatorFactory factory) {
        super(factory);
    }

    @Override
    public Object decorate(ClassLoader loader, Field field) {
        if (Element.class.isAssignableFrom(field.getType()) && field.isAnnotationPresent(FindBy.class)) {
            ElementLocator locator = factory.createLocator(field);
            if (locator == null) {
                return null;
            }

            WebElement proxyElement = proxyForLocator(loader, locator);

            try {
                return field.getType()
                        .getConstructor(WebElement.class)
                        .newInstance(proxyElement);
            } catch (Exception e) {
                throw new RuntimeException("Failed to create element wrapper: " + field.getName(), e);
            }
        }
        return super.decorate(loader, field);
    }
}