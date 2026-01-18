package com.example.exampleplugin;

import com.hypixel.hytale.protocol.GameMode;
import com.hypixel.hytale.server.core.Message;
import com.hypixel.hytale.server.core.command.system.CommandContext;
import com.hypixel.hytale.server.core.command.system.basecommands.CommandBase;

import javax.annotation.Nonnull;
import java.util.UUID;

public class HologramRemoveCommand extends CommandBase {
    private final HologramManager hologramManager;

    public HologramRemoveCommand(HologramManager hologramManager) {
        super("holorem", "Remove a hologram by ID. Usage: /holorem <id>");
        this.setPermissionGroup(GameMode.Adventure);
        this.hologramManager = hologramManager;
    }

    @Override
    protected void executeSync(@Nonnull CommandContext ctx) {
        String rawInput = ctx.getRawInput();

        String[] parts = rawInput.split("\\s+", 2);
        if (parts.length < 2 || parts[1].trim().isEmpty()) {
            ctx.sendMessage(Message.raw("§cUsage: /holorem <id>"));
            ctx.sendMessage(Message.raw("§7Use /hololist to see all hologram IDs"));
            return;
        }

        String idString = parts[1].trim();

        UUID id;
        try {
            id = UUID.fromString(idString);
        } catch (IllegalArgumentException e) {
            ctx.sendMessage(Message.raw("§cInvalid UUID format: " + idString));
            ctx.sendMessage(Message.raw("§7Use /hololist to see valid hologram IDs"));
            return;
        }

        boolean success = hologramManager.removeHologram(id);
        if (success) {
            ctx.sendMessage(Message.raw("§aHologram removed successfully!"));
        } else {
            ctx.sendMessage(Message.raw("§cHologram not found with ID: " + id));
            ctx.sendMessage(Message.raw("§7Use /hololist to see available holograms"));
        }
    }
}
