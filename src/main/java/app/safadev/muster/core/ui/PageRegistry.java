package app.safadev.muster.core.ui;

import app.safadev.muster.core.Config;
import io.github.classgraph.ClassGraph;
import io.github.classgraph.ClassInfo;
import io.github.classgraph.ScanResult;

import java.util.HashMap;
import java.util.Map;

public class PageRegistry {

    private static final Map<String, Class<? extends Page>> PAGES = scan();

    private static Map<String, Class<? extends Page>> scan() {
        Map<String, Class<? extends Page>> pages = new HashMap<>();

        try (ScanResult scan = new ClassGraph()
                .enableClasspath()
                .enableClassInfo().
                enableAnnotationInfo().
                acceptPackages(Config.pagesPackage()).scan()) {
            for (ClassInfo info : scan.getClassesWithAnnotation(Alias.class)) {

                Class<?> found = Class.forName(info.getName());
                if (!Page.class.isAssignableFrom(found)) continue;
                Alias alias = found.getAnnotation(Alias.class);
                if (pages.containsKey(alias.value())) {
                    throw new IllegalStateException(
                            "Alias '" + alias.value() + "' is used by both "
                                    + pages.get(alias.value()).getSimpleName() + " and " + found.getSimpleName());
                }
                pages.put(alias.value(), found.asSubclass(Page.class));
            }

        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("Could not load a page class", e);
        }

        return pages;
    }

    public static Page page(String alias) {
        Class<? extends Page> type = PAGES.get(alias);
        if (type == null) {
            throw new IllegalArgumentException(
                    "No page with alias '" + alias + "'. Known pages: " + PAGES.keySet());
        }
        return PageFactory.create(type);
    }

}
