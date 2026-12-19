package app.safadev.muster.core.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;

import java.util.HashMap;
import java.util.Map;

public abstract class Page {

    private final Map<String, Element> elements = new HashMap<>();

    protected Page() {
        PageFactory.init(this);
    }

    void register(String alias, Element element) {
        elements.put(alias, element);
    }

    public Element element(String alias) {
        Element found = elements.get(alias);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No element '" + alias + "' on " + getClass().getSimpleName()
                            + ". Known: " + elements.keySet());
        }
        return found;
    }

    protected void open(String path) {
        DriverManager.get().get(Config.baseUrl() + path);
    }
}
