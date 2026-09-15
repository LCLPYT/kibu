package work.lclpnet.kibu.hook.mixin.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ConversionTracker;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import work.lclpnet.kibu.hook.entity.EntityConvertCallback;

import java.util.function.Supplier;

@Mixin(ConversionTracker.class)
public class ConversionTrackerMixin {

    @Shadow @Final
    private Mob mob;

    @Shadow @Final
    private Supplier<EntityType<? extends Mob>> convertsTo;

    @Inject(
            method = "doConversion",
            at = @At("HEAD"),
            cancellable = true
    )
    public void kibu$onConversion(ServerLevel serverLevel, CallbackInfo ci) {
        if (EntityConvertCallback.HOOK.invoker().onConvert(mob, convertsTo.get())) {
            ci.cancel();
        }
    }
}
