package work.lclpnet.kibu.cmd.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.ParseBox;
import net.minecraft.commands.SuggestionBox;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import work.lclpnet.kibu.cmd.type.KibuRebuildableCommands;

import java.util.function.Consumer;

@Mixin(Commands.class)
public class CommandsMixin implements KibuRebuildableCommands {

    @Shadow @Final @Mutable private SuggestionBox suggestionBox;
    @Shadow @Final @Mutable private ParseBox parseBox;

    @Unique
    private CommandDispatcher<CommandSourceStack> sourceDispatcher = null;

    @Inject(
            method = "<init>",
            at = @At("TAIL")
    )
    private void kibu$captureDispatcher(Consumer<CommandDispatcher<CommandSourceStack>> commandRegistration, CallbackInfo ci,
                                        @Local CommandDispatcher<CommandSourceStack> dispatcher) {
        this.sourceDispatcher = dispatcher;
    }

    @Override
    public void kibu$rebuild() {
        if (sourceDispatcher == null) return;

        this.suggestionBox = SuggestionBox.fromFullTree(sourceDispatcher);
        this.parseBox = ParseBox.fromFullTree(sourceDispatcher);
    }
}
