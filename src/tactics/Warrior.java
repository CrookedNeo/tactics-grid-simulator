package tactics;

public abstract class Warrior extends Fighter {
    private int requiredSkillPoints; // Skill points required to train the warrior.
    public static double CASTLE_DMG_REDUCTION = 0.2;

    public Warrior(Tile position, double health, int weaponType, int attackDamage, int requiredSkillPoints) {
        super(position, health, weaponType, attackDamage);
        this.requiredSkillPoints = requiredSkillPoints;
    }

    public int getTrainingCost() { return this.requiredSkillPoints; }

    @Override
    public double takeDamage(double damage, int weaponTypeAttacker) {
        double effectiveDamage = damage;
        if (this.getPosition() != null && this.getPosition().isCastle()) {
            effectiveDamage = damage * (1.0 - CASTLE_DMG_REDUCTION);
        }
        return super.takeDamage(effectiveDamage, weaponTypeAttacker);
    }

    @Override
    public String toString() {
        return "Warrior" + super.toString() + ", trainingCost=" + requiredSkillPoints;
    }
}
