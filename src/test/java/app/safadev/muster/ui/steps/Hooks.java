package app.safadev.muster.ui.steps;

import app.safadev.muster.core.DriverManager;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    @After
    public void cleanUp(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                var bytes = ((TakesScreenshot) DriverManager.get()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(bytes, "image/png", "screenshot");
            }
        } finally {
            DriverManager.quitAll();
        }
    }
}
