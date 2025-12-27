public class Event {

    // Private variables
    private String eventName;
    private String location;
    private int difficultyLevel;

    //  Constructor
    public Event(String eventName, String location, int difficultyLevel) {
        this.eventName = eventName;
        this.location = location;
        this.difficultyLevel = difficultyLevel;
    }

    //  Getters
    public String getEventName() {
        return eventName;
    }

    public String getLocation() {
        return location;
    }

    public int getDifficultyLevel() {
        return difficultyLevel;
    }

    // 📤 Display event details
    public void displayEvent() {
        System.out.println(" Event        : " + eventName);
        System.out.println(" Location     : " + location);
        System.out.println(" Difficulty   : " + difficultyLevel);
        System.out.println("----------------------------");
    }
}
