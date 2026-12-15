package fuzs.dyedflames.common.init;

import fuzs.dyedflames.common.DyedFlames;
import fuzs.dyedflames.common.core.particles.FireParticleOption;
import fuzs.dyedflames.common.world.level.block.FireType;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapRegistrar;
import fuzs.multiloaderdataextensions.common.api.v2.DataMapToken;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.puzzleslib.common.api.network.v4.PlayerSet;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.Block;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(DyedFlames.MOD_ID);
    public static final Holder.Reference<SimpleParticleType> SOUL_LAVA_PARTICLE_TYPE = REGISTRIES.registerParticleType(
            "soul_lava");
    public static final Holder.Reference<ParticleType<FireParticleOption>> FIRE_PARTICLE_TYPE = REGISTRIES.registerParticleType(
            "fire",
            false,
            FireParticleOption::codec,
            FireParticleOption::streamCodec);

    public static final DataMapToken<Block, FireType> FIRE_TYPES_DATA_MAP_TYPE = DataMapRegistrar.register(DyedFlames.id(
            "fire_types"), Registries.BLOCK, FireType.CODEC, FireType.CODEC, true);

    public static final DataAttachmentType<Entity, Block> FIRE_ATTACHMENT_TYPE = DataAttachmentRegistry.<Block>entityBuilder()
            .persistent(BuiltInRegistries.BLOCK.byNameCodec())
            .networkSynchronized(ByteBufCodecs.registry(Registries.BLOCK), PlayerSet::nearEntity)
            .build(DyedFlames.id("fire_type"));
    public static final DataAttachmentType<Entity, Boolean> WAS_ON_FIRE_ATTACHMENT_TYPE = DataAttachmentRegistry.<Boolean>entityBuilder()
            .build(DyedFlames.id("was_on_fire"));

    public static void bootstrap() {
        // NO-OP
    }
}
