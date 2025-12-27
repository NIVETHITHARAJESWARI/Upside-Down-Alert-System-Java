public class Character {

    //  Private variables (Encapsulation)
    private String name;
    private int powerLevel;
    private String role;

    //  Constructor
    public Character(String name, int powerLevel, String role) {
        this.name = name;
        this.powerLevel = powerLevel;
        this.role = role;
    }

    //  Getters
    public String getName() {
        return name;
    }

    public int getPowerLevel() {
        return powerLevel;
    }

    public String getRole() {
        return role;
    }

    // 📤 Display character details
    public void displayCharacter() {
        System.out.println("Character Name : " + name);
        System.out.println("Power Level   : " + powerLevel);
        System.out.println("Role          : " + role);
        System.out.println("----------------------------");
    }
}
