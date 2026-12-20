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
