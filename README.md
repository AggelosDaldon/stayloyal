# StayLoyal

By AggelosDaldon. Dedicated server only, Minecraft 1.20.1 / Forge 47.4.28 / Java 17.

Install the built JAR in the server's mods folder and restart. Clients do not need it. Always on: no config, permissions exemption, toggle, or unlock command.

The Forge CommandEvent handler denies every command unless explicitly allowed, regardless of sender (player, console, RCON or command block when routed through the event). Administrative commands such as stop, save-all, list, whitelist, ban, pardon, kick, and diagnostic commands spark, debug, perf, jfr, forge tps remain usable. Ordinary chat commands, summon and time query are also allowed. Other mod commands are blocked by default. Namespaced vanilla aliases are checked as well. execute, function, schedule, give, gamemode, fill, setblock, tp, weather and WorldEdit commands are denied.

This is a voluntary command restriction, not a security sandbox: mods or vanilla mechanisms that bypass Forge's command event, direct world edits, existing creative mode, previously scheduled datapack functions and server file access are outside its scope. It does not change player game modes or world settings. Custom datapacks/mods that dispatch commands through the event may be affected. Remove the JAR while the server is stopped if emergency maintenance requires it. Back up your world before installing.

Build with Java 17 and Gradle 8.8: `gradle --no-daemon check build`. GitHub Actions also builds and uploads the JAR as an artifact.
