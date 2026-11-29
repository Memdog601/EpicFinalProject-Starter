public class Explorer extends Character {
    public Explorer(String name, int power) {
        super(name, power);
    }

    @Override
    public String specialAbility() {
        return "Treasure Scan";
    }
}
