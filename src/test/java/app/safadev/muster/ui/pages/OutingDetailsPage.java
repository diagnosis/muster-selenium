package app.safadev.muster.ui.pages;

import app.safadev.muster.core.ui.Alias;
import app.safadev.muster.core.ui.Element;
import app.safadev.muster.core.ui.FindBy;
import app.safadev.muster.core.ui.Page;

public class OutingDetailsPage extends Page {

    @Alias("Title")
    @FindBy(css = "main h1")
    private Element title;

    @Alias("Destination")
    @FindBy(testId = "outing-destination")
    private Element destination;

    @Alias("Meeting point")
    @FindBy(testId = "outing-meet")
    private Element meetingPoint;

    public void open(String outingId){
        super.open("/outings/"+outingId);
    }

    public String title(){
        return title.text();
    }

    public String destination(){
        return destination.text();
    }

    public String meetingPoint(){
        return meetingPoint.text();
    }
}
