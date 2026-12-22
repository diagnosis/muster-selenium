package app.safadev.muster.ui.pages;

import app.safadev.muster.core.ui.*;

@Path("/outings/{id}")
@Alias("Outing details")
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

    @Alias("Who's going")
    @FindBy(css = "[data-testid='roster-host'], [data-testid='roster-member']")
    private Elements whosGoing;

    @Alias("Request to join")
    @FindBy(xpath = "//button[normalize-space()='Request to join' and not(@type='submit')]")
    private Element requestToJoin;

    @Alias("Rider")
    @FindBy(xpath = "//label[normalize-space()='Rider']")
    private Element rider;

    @Alias("Send request")
    @FindBy(css = "form[aria-label='Join outing'] button[type='submit']")
    private Element sendRequest;

    @Alias("Slot message")
    @FindBy(testId = "slot-message")
    private Element slotMessage;

    @Alias("First request")
    @FindBy(css = "[data-testid='request-item']")
    private Element firstRequest;

    @Alias("Accept")
    @FindBy(xpath = "//button[normalize-space()='Accept']")
    private Element accept;

    @Alias("Decline")
    @FindBy(xpath = "//button[normalize-space()='Decline']")
    private Element decline;

    @Alias("Comment box")
    @FindBy(css = "form[aria-label='Add Comment'] textarea")
    private Element commentBox;

    @Alias("Post comment")
    @FindBy(css = "form[aria-label='Add Comment'] button[type='submit']")
    private Element postComment;

    @Alias("Comments")
    @FindBy(testId = "comment-body")
    private Elements comments;

    @Alias("Full warning")
    @FindBy(testId = "slot-full-warning")
    private Element fullWarning;

    public void open(String outingId) {
        super.open(outingId);
    }

    public String title() {
        return title.text();
    }

    public String destination() {
        return destination.text();
    }

    public String meetingPoint() {
        return meetingPoint.text();
    }
}
