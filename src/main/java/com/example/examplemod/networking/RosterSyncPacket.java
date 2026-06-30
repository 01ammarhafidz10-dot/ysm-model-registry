package com.example.examplemod.networking;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.features.colony.CitizenRecord;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.ArrayList;
import java.util.List;

public record RosterSyncPacket(List<CitizenRecord> roster) implements CustomPacketPayload {

    public static final Type<RosterSyncPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "roster_sync"));

    public static final StreamCodec<FriendlyByteBuf, RosterSyncPacket> STREAM_CODEC = StreamCodec.of(
            (buf, packet) -> {
                buf.writeInt(packet.roster().size());
                for (CitizenRecord record : packet.roster()) {
                    CitizenRecord.STREAM_CODEC.encode(buf, record);
                }
            },
            buf -> {
                int size = buf.readInt();
                List<CitizenRecord> roster = new ArrayList<>(size);
                for (int i = 0; i < size; i++) {
                    roster.add(CitizenRecord.STREAM_CODEC.decode(buf));
                }
                return new RosterSyncPacket(roster);
            }
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
