package app.safadev.muster.core.ui;

import org.openqa.selenium.By;

import java.lang.reflect.Field;

public final class PageFactory {

    private PageFactory() {
    }

    public static void init(Page page) {
        try {
            for (Field field : page.getClass().getDeclaredFields()) {

                FindBy findBy = field.getAnnotation(FindBy.class);

                if (findBy == null) continue;

                var type = field.getType();
                Alias alias = field.getAnnotation(Alias.class);
                String name;
                if (alias == null || alias.value().isEmpty()) {
                    name = field.getName();
                } else {
                    name = alias.value();
                }
                field.setAccessible(true);
                if (type == Element.class) {
                    Element el = new Element(name, toBy(findBy));
                    field.set(page, el);
                    page.register(name, el);
                } else if (type == Elements.class) {
                    Elements els = new Elements(name, toBy(findBy));
                    field.set(page, els);
                    page.register(name, els);
                } else {
                    throw new IllegalArgumentException(page.getClass().getSimpleName() + "." + field.getName()
                            + " has @FindBy but is a " + type.getSimpleName() + "; use Element or Elements");
                }

            }
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(
                    "Could not fill elements of " + page.getClass().getSimpleName(), e);
        }
    }

    public static <T extends Page> T create(Class<T> pageClass) {
        try {
            return pageClass.getDeclaredConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException("Could not create page " + pageClass.getSimpleName(), e);
        }
    }

    public static By toBy(FindBy findBy) {
        if (!findBy.xpath().isEmpty()) {
            return By.xpath(findBy.xpath());
        } else if (!findBy.css().isEmpty()) {
            return By.cssSelector(findBy.css());
        } else if (!findBy.testId().isEmpty()) {
            return By.cssSelector("[data-testid='" + findBy.testId() + "']");
        } else if (!findBy.linkText().isEmpty()) {
            return By.linkText(findBy.linkText());
        }

        throw new IllegalArgumentException("no matching selector");
    }
}
