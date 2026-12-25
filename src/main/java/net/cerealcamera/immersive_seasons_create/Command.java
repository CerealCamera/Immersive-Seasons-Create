package net.cerealcamera.immersive_seasons_create;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;

public class Command {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = LiteralArgumentBuilder.literal("isc");

        // Reload
        LiteralArgumentBuilder<CommandSourceStack> reload = LiteralArgumentBuilder.literal("reload");
        reload.executes(Command::reload);
        command.then(reload);

        dispatcher.register(command);
    }

    private static int reload(CommandContext<CommandSourceStack> context) {
        Configuration.load();
        context.getSource().sendSystemMessage(Component.literal("Config reloaded"));
        return 1;
    }
}
