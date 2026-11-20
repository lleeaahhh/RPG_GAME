public class GameCharacter {
    private String name;
    private String ability;

    public GameCharacter(String name, String ability) {
        this.name = name;
        this.ability = ability;
    }

    public String getName() {
        return name;
    }

    public String getAbility() {
        return ability;
    }

    public String toString() {
        return name + " - " + ability;
    }
}

