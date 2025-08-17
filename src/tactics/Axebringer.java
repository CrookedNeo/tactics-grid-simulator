package tactics;

public class Axebringer extends Warrior {
    public static double BASE_HEALTH = 120.0;
    public static int BASE_COST = 70;
    public static int WEAPON_TYPE = 2;
    public static int BASE_ATTACK_DAMAGE = 30;
    private boolean hasThrownAxe = false;

    public Axebringer(Tile position) {
        super(position, BASE_HEALTH, WEAPON_TYPE, BASE_ATTACK_DAMAGE, BASE_COST);
    }

    @Override
    public int takeAction() {
        if (hasThrownAxe) {
            hasThrownAxe = false;
            return 0;
        }

        Tile currentTile = this.getPosition();
        if (currentTile == null) return 0;

        int skillPointsGained = 0;
        double damageDealt = 0;

        Monster monster = currentTile.getMonster();
        if (monster != null) {
            damageDealt = monster.takeDamage(BASE_ATTACK_DAMAGE, WEAPON_TYPE);
            skillPointsGained = (int) Math.floor((double) BASE_ATTACK_DAMAGE / (damageDealt + 1)) + 1;
            return skillPointsGained;
        } else {
            Tile nextTile = currentTile.towardTheCamp();
            if (nextTile != null && !nextTile.isCamp()) {
                Monster nextMonster = nextTile.getMonster();
                if (nextMonster != null) {
                    damageDealt = nextMonster.takeDamage(BASE_ATTACK_DAMAGE, WEAPON_TYPE);
                    skillPointsGained = (int) Math.floor((double) BASE_ATTACK_DAMAGE / (damageDealt + 1)) + 1;
                    hasThrownAxe = true;
                    return skillPointsGained;
                }
            }
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Axebringer" + super.toString() + ", hasThrownAxe=" + hasThrownAxe;
    }
}
