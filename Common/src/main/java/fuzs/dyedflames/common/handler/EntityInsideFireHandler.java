package fuzs.dyedflames.common.handler;

import fuzs.dyedflames.common.init.ModRegistry;
import fuzs.dyedflames.common.world.level.block.FireType;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.tags.TagKey;
import net.minecraft.world.damagesource.CombatEntry;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluid;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class EntityInsideFireHandler {

    public static void onEndEntityTick(Entity entity) {
        emitFlameParticles(entity);
        if (entity.isOnFire() != ModRegistry.WAS_ON_FIRE_ATTACHMENT_TYPE.getOrDefault(entity, false)) {
            ModRegistry.WAS_ON_FIRE_ATTACHMENT_TYPE.set(entity, entity.isOnFire());
            if (entity.isOnFire()) {
                copyLastFireSource(entity);
            } else {
                ModRegistry.FIRE_ATTACHMENT_TYPE.set(entity, null);
            }
        }
    }

    private static void emitFlameParticles(Entity entity) {
        // this is client-side
        if (entity.displayFireAnimation() && entity.getRandom().nextInt(5) == 0) {
            Block block = ModRegistry.FIRE_ATTACHMENT_TYPE.getOrDefault(entity, Blocks.FIRE);
            FireType.getFireType(block)
                    .flatMap(FireType::createParticleOptions)
                    .ifPresent((ParticleOptions particleOptions) -> {
                        entity.level()
                                .addParticle(particleOptions,
                                        entity.getRandomX(0.5),
                                        entity.getRandomY(),
                                        entity.getRandomZ(0.5),
                                        0.0,
                                        0.0,
                                        0.0);
                    });
        }
    }

    private static void copyLastFireSource(Entity entity) {
        if (entity instanceof LivingEntity livingEntity) {
            Entity lastAttacker = getLastAttacker(livingEntity);
            if (lastAttacker != null && lastAttacker.isOnFire()) {
                Block block = ModRegistry.FIRE_ATTACHMENT_TYPE.get(lastAttacker);
                if (block != null) {
                    ModRegistry.FIRE_ATTACHMENT_TYPE.set(entity, block);
                }
            }
        }
    }

    @Nullable
    private static Entity getLastAttacker(LivingEntity livingEntity) {
        // If this ever is not a good idea anymore, switch to capturing the last attacker manually.
        List<CombatEntry> combatEntries = livingEntity.getCombatTracker().entries;
        if (!combatEntries.isEmpty()) {
            CombatEntry combatEntry = combatEntries.getLast();
            return combatEntry.source().getDirectEntity();
        } else {
            // the combat tracker does not record a mob if it did not cause any damage, but those attacks can still set the target on fire,
            // so use this as a fallback
            return livingEntity.getLastHurtByMob();
        }
    }

    public static void storeLastFireSource(Entity entity, Block block) {
        Optional<FireType> fireType = FireType.getFireType(block);
        if (fireType.isEmpty()) {
            return;
        }

        Optional<TagKey<Fluid>> fluids = fireType.get().fluid();
        if (fluids.isEmpty() || entity.getFluidHeight(fluids.get()) > 0.0) {
            if (ModRegistry.FIRE_ATTACHMENT_TYPE.get(entity) != block) {
                ModRegistry.FIRE_ATTACHMENT_TYPE.set(entity, block);
            }
        }
    }
}
