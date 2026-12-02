package com.docrider.powerrangerscraft.effect;

import com.docrider.powerrangerscraft.PowerRangersCraftCore;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForgeMod;
import net.neoforged.neoforge.registries.DeferredRegister;

public class EffectCore {

    public static final DeferredRegister<MobEffect> EFFECT = DeferredRegister.create(BuiltInRegistries.MOB_EFFECT, PowerRangersCraftCore.MODID);


    public static final Holder<MobEffect> BOOST = EFFECT.register("boost",
            () -> new 	BoostEffect(MobEffectCategory.BENEFICIAL, 0xff0015));

    public static final Holder<MobEffect> ANTIPOISON = EFFECT.register("anti_poison",
            () -> new 	AntiPoisonEffect(MobEffectCategory.BENEFICIAL, 0x8532a8));

    public static final Holder<MobEffect> SLASH= EFFECT.register("slash",
            () -> new 	SlashEffect(MobEffectCategory.BENEFICIAL, 0x21daff));

    public static final Holder<MobEffect> SHOTBOOST= EFFECT.register("shot_boost",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x21daff));

    public static final Holder<MobEffect> PUNCH= EFFECT.register("punch",
            () -> new 	PunchEffect(MobEffectCategory.BENEFICIAL, 0x1d8519));

    public static final Holder<MobEffect> FIREPUNCH= EFFECT.register("fire_punch",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

    public static final Holder<MobEffect> FLYING= EFFECT.register("flying",
            () -> new 	BasicEffect(MobEffectCategory.BENEFICIAL, 0xffffff)
                    .addAttributeModifier(NeoForgeMod.CREATIVE_FLIGHT, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.flying"), 1, AttributeModifier.Operation.ADD_VALUE) );

    public static final Holder<MobEffect> LONG_ARM= EFFECT.register("long_arm",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xe60052)
                    .addAttributeModifier(Attributes.BLOCK_INTERACTION_RANGE, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.long_arm"), 1F, AttributeModifier.Operation.ADD_VALUE));

    public static final Holder<MobEffect> STEP= EFFECT.register("step",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0x9d3443)
                    .addAttributeModifier(Attributes.STEP_HEIGHT, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.step"), 1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect>GLIDE = EFFECT.register("glide",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xd368fa));

    public static final Holder<MobEffect> HADOKEN = EFFECT.register("hadoken",
            () -> new HadokenEffect(MobEffectCategory.NEUTRAL, 0x1d8519));

    public static final Holder<MobEffect> FIRESLASH= EFFECT.register("fire_slash",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

    public static final Holder<MobEffect> SMALL= EFFECT.register("small",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
                    .addAttributeModifier(Attributes.SCALE, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.small"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> BIG= EFFECT.register("big",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
                    .addAttributeModifier(Attributes.SCALE, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.big"), 1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> SMOKE= EFFECT.register("smoke",
            () -> new 	SmokeEffect(MobEffectCategory.BENEFICIAL, 0xf7fada));

    public static final Holder<MobEffect> FROSTWALKER= EFFECT.register("frost_walker",
            () -> new 	FrostWalkerEffect(MobEffectCategory.BENEFICIAL, 0xf7fada));

    public static final Holder<MobEffect>  EXPLOSIONPUNCH= EFFECT.register("explosion_punch",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

    public static final Holder<MobEffect> ELECTRIC_SHOCK = EFFECT.register("electric_shock",
            () -> new ElectricShockEffect(MobEffectCategory.HARMFUL, 0x76ecff));

    public static final Holder<MobEffect>  REFLECT= EFFECT.register("reflect",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xd1d1d1));

    public static final Holder<MobEffect>  EXPLOSIONSHOT= EFFECT.register("explosion_shot",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0xf7c208));

    public static final Holder<MobEffect>  THUNDERSHOT= EFFECT.register("thunder_shot",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x76ecff));

    public static final Holder<MobEffect>  THUNDERPUNCH= EFFECT.register("thunder_punch",
            () -> new BasicEffect(MobEffectCategory.BENEFICIAL, 0x76ecff));

    public static final Holder<MobEffect> FLAT= EFFECT.register("flat",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect>  STRETCH= EFFECT.register("stretch",
            () -> new BasicEffect(MobEffectCategory.NEUTRAL, 0xf78d95));

    public static final Holder<MobEffect>  WIDE= EFFECT.register("wide",
            () -> new 	BasicEffect(MobEffectCategory.NEUTRAL, 0x87ce87));

    public static final Holder<MobEffect>  CHRISTMAS= EFFECT.register("christmas",
            () -> new ChristmasEffect(MobEffectCategory.BENEFICIAL, 0x4eff00));

    public static final Holder<MobEffect> LOW_GRAVITY= EFFECT.register("low_gravity",
            () -> new LowGravityEffect(MobEffectCategory.NEUTRAL, 0x1d8519)
                    .addAttributeModifier(Attributes.GRAVITY, ResourceLocation.fromNamespaceAndPath(PowerRangersCraftCore.MODID, "effect.low_gravity"), -0.1F, AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL));

    public static final Holder<MobEffect> BEAST_MORPHERS_RED_WEAKNESS = EFFECT.register("beast_morphers_red_weakness",
            () -> new BeastMorphersRedWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> BEAST_MORPHERS_RED = EFFECT.register("beast_morphers_red",
            () -> new BeastMorphersRedEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> MORPHIN_PARTICLE_EFFECT= EFFECT.register("morphin_particle",
            () -> new MorphinParticleEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> BEAST_MORPHERS_BLUE_WEAKNESS = EFFECT.register("beast_morphers_blue_weakness",
            () -> new BeastMorphersBlueWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> BEAST_MORPHERS_YELLOW_WEAKNESS= EFFECT.register("beast_morphers_yellow_weakness",
            () -> new BeastMorphersYellowWeaknessEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> BEAST_MORPHERS_YELLOW_BEAST_X= EFFECT.register("beast_morphers_yellow_beast_x",
            () -> new BeastMorphersYellowBeastXEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> NINJA_SMOKE= EFFECT.register("ninja_smoke",
            () -> new NinjaSmokeEffect(MobEffectCategory.NEUTRAL, 0xf7fada));

    public static final Holder<MobEffect> FORM_TIMEOUT = EFFECT.register("form_timeout",
            () -> new UncurableEffect(MobEffectCategory.HARMFUL, 0xffffff));

    public static final Holder<MobEffect> FORM_LOCK = EFFECT.register("form_lock",
            () -> new UncurableEffect(MobEffectCategory.HARMFUL, 0xffffff));

    public static final Holder<MobEffect> RADAR = EFFECT.register("radar",
            () -> new RadarEffect(MobEffectCategory.BENEFICIAL, 0x1d8519));

    public static final Holder<MobEffect> STEALTH = EFFECT.register("stealth",
            () -> new StealthEffect(MobEffectCategory.BENEFICIAL, 0x8f62e8));

    public static void register(IEventBus eventBus) {
        EFFECT.register(eventBus);
    }

}