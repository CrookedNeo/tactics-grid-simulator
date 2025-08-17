package tactics;

public class Monster extends Fighter {
    private int rageLevel = 0;
    public static int BERSERK_THRESHOLD = 5; // Example threshold value

    public Monster(Tile position, double health, int weaponType, int attackDamage) {
        super(position, health, weaponType, attackDamage);
    }

    @Override
    public int takeAction() {
        Tile currentTile = this.getPosition();
        if (currentTile == null) return 0;

        if (currentTile.getWarrior() != null) {
            Warrior warrior = currentTile.getWarrior();
            warrior.takeDamage(this.getAttackDamage(), this.getWeaponType());
            currentTile.removeFighter(this);
            currentTile.addFighter(this);
        } else {
            Tile nextTile = currentTile.towardTheCastle();
            if (nextTile != null) {
                currentTile.removeFighter(this);
                nextTile.addFighter(this);
            }
        }

        if (this.rageLevel >= BERSERK_THRESHOLD) {
            currentTile = this.getPosition();
            if (currentTile != null) {
                if (currentTile.getWarrior() != null) {
                    Warrior warrior = currentTile.getWarrior();
                    warrior.takeDamage(this.getAttackDamage(), this.getWeaponType());
                    currentTile.removeFighter(this);
                    currentTile.addFighter(this);
                } else {
                    Tile nextTile = currentTile.towardTheCastle();
                    if (nextTile != null) {
                        currentTile.removeFighter(this);
                        nextTile.addFighter(this);
                    }
                }
            }
            this.rageLevel = 0;
        }
        return 0;
    }

    @Override
    public double takeDamage(double damage, int weaponTypeAttacker) {
        // Let Fighter handle damage scaling; Monster only adds rage behavior.
        int rageGain = 0;
        if (weaponTypeAttacker > this.getWeaponType()) {
            rageGain = Math.max(0, weaponTypeAttacker - this.getWeaponType());
        }
        double dealt = super.takeDamage(damage, weaponTypeAttacker);
        if (this.getHealth() > 0) this.rageLevel += rageGain;
        return dealt;
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (!(obj instanceof Monster)) return false;
        Monster other = (Monster) obj;
        return this.getAttackDamage() == other.getAttackDamage();
    }

    @Override
    public String toString() {
        return "Monster" + super.toString() + ", rageLevel=" + rageLevel;
    }
}
