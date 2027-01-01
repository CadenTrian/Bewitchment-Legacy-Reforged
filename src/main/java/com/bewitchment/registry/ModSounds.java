package com.bewitchment.registry;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.*;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS=DeferredRegister.create(ForgeRegistries.SOUND_EVENTS,"bewitchment");
    public static final RegistryObject<SoundEvent> BROOM_SWEEP=SOUNDS.register("broom_sweep",()->SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("bewitchment","broom_sweep")));
    public static final RegistryObject<SoundEvent> CHALK_SCRIBBLE=SOUNDS.register("chalk_scribble",()->SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("bewitchment","chalk_scribble")));
    public static final RegistryObject<SoundEvent> WEREWOLF_HOWL=SOUNDS.register("werewolf_howl",()->SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("bewitchment","werewolf_howl")));
    public static final RegistryObject<SoundEvent> CLEAVER_LIVING=SOUNDS.register("cleaver_living",()->SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("bewitchment","cleaver_living")));
    public static final RegistryObject<SoundEvent> BAFOMETYR_LIVING=SOUNDS.register("bafometyr_living",()->SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("bewitchment","bafometyr_living")));
    private ModSounds() {}
}


