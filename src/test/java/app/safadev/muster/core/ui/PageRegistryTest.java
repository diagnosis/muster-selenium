package app.safadev.muster.core.ui;

import app.safadev.muster.ui.pages.LoginPage;
import app.safadev.muster.ui.pages.components.Header;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class PageRegistryTest {

    @Test
    public void findsAPageByAlias() {
        Page page = PageRegistry.page("Login");
        assertInstanceOf(LoginPage.class, page);
    }

    @Test
    public void findsPagesInSubPackages() {
        Page page = PageRegistry.page("Header");
        assertInstanceOf(Header.class, page);
    }

    @Test
    public void unknownAliasIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> PageRegistry.page("Mahmut"));
    }

    @Test
    public void pageExposesElementsByAlias() {
        Element el = PageRegistry.page("Login").element("Log In");
        assertNotNull(el);
    }


}