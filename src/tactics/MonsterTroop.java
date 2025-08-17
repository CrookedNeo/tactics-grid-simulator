package tactics;

public class MonsterTroop {
    private Monster[] monsters;
    private int numOfMonsters;

    public MonsterTroop() {
        this.monsters = new Monster[0];
        this.numOfMonsters = 0;
    }

    public int sizeOfTroop() { return numOfMonsters; }

    public Monster[] getMonsters() {
        Monster[] copy = new Monster[numOfMonsters];
        for (int i = 0; i < numOfMonsters; i++) copy[i] = this.monsters[i];
        return copy;
    }

    public Monster getFirstMonster() {
        if (numOfMonsters == 0) return null;
        return this.monsters[0];
    }

    public void addMonster(Monster monster) {
        if (numOfMonsters == monsters.length) resizeArray();
        this.monsters[numOfMonsters] = monster;
        numOfMonsters++;
    }

    private void resizeArray() {
        Monster[] bigger = new Monster[monsters.length + 1];
        for (int i = 0; i < monsters.length; i++) bigger[i] = this.monsters[i];
        monsters = bigger;
    }

    public boolean removeMonster(Monster monster) {
        for (int i = 0; i < numOfMonsters; i++) {
            if (monsters[i] == monster) {
                for (int j = i; j < numOfMonsters - 1; j++) monsters[j] = monsters[j + 1];
                monsters[numOfMonsters - 1] = null;
                numOfMonsters--;
                return true;
            }
        }
        return false;
    }
}
