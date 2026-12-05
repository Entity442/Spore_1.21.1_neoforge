package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Sentities.Matriarch.Matriarch;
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

public record MatriarchElectricityPackage(int id, Vec3 start,Vec3 end)  implements CustomPacketPayload {
    public static final Type<MatriarchElectricityPackage> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Spore.MODID, "sync_arc"));
    public static final StreamCodec<FriendlyByteBuf, MatriarchElectricityPackage> STREAM_CODEC = StreamCodec.of(
            MatriarchElectricityPackage::encode,
            MatriarchElectricityPackage::new
    );
    public MatriarchElectricityPackage(FriendlyByteBuf buffer) {
        this(
                buffer.readInt(),
                new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble()),
                new Vec3(buffer.readDouble(), buffer.readDouble(), buffer.readDouble())
        );
    }

    public static void encode(FriendlyByteBuf buffer, MatriarchElectricityPackage packet) {
        buffer.writeInt(packet.id());
        buffer.writeDouble(packet.start.x);
        buffer.writeDouble(packet.start.y);
        buffer.writeDouble(packet.start.z);
        buffer.writeDouble(packet.end.x);
        buffer.writeDouble(packet.end.y);
        buffer.writeDouble(packet.end.z);    }



    public static void handle(
            MatriarchElectricityPackage message, IPayloadContext context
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

            matriarch.addSpark(message.start,message.end);
        });


    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}