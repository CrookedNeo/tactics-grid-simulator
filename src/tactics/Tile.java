package tactics;

public class Tile {
    private boolean isCastle;
    private boolean isCamp;
    private boolean onThePath;
    private Tile towardTheCastle; // next tile toward the castle
    private Tile towardTheCamp;   // next tile toward the camp
    private Warrior warrior;
    private MonsterTroop troop;

    public Tile() {
        this.isCastle = false;
        this.isCamp = false;
        this.onThePath = false;
        this.towardTheCastle = null;
        this.towardTheCamp = null;
        this.warrior = null;
        this.troop = new MonsterTroop();
    }

    public Tile(boolean isCastle, boolean isCamp, boolean onThePath,
                Tile towardTheCastle, Tile towardTheCamp, Warrior warrior, MonsterTroop troop) {
        this.isCastle = isCastle;
        this.isCamp = isCamp;
        this.onThePath = onThePath;
        this.towardTheCastle = towardTheCastle;
        this.towardTheCamp = towardTheCamp;
        this.warrior = warrior;
        this.troop = troop;
    }

    public boolean isCastle() { return this.isCastle; }
    public boolean isCamp() { return this.isCamp; }
    public void buildCastle() { this.isCastle = true; }
    public void buildCamp() { this.isCamp = true; }
    public boolean isOnThePath() { return this.onThePath; }

    public Tile towardTheCastle() {
        if (!onThePath || isCastle) return null;
        return this.towardTheCastle;
    }
    public Tile towardTheCamp() {
        if (!onThePath || isCamp) return null;
        return this.towardTheCamp;
    }

    public void createPath(Tile towardCastle, Tile towardCamp) {
        if (towardCastle == null && !this.isCastle) {
            throw new IllegalArgumentException("toward castle is null but this tile is not the castle");
        }
        if (towardCamp == null && !this.isCamp) {
            throw new IllegalArgumentException("toward camp is null but this tile is not the camp");
        }
        this.towardTheCastle = towardCastle;
        this.towardTheCamp = towardCamp;
        this.onThePath = true;
    }

    public int getNumOfMonsters() { return this.troop.sizeOfTroop(); }
    public Warrior getWarrior() { return this.warrior; }
    public Monster getMonster() { return this.troop.getFirstMonster(); }
    public Monster[] getMonsters() { return this.troop.getMonsters(); }

    public boolean addFighter(Fighter fighter) {
        if (fighter instanceof Warrior) {
            if (this.warrior == null && !this.isCamp) {
                this.warrior = (Warrior) fighter;
                fighter.setPosition(this);
                return true;
            } else {
                return false;
            }
        } else if (fighter instanceof Monster) {
            if (this.isOnThePath()) {
                this.troop.addMonster((Monster) fighter);
                fighter.setPosition(this);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }

    public boolean removeFighter(Fighter fighter) {
        if (fighter instanceof Warrior) {
            if (fighter == this.warrior) {
                this.warrior = null;
                fighter.setPosition(null);
                return true;
            } else {
                return false;
            }
        } else if (fighter instanceof Monster) {
            boolean removed = this.troop.removeMonster((Monster) fighter);
            if (removed) {
                fighter.setPosition(null);
                return true;
            } else {
                return false;
            }
        }
        return false;
    }
}
