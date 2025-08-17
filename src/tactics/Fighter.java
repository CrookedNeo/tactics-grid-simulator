package tactics;

public abstract class Fighter {
    private Tile position; // fighter's position
    private double health;  // hp of fighter
    private int weaponType;  // higher = better
    private int attackDamage;

    public Fighter(Tile position, double health, int weaponType, int attackDamage){
        this.position = position;
        this.health = health;
        this.weaponType = weaponType;
        this.attackDamage = attackDamage;

        if (position != null) {
            boolean added = position.addFighter(this);
            if (!added) {
                throw new IllegalArgumentException("Unable to add fighter to the specified tile.");
            }
        }
    }

    public final Tile getPosition() { return this.position; }
    public final double getHealth() { return this.health; }
    public final int getWeaponType() { return this.weaponType; }
    public final int getAttackDamage () { return this.attackDamage; }

    public void setPosition(Tile position2){ this.position = position2; }

    public double takeDamage(double damage, int weaponTypeAttacker) {
        double actualDamage;
        if (weaponTypeAttacker > this.weaponType){
            actualDamage = 1.5*damage;
        } else if (weaponTypeAttacker < this.weaponType){
            actualDamage = 0.5*damage;
        } else {
            actualDamage = damage;
        }
        this.health -= actualDamage;
        if (this.health <= 0 && this.position != null) {
            this.position.removeFighter(this);
        }
        return actualDamage;
    }

    public abstract int takeAction();

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Fighter other = (Fighter) obj;
        if (this.position != other.position) return false;
        return Math.abs(this.health - other.health) <= 0.001;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[health=" + health +
            ", weaponType=" + weaponType +
            ", attackDamage=" + attackDamage +
            ", position=" + (position != null ? "Tile@" + position.hashCode() : "null") +
            "]";
    }
}
