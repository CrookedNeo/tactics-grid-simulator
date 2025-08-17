package tactics;

public class Lanceforged extends Warrior {
    public static double BASE_HEALTH = 90.0;
    public static int BASE_COST = 60;
    public static int WEAPON_TYPE = 3;
    public static int BASE_ATTACK_DAMAGE = 15;
    
    private int piercingPower;
    private int actionRange;

    public Lanceforged(Tile tile, int piercingPower, int actionRange) {
        super(tile, BASE_HEALTH, WEAPON_TYPE, BASE_ATTACK_DAMAGE, BASE_COST);
        this.piercingPower = piercingPower;
        this.actionRange = actionRange;
    }

    @Override
    public int takeAction() {
        Tile currentTile = this.getPosition();
        if (currentTile == null) return 0;

        Tile targetTile = null;
        Tile tempTile = currentTile;
        for (int i = 0; i < actionRange; i++) {
            tempTile = tempTile.towardTheCamp();
            if (tempTile == null) break;
            if (tempTile.isOnThePath() && !tempTile.isCamp() && tempTile.getNumOfMonsters() > 0) {
                targetTile = tempTile;
                break;
            }
        }
        if (targetTile == null) return 0;

        int troopSize = targetTile.getNumOfMonsters();
        int n = Math.min(piercingPower, troopSize);
        Monster[] monsters = targetTile.getMonsters();
        if (monsters == null || monsters.length == 0) return 0;

        int totalPoints = 0;
        int count = 0;
        for (int j = 0; j < n; j++) {
            double damageDealt = monsters[j].takeDamage(BASE_ATTACK_DAMAGE, WEAPON_TYPE);
            int points = (int) Math.floor((double) BASE_ATTACK_DAMAGE / (damageDealt + 1));
            totalPoints += points;
            count++;
        }
        if (count > 0) totalPoints = totalPoints / count;
        return totalPoints;
    }

    @Override
    public String toString() {
        return "Lanceforged" + super.toString() +
               ", piercingPower=" + piercingPower +
               ", actionRange=" + actionRange;
    }
}
