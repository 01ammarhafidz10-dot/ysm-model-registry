package com.example.examplemod.networking;

import com.example.examplemod.ExampleMod;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.UUID;

public record ChangeCitizenSkinPacket(UUID citizenUuid, String selectedSkin) implements CustomPacketPayload {
    public static final Type<ChangeCitizenSkinPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "change_citizen_skin")
    );

    public static final StreamCodec<FriendlyByteBuf, ChangeCitizenSkinPacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> {
                buf.writeUUID(packet.citizenUuid());
                buf.writeUtf(packet.selectedSkin());
            },
            buf -> new ChangeCitizenSkinPacket(
                    buf.readUUID(),
                    buf.readUtf()
            )
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
