public class Hacker extends Character {
    public Hacker(String name, int power) {
        super(name, power);
    }

    @Override
    public String specialAbility() {
        return "System Breach";
    }
}
