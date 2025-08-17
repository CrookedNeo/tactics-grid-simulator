# Tactics Grid Simulator (Java)

An object-oriented miniature tactics/defense sandbox to demonstrate inheritance, grid navigation, and turn logic. 
Refactored from coursework into a standalone project with a simple CLI demo. Built 02/2025.

## Features
- **Grid model**: castle ↔ path ↔ camp with bi-directional links
- **Entities**: `Warrior` subclasses (`Bladesworn`, `Axebringer`, `Lanceforged`) and `Monster`s
- **Actions**: movement toward objectives; attacks; rage/berserk behavior for monsters
- **Demo**: `Main` builds a small map and runs a short simulation

## Build & Run (no dependencies)
```bash
# Compile
javac -d out $(find src -name "*.java")

# Run
java -cp out tactics.Main
```

> On Windows (PowerShell):
```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem -Recurse -Filter *.java | % { $_.FullName }
javac -d out $files
java -cp out tactics.Main
```

## Project layout
```
src/
  tactics/
    Main.java
    Fighter.java
    Warrior.java
    Bladesworn.java
    Axebringer.java
    Lanceforged.java
    Monster.java
    Tile.java
    MonsterTroop.java
```

## Notes
- Package name is `tactics` (lowercase, Java convention).
- This repo intentionally avoids course-specific files or graders and stands as an independent project.
- MIT licensed — feel free to use/modify.
