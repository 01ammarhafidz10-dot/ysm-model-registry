package com.example.examplemod.features.colony;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

import java.util.UUID;

public record CitizenRecord(
        UUID uuid,
        UUID colonyId,
        String name,
        String job,
        BlockPos homePos,
        int strength,
        int intelligence,
        int dexterity,
        String skinType
) {
    public static final Codec<CitizenRecord> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.STRING.xmap(UUID::fromString, UUID::toString).fieldOf("uuid").forGetter(CitizenRecord::uuid),
            Codec.STRING.xmap(UUID::fromString, UUID::toString).fieldOf("colonyId").forGetter(CitizenRecord::colonyId),
            Codec.STRING.fieldOf("name").forGetter(CitizenRecord::name),
            Codec.STRING.fieldOf("job").forGetter(CitizenRecord::job),
            BlockPos.CODEC.fieldOf("homePos").forGetter(CitizenRecord::homePos),
            Codec.INT.fieldOf("strength").forGetter(CitizenRecord::strength),
            Codec.INT.fieldOf("intelligence").forGetter(CitizenRecord::intelligence),
            Codec.INT.fieldOf("dexterity").forGetter(CitizenRecord::dexterity),
            Codec.STRING.fieldOf("skinType").forGetter(CitizenRecord::skinType)
    ).apply(instance, CitizenRecord::new));

    public static final StreamCodec<FriendlyByteBuf, CitizenRecord> STREAM_CODEC = StreamCodec.of(
            (buf, record) -> {
                buf.writeUUID(record.uuid());
                buf.writeUUID(record.colonyId());
                buf.writeUtf(record.name());
                buf.writeUtf(record.job());
                buf.writeBlockPos(record.homePos());
                buf.writeInt(record.strength());
                buf.writeInt(record.intelligence());
                buf.writeInt(record.dexterity());
                buf.writeUtf(record.skinType());
            },
            buf -> new CitizenRecord(
                    buf.readUUID(),
                    buf.readUUID(),
                    buf.readUtf(),
                    buf.readUtf(),
                    buf.readBlockPos(),
                    buf.readInt(),
                    buf.readInt(),
                    buf.readInt(),
                    buf.readUtf()
            )
    );
}

