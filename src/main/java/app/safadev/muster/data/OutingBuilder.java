package app.safadev.muster.data;

import app.safadev.muster.api.Types.CreateOutingInput;
import app.safadev.muster.api.Types.Difficulty;
import app.safadev.muster.api.Types.Pace;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Builds a CreateOutingInput. A new builder starts from a random trail with a
 * unique title and a random start time; each setter overrides one of those
 * values. Java's version of uniqueOuting(overrides) in the Playwright suite.
 *
 *   new OutingBuilder().build()                          // fully random
 *   new OutingBuilder().maxSize(4).hostSeats(4).build()  // two overrides
 */
public final class OutingBuilder {

    // One row of preset data. Private: only this class uses it.
    private record Trail(String title, String destination, String meetLabel,
                         int maxSize, int hostSeats, int costCents,
                         Difficulty difficulty, Pace pace, String notes) {}

    private static final List<Integer> HOURS = List.of(48, 72, 96, 120);

    private static final List<Trail> TRAILS = List.of(
            new Trail("Poo Poo Point", "Issaquah", "South Bellevue P&R", 10, 3, 350, Difficulty.MODERATE, Pace.RELAXED, "Paraglider launch views at the top"),
            new Trail("Rattlesnake Ledge", "North Bend", "Eastgate P&R", 8, 4, 2550, Difficulty.EASY, Pace.RELAXED, "Busy trail — early start"),
            new Trail("Mount Si", "North Bend", "Issaquah Highlands P&R", 6, 3, 450, Difficulty.HARD, Pace.MODERATE, "Bring plenty of water, 3100 ft gain"),
            new Trail("Little Si", "North Bend", "Eastgate P&R", 8, 4, 0, Difficulty.EASY, Pace.RELAXED, "Good first hike of the season"),
            new Trail("Mailbox Peak", "North Bend", "South Bellevue P&R", 4, 4, 550, Difficulty.HARD, Pace.FAST, "New trail up, old trail down for the brave"),
            new Trail("Twin Falls", "Olallie State Park", "Eastgate P&R", 10, 3, 0, Difficulty.EASY, Pace.RELAXED, "Waterfall viewpoint, kid-friendly"),
            new Trail("Snow Lake", "Snoqualmie Pass", "Issaquah TC", 8, 3, 400, Difficulty.MODERATE, Pace.MODERATE, "Alpine lake, lingering snow in early season"),
            new Trail("Franklin Falls", "Snoqualmie Pass", "North Bend P&R", 12, 4, 200, Difficulty.EASY, Pace.RELAXED, "Short walk, big waterfall"),
            new Trail("Granite Mountain", "Snoqualmie Pass", "Eastgate P&R", 6, 3, 500, Difficulty.HARD, Pace.FAST, "Fire lookout at the summit, avalanche risk in spring"),
            new Trail("Melakwa Lake", "Denny Creek", "Issaquah Highlands P&R", 6, 4, 450, Difficulty.HARD, Pace.MODERATE, "Cross the famous waterslide slabs"),
            new Trail("Lake Serene", "Index", "Lynnwood TC", 8, 4, 600, Difficulty.HARD, Pace.MODERATE, "Bridal Veil Falls spur is worth it"),
            new Trail("Wallace Falls", "Gold Bar", "Lynnwood TC", 10, 3, 500, Difficulty.MODERATE, Pace.RELAXED, "Three tiers of falls, well-graded trail"),
            new Trail("Heybrook Lookout", "Index", "Monroe P&R", 8, 4, 350, Difficulty.EASY, Pace.RELAXED, "Short climb to a staffed fire lookout"),
            new Trail("Lake 22", "Mountain Loop Highway", "Everett Station", 6, 3, 500, Difficulty.MODERATE, Pace.MODERATE, "Old-growth cedar and a cirque lake"),
            new Trail("Heather Lake", "Mountain Loop Highway", "Everett Station", 8, 4, 500, Difficulty.MODERATE, Pace.RELAXED, "Boardwalk loop around the lake"),
            new Trail("Mount Pilchuck", "Granite Falls", "Lynnwood TC", 6, 3, 600, Difficulty.HARD, Pace.MODERATE, "Lookout scramble at the top — gloves help"),
            new Trail("Big Four Ice Caves", "Mountain Loop Highway", "Everett Station", 12, 4, 400, Difficulty.EASY, Pace.RELAXED, "View caves from a distance — never enter"),
            new Trail("Skyline Trail", "Mount Rainier — Paradise", "Tacoma Dome Station", 8, 4, 900, Difficulty.HARD, Pace.MODERATE, "Wildflower season is unreal, park pass needed"),
            new Trail("Tolmie Peak", "Mount Rainier — Mowich", "Puyallup P&R", 6, 3, 800, Difficulty.MODERATE, Pace.MODERATE, "Eunice Lake + lookout views of Rainier"),
            new Trail("Naches Peak Loop", "Chinook Pass", "Enumclaw P&R", 8, 4, 700, Difficulty.EASY, Pace.RELAXED, "Loop clockwise for Rainier views"),
            new Trail("Colchuck Lake", "Leavenworth", "Monroe P&R", 6, 3, 1050, Difficulty.HARD, Pace.FAST, "Enchantments gateway — permits for overnight only"),
            new Trail("Icicle Ridge", "Leavenworth", "Monroe P&R", 8, 4, 950, Difficulty.MODERATE, Pace.MODERATE, "Switchbacks with Leavenworth views"),
            new Trail("Maple Pass Loop", "North Cascades", "Everett Station", 6, 3, 1200, Difficulty.HARD, Pace.MODERATE, "Best larches in October"),
            new Trail("Blue Lake", "North Cascades", "Everett Station", 8, 4, 1100, Difficulty.EASY, Pace.RELAXED, "Short alpine gem off Highway 20"),
            new Trail("Cascade Pass", "North Cascades", "Burlington P&R", 6, 3, 1200, Difficulty.MODERATE, Pace.MODERATE, "Gravel road to trailhead — high clearance helps"),
            new Trail("Oyster Dome", "Chuckanut Mountains", "Burlington P&R", 8, 4, 600, Difficulty.MODERATE, Pace.MODERATE, "Samish Bay overlook at the top"),
            new Trail("Ebey's Landing", "Whidbey Island", "Mukilteo Ferry", 10, 4, 700, Difficulty.EASY, Pace.RELAXED, "Bluff loop over the Sound — ferry ride included in the fun"),
            new Trail("Dungeness Spit", "Sequim", "Edmonds Ferry", 8, 4, 900, Difficulty.EASY, Pace.RELAXED, "Longest sand spit in the US — check tides"),
            new Trail("Mount Storm King", "Lake Crescent", "Edmonds Ferry", 4, 4, 1100, Difficulty.HARD, Pace.FAST, "Rope-assisted final scramble — confident hikers only"),
            new Trail("Hurricane Hill", "Olympic National Park", "Edmonds Ferry", 8, 3, 1000, Difficulty.MODERATE, Pace.RELAXED, "Paved-ish path, panoramic Olympics")
    );

