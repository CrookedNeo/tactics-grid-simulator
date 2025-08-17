package tactics;

/** Minimal CLI demo for the Tactics Grid Simulator. */
public class Main {
    public static void main(String[] args) {
        // Build a short path: [Castle] - T1 - T2 - T3 - [Camp]
        Tile castle = new Tile(); castle.buildCastle();
        Tile t1 = new Tile();
        Tile t2 = new Tile();
        Tile t3 = new Tile();
        Tile camp = new Tile();   camp.buildCamp();

        // Link path both directions
        castle.createPath(null, t1);
        t1.createPath(castle, t2);
        t2.createPath(t1, t3);
        t3.createPath(t2, camp);
        camp.createPath(t3, null);

        // Instantiate directly on their starting tiles (Fighter auto-adds itself)
        Bladesworn hero = new Bladesworn(castle);
        Monster m1 = new Monster(t3, 50, 2, 8);
        Monster m2 = new Monster(t3, 40, 2, 6);

        System.out.println("== Tactics Grid Simulator Demo ==");
        for (int turn = 1; turn <= 5; turn++) {
            System.out.println("\n-- Turn " + turn + " --");
            int sp = hero.takeAction();
            System.out.println("Hero acted. Skill points gained: " + sp);

            // Make a snapshot to iterate safely
            Monster[] monsT3 = t3.getMonsters();
            if (monsT3 != null) for (Monster mon : monsT3) if (mon != null) mon.takeAction();
            Monster[] monsT2 = t2.getMonsters();
            if (monsT2 != null) for (Monster mon : monsT2) if (mon != null) mon.takeAction();
            Monster[] monsT1 = t1.getMonsters();
            if (monsT1 != null) for (Monster mon : monsT1) if (mon != null) mon.takeAction();

            System.out.println(stateLine("Castle", castle));
            System.out.println(stateLine("T1", t1));
            System.out.println(stateLine("T2", t2));
            System.out.println(stateLine("T3", t3));
            System.out.println(stateLine("Camp", camp));
        }
    }

    private static String stateLine(String name, Tile tile) {
        int warriors = tile.getWarrior() == null ? 0 : 1;
        int monsters = tile.getNumOfMonsters();
        return String.format("%s: W=%d, M=%d", name, warriors, monsters);
    }
}
