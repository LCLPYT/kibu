package work.lclpnet.kibu.cmd.util;

import net.minecraft.commands.CommandBuildContext;
import net.minecraft.world.flag.FeatureFlagSet;
import org.jetbrains.annotations.NotNull;

public class CommandRegistryAccessMock implements CommandBuildContext {

    @Override
    public @NotNull FeatureFlagSet enabledFeatures() {
        return FeatureFlagSet.of();
    }
}
