package work.lclpnet.kibu.hook.mixin.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.monster.Enderman;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import work.lclpnet.kibu.hook.entity.EntityTeleportCallback;

@Mixin(Enderman.class)
public class EndermanMixin {

    @Inject(
            method = "teleport(DDD)Z",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/monster/Enderman;randomTeleport(DDDZLnet/minecraft/tags/TagKey;)Z"
            ),
            cancellable = true
    )
    public void kibu$onTeleport(double x, double y, double z, CallbackInfoReturnable<Boolean> cir, @Local(name = "oldPos") Vec3 oldPos) {
        Enderman self = (Enderman) (Object) this;

        double fx = oldPos.x, fy = oldPos.y, fz = oldPos.z;

        if (EntityTeleportCallback.HOOK.invoker().onTeleport(self, fx, fy, fz)) {
            cir.setReturnValue(false);
        }
    }
}
