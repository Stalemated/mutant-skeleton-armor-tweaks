# Changelog

## 4.0.0

**MSAT now needs S-Lib 4.1.0 or later.**

### Changes
- Custom Tooltip API is still optional, but needs version 6.0.0 or later when installed
- The chestplate's crossbow tweak also covers the `#forge:tools/bows` and `#forge:tools/crossbows` tags, along with `#c:ranged_weapons`

### Fixes
- The config file comments for the leggings and the boots had their effects swapped
- Eldritch End infusions on the skull no longer duplicate its attribute modifiers, and changing an infusion replaces the old one instead of keeping its values
- Fixed a possible crash when another mod checked enchantments before Mutant Monsters registered its items

## 3.1.0+1.20.1

### General Changes
- Updated the mod to work with S-Lib 3.0.1

## 3.0.1+1.20.1

### Fix
- Fixed Mutant Skeleton Skull crashing the game when broken

## 3.0.0+1.20.1

### Features
- Added YACL dependency
  - This implementation allows players to change the config from the game, in the Mods menu
  - The config can successfully be changed freely in:
    - Singleplayer 
    - Servers, only if the player is OP
- Added S-Lib dependency (2.1.0)
- Changed tooltip lines to be registered with Custom Tooltip API, adding it as a soft dependency

### Fixes
- Fixed config not syncing with the server's, allowing players to set a different config than the server's and using that to exploit disabled effects by enabling them client side
- Restored the Eldritch End compat from 2.1.0, due to a newer version of that mod not releasing

### Technical Changes
- Cleaned up the config and the mod now uses S-Lib as a manager for synced configs across servers
- Refactored the entire project to work as an Architectury project, allowing for multi loader releases (Fabric & Forge 1.20.1)
- Refactored the project structure, allowing for better readability of the code. It now aligns with SOLID principles as well as clean code guidelines.