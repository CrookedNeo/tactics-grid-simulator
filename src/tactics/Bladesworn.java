package tactics;

public class Bladesworn extends Warrior {
    public static double BASE_HEALTH = 100.0;
    public static int BASE_COST = 50;
    public static int WEAPON_TYPE = 3;
    public static int BASE_ATTACK_DAMAGE = 20;

    public Bladesworn(Tile position) {
        super(position, BASE_HEALTH, WEAPON_TYPE, BASE_ATTACK_DAMAGE, BASE_COST);
    }

    @Override
    public int takeAction() {
        int skillPointsGained = 0;
        double damageDealt = 0;
        Tile currentTile = this.getPosition();
        if (currentTile == null) return 0;

        Monster firstMonster = currentTile.getMonster();
        if (firstMonster != null) {
            damageDealt = firstMonster.takeDamage(this.getAttackDamage(), this.getWeaponType());
        } else {
            Tile nextTile = currentTile.towardTheCamp();
            if (nextTile != null && !nextTile.isCamp() && nextTile.getWarrior() == null) {
                currentTile.removeFighter(this);
                nextTile.addFighter(this);
            }
        }
        skillPointsGained = (int) Math.floor((double) BASE_ATTACK_DAMAGE / (damageDealt + 1)) + 1;
        return skillPointsGained;
    }

    @Override
    public String toString() { return "Bladesworn" + super.toString(); }
}
