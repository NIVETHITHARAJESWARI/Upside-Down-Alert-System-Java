public class Main {

    public static void main(String[] args) {

        //  Create characters
        Character eleven = new Character("Eleven", 90, "Telekinetic");
        Character dustin = new Character("Dustin", 50, "Strategist");
        Character mike = new Character("Mike", 60, "Leader");

        //  Generate random event
        EventGenerator generator = new EventGenerator();
        Event event = generator.generateEvent();

        //  Handle alert
        AlertSystem alertSystem = new AlertSystem();

        // Assign best character (simple logic)
        Character assignedCharacter = eleven; // default

        if (event.getDifficultyLevel() < 60) {
            assignedCharacter = dustin;
        } else if (event.getDifficultyLevel() < 80) {
            assignedCharacter = mike;
        }

        alertSystem.handleAlert(event, assignedCharacter);
    }
}

