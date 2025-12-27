import java.util.Random;

public class EventGenerator {

    //  Random object
    private Random random = new Random();

    //  Method to generate random event
    public Event generateEvent() {

        //  Predefined events
        Event[] events = {
            new Event("Gate Opened", "Hawkins Lab", 80),
            new Event("Demogorgon Attack", "Forest", 90),
            new Event("Power Failure", "Starcourt Mall", 40),
            new Event("Strange Signals", "School", 60)
        };

        //  Pick random event
        int index = random.nextInt(events.length);

        return events[index];
    }
}

