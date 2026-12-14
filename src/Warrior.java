public class Warrior extends Character {
    public Warrior(String name, int power) {
        super(name, power);
    }

    @Override
    public String specialAbility() {
        return "Power Strike";
    }
}
