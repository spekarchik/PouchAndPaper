package com.pekar.pouchandpaper.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

import java.util.Optional;
import java.util.function.Function;

public class Sound
{
    public void playSoundByBlock(net.minecraft.world.entity.player.Player player, BlockPos pos, SoundEvent soundEvent, float volume, float pitch)
    {
        playSound(player, pos, soundEvent, SoundSource.BLOCKS, volume, pitch);
    }

    public void playSoundByBlock(net.minecraft.world.entity.player.Player player, BlockPos pos, SoundEvent soundEvent)
    {
        playSoundByBlock(player, pos, soundEvent, 1F, 1F);
    }

    public void playSoundByBlock(net.minecraft.world.entity.player.Player player, BlockPos pos, ResourceKey<BlockSoundSet> soundSet,
                                 Function<BlockSoundSet, Optional<Holder<SoundEvent>>> selectSound)
    {
        var sounds = player.level().registryAccess().getOrThrow(soundSet).value();
        selectSound.apply(sounds).ifPresent(sound -> playSoundByBlock(player, pos, sound.value()));
    }

    public void playSound(net.minecraft.world.entity.player.Player player, BlockPos pos, SoundEvent soundEvent, SoundSource soundSource, float volume, float pitch)
    {
        var level = player.level();
        if (level.isClientSide())
            level.playLocalSound(pos, soundEvent, soundSource, volume, pitch, true);
        else
            level.playSound(player, pos, soundEvent, soundSource, volume, pitch);
    }
}
