package tronka.justsync.mixin;


import com.mojang.brigadier.ParseResults;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
//? if >= 26.4
/*import net.minecraft.commands.ParseBox.Result;*/
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import tronka.justsync.events.CoreEvents;
import tronka.justsync.events.payload.CommandPayload;

@Mixin(Commands.class)
public class CommandManagerMixin {

    @Inject(method = "performCommand", at = @At("HEAD"))
    //? if >= 26.4 {
    /*private static void onExecuteCommand(
        CommandSourceStack source, Result command, String commandString, CallbackInfo ci) {
        CoreEvents.COMMAND_EXECUTED.invoke(new CommandPayload(source, commandString));
    }
    *///?} else {
    private void onExecuteCommand(
            ParseResults<CommandSourceStack> parseResults, String command, CallbackInfo ci) {
        CoreEvents.COMMAND_EXECUTED.invoke(
                new CommandPayload(parseResults.getContext().getSource(), command));
    }
    //?}
}
