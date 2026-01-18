package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;

public class HologramCreateCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramCreateCommand(HologramManager hologramManager) {
        super("holo", "Create a hologram at your location. Usage: /holo <text>");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        String playerName = ctx.getSender().getName();
        String rawInput = ctx.getRawInput();

        String[] parts = rawInput.split("\\s+", 2);
        if (parts.length < 2 || parts[1].trim().isEmpty()) {
            ctx.sendMessage(Message.raw("§cUsage: /holo <text>"));
            ctx.sendMessage(Message.raw("§7Use & for color codes (e.g., &agreen)"));
            ctx.sendMessage(Message.raw("§7Use \\n or | for multiple lines"));
            ctx.sendMessage(Message.raw("§7Example: /holo &aHello &bWorld!"));
            return;
        }

        String text = parts[1];

        String world = "overworld";
        double x = 0;
        double y = 100;
        double z = 0;

        try {
            var location = ctx.getSender().getLocation();
            if (location != null) {
                x = location.getX();
                y = location.getY();
                z = location.getZ();
                if (location.getWorld() != null) {
                    world = location.getWorld().getName();
                }
            }
        } catch (Exception e) {
        }

        Hologram hologram = hologramManager.createHologram(world, x, y, z, text, playerName);

        ctx.sendMessage(Message.raw("§aHologram created successfully!"));
        ctx.sendMessage(Message.raw("§7ID: §f" + hologram.getId()));
        ctx.sendMessage(Message.raw("§7Location: §f" + String.format("%.1f, %.1f, %.1f", x, y, z)));

        ctx.sendMessage(Message.raw("§7Preview:"));
        String[] lines = hologram.getLines();
        for (String line : lines) {
            String parsed = ColorCodeParser.parseColorCodes(line);
            ctx.sendMessage(Message.raw("  " + parsed));
        }
    }
}
