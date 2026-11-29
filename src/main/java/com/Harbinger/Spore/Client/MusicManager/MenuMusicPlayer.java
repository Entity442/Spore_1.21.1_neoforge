package com.Harbinger.Spore.Client.MusicManager;

import com.Harbinger.Spore.core.Ssounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.util.RandomSource;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

@OnlyIn(Dist.CLIENT)
public class MenuMusicPlayer {

    private static SoundInstance currentMusic;


    private static final RandomSource random = RandomSource.create();

    public static void tick() {
        Minecraft mc = Minecraft.getInstance();
        if (currentMusic != null && mc.getSoundManager().isActive(currentMusic)) return;
        SoundEvent track = Ssounds.ONCE_HERE.value();

        currentMusic = SimpleSoundInstance.forMusic(track);
        mc.getSoundManager().play(currentMusic);
    }
}