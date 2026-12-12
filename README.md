# Mutant Skeleton Armor Tweaks

**Mutant Skeleton Armor Tweaks (MSAT)** is an add-on that aims to customize and balance the effects from the Mutant Skeleton armor set from Fuzs' Mutant Monsters mod.

---

## Features

### In game config
- Toggle each armor piece's default effect in the in game config (or the config file).
- Config is synced from servers to clients upon joining.
- Only OPed players can modify the mod's settings in game. Singleplayer worlds are not affected by this.
- The config screen needs **[YACL](https://www.curseforge.com/minecraft/mc-mods/yacl)**. Without it, the config file still works.

### Crossbow compatibility
- A config toggle allows the Mutant Skeleton Chestplate to buff crossbow draw speed. (Also buffs other weapons with the `#c:ranged_weapons`, `#forge:tools/bows` or `#forge:tools/crossbows` tags)

### Mutant Skeleton Skull
- The skull can be enchanted in the enchanting table and the anvil with armor and helmet enchantments, such as Protection and Respiration.
- When a placed skull is broken, it drops with its enchantments, durability and infusion.

### Custom tooltips
- Only available when **[Custom Tooltip API](https://modrinth.com/mod/custom-tooltip-api)** 6.0.0 or later is installed.
  - Effect descriptions are dynamically displayed (when the effects are active in the config) inside each armor piece's tooltip.
  - These descriptions are shown as a potion effect (legs, boots) or a line displayed when the player presses the corresponding keybind (`Shift` by default).

---

## Compatibility

* **Eldritch End** (Fabric): Mutant Skeleton Skull compatible with Eldritch End's infusions.

---

## Building from Source

Building needs JDK 25 to run Gradle. S-Lib and Custom Tooltip API come from the Modrinth Maven, so there is nothing to publish first.

```bash
git clone https://github.com/Stalemated/mutant-skeleton-armor-tweaks.git
cd mutant-skeleton-armor-tweaks
# Build the mod
gradlew.bat build # (Windows)
./gradlew build   # (Linux / macOS)
```

Output JARs will be located in `versions/1.20.1-<loader>/build/libs/`.

To build against an S-Lib published to your local Maven repository, add `-PslibLocal`.

---

## Available Platforms

| Platform | Versions |
|----------|----------|
| Fabric   | 1.20.1   |
| Forge    | 1.20.1   |

---

## Dependencies

- [Mutant Monsters](https://www.curseforge.com/minecraft/mc-mods/mutant-monsters)
- [Puzzles Lib](https://www.curseforge.com/minecraft/mc-mods/puzzles-lib)
- [S-Lib](https://www.curseforge.com/minecraft/mc-mods/s-lib) 4.1.0 or later

### Optional
- [Custom Tooltip API](https://www.curseforge.com/minecraft/mc-mods/custom-tooltip-api) 6.0.0 or later
- [YACL](https://www.curseforge.com/minecraft/mc-mods/yacl)

### Fabric Only
- [Fabric API](https://www.curseforge.com/minecraft/mc-mods/fabric-api)
- [ModMenu](https://www.curseforge.com/minecraft/mc-mods/modmenu) (optional)
- [Eldritch End](https://modrinth.com/mod/eldritch-end) (optional)
