package com.daldon.stayloyal;

import java.util.Set;

final class CommandPolicy {
    private static final Set<String> VANILLA_ALLOWED = Set.of(
            "help", "list", "stop", "save-all", "save-on", "save-off",
            "whitelist", "ban", "ban-ip", "banlist", "pardon", "pardon-ip",
            "kick", "say", "msg", "tell", "w", "me", "teammsg", "tm",
            "debug", "perf", "jfr", "summon"
    );

    private CommandPolicy() {}

    static boolean isAllowed(String input) {
        if (input == null) return false;
        String command = input.stripLeading();
        if (command.startsWith("/")) command = command.substring(1).stripLeading();
        if (command.isEmpty()) return false;
        String[] parts = command.split("\\s+", 3);
        String root = parts[0];
        String vanilla = root.startsWith("minecraft:") ? root.substring(10) : root;

        if (VANILLA_ALLOWED.contains(vanilla)) return true;
        if (vanilla.equals("time")) return parts.length >= 2 && parts[1].equals("query");
        if (root.equals("spark") || root.equals("spark:spark")) return true;
        if (root.equals("forge") || root.equals("forge:forge")) {
            return parts.length == 2 && parts[1].equals("tps");
        }
        return false;
    }
}
