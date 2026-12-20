package app.safadev.muster.ui.steps;

import app.safadev.muster.core.DriverManager;
import io.cucumber.java.After;

public class Hooks {

    @After
    public void cleanUp(){
        DriverManager.quitAll();
    }
}
