package app.safadev.muster.core.ui;

import app.safadev.muster.core.Config;
import app.safadev.muster.core.DriverManager;

import java.util.HashMap;
import java.util.Map;

public abstract class Page {

    private final Map<String, Element> elementMap = new HashMap<>();
    private final Map<String, Elements> elementsMap = new HashMap<>();

    protected Page() {
        PageFactory.init(this);
    }

    void register(String alias, Element element) {
        elementMap.put(alias, element);
    }

    void register(String alias, Elements elements) {
        elementsMap.put(alias, elements);
    }

    public Element element(String alias) {
        Element found = elementMap.get(alias);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No element '" + alias + "' on " + getClass().getSimpleName()
                            + ". Known: " + elementMap.keySet());
        }
        return found;
    }

    public Elements elements(String alias) {
        Elements found = elementsMap.get(alias);
        if (found == null) {
            throw new IllegalArgumentException(
                    "No elements '" + alias + "' on " + getClass().getSimpleName()
                            + ". Known: " + elementsMap.keySet());
        }
        return found;
    }

    public void open(String... args) {
        Path path = this.getClass().getAnnotation(Path.class);
        if (path == null) {
            throw new IllegalStateException(getClass().getSimpleName() + " has no @Path, so it cannot be opened");
        }
        String pathVal = path.value();
        for (String arg : args) {
            pathVal = pathVal.replaceFirst("\\{[^}]+}", arg);
        }
        if (pathVal.contains("{")) {
            throw new IllegalArgumentException(getClass().getSimpleName() + " path '" + path.value()
                    + "' needs more values than the " + args.length + " given");
        }
        DriverManager.get().get(Config.baseUrl() + pathVal);
    }
}
