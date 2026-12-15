package fuzs.dyedflames.common.mixin;

import fuzs.dyedflames.common.handler.EntityInsideFireHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.StateHolder;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(FluidState.class)
abstract class FluidStateMixin extends StateHolder<Fluid, FluidState> {

    protected FluidStateMixin(Fluid owner, Property<?>[] propertyKeys, Comparable<?>[] propertyValues) {
        super(owner, propertyKeys, propertyValues);
    }

    @Inject(method = "entityInside", at = @At("HEAD"))
    private void entityInside(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, CallbackInfo callbackInfo) {
        EntityInsideFireHandler.storeLastFireSource(entity, level.getBlockState(pos).getBlock());
    }
}
