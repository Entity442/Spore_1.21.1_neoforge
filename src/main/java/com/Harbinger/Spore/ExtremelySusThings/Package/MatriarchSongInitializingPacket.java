package com.Harbinger.Spore.ExtremelySusThings.Package;

import com.Harbinger.Spore.Client.MusicManager.MatriarchMusicHandler;
import com.Harbinger.Spore.Client.MusicManager.SporeMusicPlayer;
import com.Harbinger.Spore.Spore;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record MatriarchSongInitializingPacket(boolean val,boolean far, double health,int ticks) implements CustomPacketPayload {
    public static final Type<MatriarchSongInitializingPacket> TYPE = new Type<>(ResourceLocation.fromNamespaceAndPath(Spore.MODID, "matriarch_song"));
    public static final StreamCodec<FriendlyByteBuf, MatriarchSongInitializingPacket> STREAM_CODEC = StreamCodec.of(
            MatriarchSongInitializingPacket::encode,
            MatriarchSongInitializingPacket::new
    );
    public MatriarchSongInitializingPacket(FriendlyByteBuf buffer) {
        this(buffer.readBoolean(),buffer.readBoolean(),buffer.readDouble(),buffer.readInt());
    }
    public static void encode(FriendlyByteBuf buffer, MatriarchSongInitializingPacket packet) {
        buffer.writeBoolean(packet.val());
        buffer.writeBoolean(packet.far());
        buffer.writeDouble(packet.health());
        buffer.writeInt(packet.ticks());
    }
    public static void handle(MatriarchSongInitializingPacket message, IPayloadContext context) {
        context.enqueueWork(() -> {
            MatriarchMusicHandler.handler(message.health(), message.far, message.val,message.ticks);
        }).exceptionally(e -> {
            e.printStackTrace();
            return null;
        });
    }
    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}