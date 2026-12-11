package com.daldon.stayloyal;

public final class CommandPolicyTest {
    public static void main(String[] args) {
        String[] blocked = {
            "gamemode creative", "/give @s diamond 64", "minecraft:give @s diamond",
            "fill 0 0 0 1 1 1 stone", "setblock 0 0 0 stone", "tp @s 0 0 0",
            "effect give @s speed", "enchant @s sharpness", "xp add @s 10",
            "time set day", "weather clear", "execute as @a run give @s diamond",
            "minecraft:execute run give @s diamond", "function example:cheat",
            "schedule function example:cheat 1t", "op someone", "/worldedit:wand",
            "//set stone", "daldon:weather clear", "other:help", "forge entity",
            "forge tps extra", "stayloyal disable", "", "  ", "minecraft:minecraft:help"
        };
        String[] allowed = {
            "summon pig", "minecraft:summon pig", "stop", "save-all flush", "/minecraft:save-all", "list", "whitelist list",
            "kick someone", "msg player hello", "spark profiler start", "forge tps",
            "minecraft:time query daytime", "  /help", "debug start", "jfr stop"
        };
        for (String command : blocked) {
            if (CommandPolicy.isAllowed(command)) throw new AssertionError("Unexpected allow: " + command);
        }
        for (String command : allowed) {
            if (!CommandPolicy.isAllowed(command)) throw new AssertionError("Unexpected deny: " + command);
        }
        System.out.println("StayLoyal policy checks passed: " + (blocked.length + allowed.length));
    }
}
