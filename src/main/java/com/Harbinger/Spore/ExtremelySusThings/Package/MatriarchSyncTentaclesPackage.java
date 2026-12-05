
package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
import com.Harbinger.Spore.Sentities.Matriarch.TentacleVectorHelper;
import com.Harbinger.Spore.Spore;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.network.handling.IPayloadContext;


import java.util.ArrayList;
import java.util.List;

public record MatriarchSyncTentaclesPackage(int id, int slot, List<TentacleVectorHelper> vec3List) implements CustomPacketPayload {
    public static final Type<MatriarchSyncTentaclesPackage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Spore.MODID, "sync_tentacle"));
    public static final StreamCodec<FriendlyByteBuf, MatriarchSyncTentaclesPackage> STREAM_CODEC = StreamCodec.of(
            MatriarchSyncTentaclesPackage::encode,
            MatriarchSyncTentaclesPackage::new
    );
    public MatriarchSyncTentaclesPackage {
        vec3List = new ArrayList<>(vec3List);
    }

    public MatriarchSyncTentaclesPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                buffer.readInt(),
                readHelpers(buffer)
        );
    }

    public static void encode(FriendlyByteBuf buffer, MatriarchSyncTentaclesPackage packet) {
        buffer.writeInt(packet.id());
        buffer.writeInt(packet.slot());

        buffer.writeVarInt(packet.vec3List().size());

        for (TentacleVectorHelper helper : packet.vec3List()) {
            Vec3 vec = helper.vec3();
            buffer.writeDouble(vec.x);
            buffer.writeDouble(vec.y);
            buffer.writeDouble(vec.z);
            buffer.writeInt(helper.id());
        }
    }

    private static List<TentacleVectorHelper> readHelpers(FriendlyByteBuf buffer) {
        int size = buffer.readVarInt();

        if (size < 0 || size > 4096) {
            throw new IllegalArgumentException(
                    "Invalid tentacle vector count: " + size
            );
        }

        List<TentacleVectorHelper> list = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            double x = buffer.readDouble();
            double y = buffer.readDouble();
            double z = buffer.readDouble();
            int effectId = buffer.readInt();

            list.add(new TentacleVectorHelper(new Vec3(x, y, z), effectId));
        }

        return list;
    }

    public static void handle(
            MatriarchSyncTentaclesPackage message
            ,IPayloadContext context
    ) {

        context.enqueueWork(() -> {
            Player sender = context.player();
            Level level = sender.level();
            if (!level.isClientSide){
                return;
            }
            Minecraft minecraft = Minecraft.getInstance();

            if (minecraft.level == null) return;

            Entity entity = minecraft.level.getEntity(message.id());

            if (!(entity instanceof Matriarch matriarch)) return;

            matriarch.setClientTentacleVectors(
                    message.slot(),
                    message.vec3List()
            );
        });
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}
