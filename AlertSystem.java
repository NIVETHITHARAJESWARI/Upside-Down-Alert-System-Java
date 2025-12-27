public class AlertSystem {

    public void handleAlert(Event event, Character character) {

        System.out.println("\nUPSIDE DOWN ALERT");

        event.displayEvent();
        System.out.println("Assigned Character : " + character.getName());
        System.out.println("Character Power   : " + character.getPowerLevel());

        if (character.getPowerLevel() >= event.getDifficultyLevel()) {
            System.out.println("Mission Status : SUCCESS");
            System.out.println("Hawkins is safe!");
        } else {
            System.out.println("Mission Status : FAILED");
            System.out.println("Danger level increasing!");
        }

        System.out.println("==============================");
    }
}
