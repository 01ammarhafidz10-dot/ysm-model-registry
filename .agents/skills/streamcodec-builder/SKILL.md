---
name: streamcodec-builder
description: "Generates Mojang-compliant StreamCodec pipelines and CustomPacketPayload classes for NeoForge 1.21.1 network synchronization."
---

# StreamCodec Builder Skill

This skill provides templates, instructions, and best practices for building network packets in Minecraft NeoForge 1.21.1 using Mojang's `CustomPacketPayload` and `StreamCodec` structures.

## 📋 Protocols & Guidelines

1. **Implement `CustomPacketPayload`**: Every network packet payload class must implement `CustomPacketPayload`.
2. **Define a Type**: Each payload must expose a `Type<PayloadClass>` registered with a unique resource location.
3. **Declare a Static `StreamCodec`**: Each payload must define a `StreamCodec<RegistryFriendlyByteBuf, PayloadClass>` (or `StreamCodec<FriendlyByteBuf, PayloadClass>`) to serialize/deserialize data.
4. **Use Composite Codecs**: For multiple fields, use `StreamCodec.composite(...)` to cleanly assemble the fields without manual buffer writing.

---

## 🛠️ Code Template: Custom Packet Payload

Here is a standard template for a packet payload that synchronizes a colony map state:

```java
package com.example.examplemod.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

import java.util.Map;

public record ColonyStatePayload(Map<String, Integer> housingData, String leaderName) implements CustomPacketPayload {
    
    // 1. Define the unique Packet Type Identifier
    public static final Type<ColonyStatePayload> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath("examplemod", "colony_state"));

    // 2. Define the StreamCodec for serialization
    public static final StreamCodec<RegistryFriendlyByteBuf, ColonyStatePayload> STREAM_CODEC = StreamCodec.composite(
        // Map codec: syncs Map<String, Integer> using UTF-8 Strings and VarInts
        ByteBufCodecs.map(java.util.HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.VARINT),
        ColonyStatePayload::housingData,
        // String codec: leader name
        ByteBufCodecs.STRING_UTF8,
        ColonyStatePayload::leaderName,
        // Constructor mapping
        ColonyStatePayload::new
    );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
```

---

## 🔗 Packet Registration Template

Register custom packet payloads inside a dedicated network initializer class utilizing the `RegisterPayloadHandlersEvent`:

```java
package com.example.examplemod.networking;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = "examplemod", bus = EventBusSubscriber.Bus.MOD)
public class NetworkInit {

    @SubscribeEvent
    public static void registerPackets(final RegisterPayloadHandlersEvent event) {
        // Retrieve the registrar with mod-version boundaries
        final PayloadRegistrar registrar = event.registrar("1");

        // Register the payload with the client-side play handler (or common handler)
        registrar.playToClient(
            ColonyStatePayload.TYPE,
            ColonyStatePayload.STREAM_CODEC,
            (payload, context) -> {
                // Ensure handler logic is safe for client-side thread
                context.enqueueWork(() -> {
                    // Update client UI / caches
                });
            }
        );
    }
}
```
