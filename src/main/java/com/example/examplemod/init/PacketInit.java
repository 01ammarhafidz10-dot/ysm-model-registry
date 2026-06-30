package com.example.examplemod.init;

import com.example.examplemod.ExampleMod;
import com.example.examplemod.features.colony.client.ClientPacketHandler;
import net.minecraft.network.FriendlyByteBuf;

import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

import java.util.UUID;

@EventBusSubscriber(modid = ExampleMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class PacketInit {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar(ExampleMod.MODID).versioned("1.0.0");
        
        // Register packet from server to client
        registrar.playToClient(
                ColonySyncPacket.TYPE,
                ColonySyncPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    ClientPacketHandler.handle(packet);
                })
        );

        registrar.playToClient(
                com.example.examplemod.networking.RosterSyncPacket.TYPE,
                com.example.examplemod.networking.RosterSyncPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    ClientPacketHandler.handleRoster(packet);
                })
        );

        registrar.playToServer(
                com.example.examplemod.networking.StartColonyPacket.TYPE,
                com.example.examplemod.networking.StartColonyPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    com.example.examplemod.networking.ServerPacketHandler.handleStartColony(packet, (net.minecraft.server.level.ServerPlayer) context.player());
                })
        );

        registrar.playToServer(
                com.example.examplemod.networking.RemoveColonyPacket.TYPE,
                com.example.examplemod.networking.RemoveColonyPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    com.example.examplemod.networking.ServerPacketHandler.handleRemoveColony(packet, (net.minecraft.server.level.ServerPlayer) context.player());
                })
        );

        registrar.playToServer(
                com.example.examplemod.networking.ChangeCitizenSkinPacket.TYPE,
                com.example.examplemod.networking.ChangeCitizenSkinPacket.STREAM_CODEC,
                (packet, context) -> context.enqueueWork(() -> {
                    com.example.examplemod.networking.ServerPacketHandler.handleChangeSkin(packet, (net.minecraft.server.level.ServerPlayer) context.player());
                })
        );
    }



    public record ColonySyncPacket(UUID colonyId, String colonyName, UUID ownerId, int tier) implements CustomPacketPayload {
        
        public static final Type<ColonySyncPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(ExampleMod.MODID, "colony_sync"));
        
        public static final StreamCodec<FriendlyByteBuf, ColonySyncPacket> STREAM_CODEC = StreamCodec.of(
                (buf, packet) -> {
                    buf.writeUUID(packet.colonyId());
                    buf.writeUtf(packet.colonyName());
                    buf.writeUUID(packet.ownerId());
                    buf.writeInt(packet.tier());
                },
                buf -> new ColonySyncPacket(
                        buf.readUUID(),
                        buf.readUtf(),
                        buf.readUUID(),
                        buf.readInt()
                )
        );

        @Override
        public Type<? extends CustomPacketPayload> type() {
            return TYPE;
        }
    }
}