    // The builder's state. Not final: setters change these until build() is called.
    private String title;
    private String destination;
    private String meetLabel;
    private Double meetLat;      // stays null unless set
    private Double meetLng;      // stays null unless set
    private String startsAt;
    private int maxSize;
    private int hostSeats;
    private Integer costPerSeatCents;
    private Difficulty difficulty;
    private Pace pace;
    private String notes;
    private String endsAt;       // stays null unless set

    // Runs on every `new OutingBuilder()`, so each builder gets fresh random defaults.
    public OutingBuilder() {
        Trail trail = pick(TRAILS);
        int hours = pick(HOURS);

        this.title = trail.title() + " " + Identities.tag();
        this.destination = trail.destination();
        this.meetLabel = trail.meetLabel();
        this.maxSize = trail.maxSize();
        this.hostSeats = trail.hostSeats();
        this.costPerSeatCents = trail.costCents();
        this.difficulty = trail.difficulty();
        this.pace = trail.pace();
        this.notes = trail.notes();
        this.startsAt = hoursFromNow(hours);
    }

    // Generic: works for a List<Trail> and a List<Integer> alike.
    private static <T> T pick(List<T> items) {
        return items.get(ThreadLocalRandom.current().nextInt(items.size()));
    }

    /** ISO-8601 UTC timestamp this many hours from now. Negative values give a past time. */
    public static String hoursFromNow(int hours) {
        return Instant.now().plus(Duration.ofHours(hours)).toString();
    }

    // Overrides. Each sets one field and returns the builder so calls chain.

    public OutingBuilder title(String title) {
        this.title = title;
        return this;
    }

    public OutingBuilder destination(String destination) {
        this.destination = destination;
        return this;
    }

    public OutingBuilder meetLabel(String meetLabel) {
        this.meetLabel = meetLabel;
        return this;
    }

    public OutingBuilder meetPoint(double lat, double lng) {
        this.meetLat = lat;
        this.meetLng = lng;
        return this;
    }

    public OutingBuilder startsAt(String startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public OutingBuilder endsAt(String endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public OutingBuilder maxSize(int maxSize) {
        this.maxSize = maxSize;
        return this;
    }

    public OutingBuilder hostSeats(int hostSeats) {
        this.hostSeats = hostSeats;
        return this;
    }

    public OutingBuilder costPerSeatCents(int costPerSeatCents) {
        this.costPerSeatCents = costPerSeatCents;
        return this;
    }

    public OutingBuilder difficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        return this;
    }

    public OutingBuilder pace(Pace pace) {
        this.pace = pace;
        return this;
    }

    public OutingBuilder notes(String notes) {
        this.notes = notes;
        return this;
    }

    public CreateOutingInput build() {
        return new CreateOutingInput(
                title, destination, meetLabel,
                meetLat, meetLng,
                startsAt, maxSize,
                hostSeats, costPerSeatCents, difficulty,
                pace, notes, endsAt);
    }
}