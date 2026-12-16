package fuzs.shroomcraft.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.MobBucketItem;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class ModItems {
    public static final FoodProperties SHROOMFIN_FOOD_PROPERTIES = new FoodProperties.Builder().nutrition(2)
            .saturationModifier(0.1F)
            .build();
    public static final FoodProperties COOKED_SHROOMFIN_FOOD_PROPERTIES = new FoodProperties.Builder().nutrition(5)
            .saturationModifier(0.6F)
            .build();

    public static final Holder.Reference<Item> BLUE_MUSHROOM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.BLUE_MUSHROOM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> ORANGE_MUSHROOM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.ORANGE_MUSHROOM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> PURPLE_MUSHROOM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.PURPLE_MUSHROOM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> BLUE_MUSHROOM_BLOCK = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.BLUE_MUSHROOM_BLOCK,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));
    public static final Holder.Reference<Item> ORANGE_MUSHROOM_BLOCK = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.ORANGE_MUSHROOM_BLOCK,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));
    public static final Holder.Reference<Item> PURPLE_MUSHROOM_BLOCK = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.PURPLE_MUSHROOM_BLOCK,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM_HIGH));
    public static final Holder.Reference<Item> BLUE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.BLUE_MUSHROOM_STEM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> ORANGE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.ORANGE_MUSHROOM_STEM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> PURPLE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.PURPLE_MUSHROOM_STEM,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_MEDIUM));
    public static final Holder.Reference<Item> STRIPPED_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_MUSHROOM_STEM);
    public static final Holder.Reference<Item> STRIPPED_BLUE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_BLUE_MUSHROOM_STEM);
    public static final Holder.Reference<Item> STRIPPED_ORANGE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_ORANGE_MUSHROOM_STEM);
    public static final Holder.Reference<Item> STRIPPED_PURPLE_MUSHROOM_STEM = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_PURPLE_MUSHROOM_STEM);
    public static final Holder.Reference<Item> STRIPPED_MUSHROOM_HYPHAE = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_MUSHROOM_HYPHAE);
    public static final Holder.Reference<Item> STRIPPED_BLUE_MUSHROOM_HYPHAE = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_BLUE_MUSHROOM_HYPHAE);
    public static final Holder.Reference<Item> STRIPPED_ORANGE_MUSHROOM_HYPHAE = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_ORANGE_MUSHROOM_HYPHAE);
    public static final Holder.Reference<Item> STRIPPED_PURPLE_MUSHROOM_HYPHAE = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.STRIPPED_PURPLE_MUSHROOM_HYPHAE);
    public static final Holder.Reference<Item> SHROOMWOOD_PLANKS = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.SHROOMWOOD_PLANKS);
    public static final Holder.Reference<Item> BLUE_SHROOMWOOD_PLANKS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.BLUE_SHROOMWOOD_PLANKS);
    public static final Holder.Reference<Item> ORANGE_SHROOMWOOD_PLANKS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.ORANGE_SHROOMWOOD_PLANKS);
    public static final Holder.Reference<Item> PURPLE_SHROOMWOOD_PLANKS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.PURPLE_SHROOMWOOD_PLANKS);
    public static final Holder.Reference<Item> MYCELIAL_GROWTH = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.MYCELIAL_GROWTH,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Holder.Reference<Item> MUSHROOM_SPROUTS = ModRegistry.REGISTRIES.registerBlockItem(ModBlocks.MUSHROOM_SPROUTS,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Holder.Reference<Item> BLUE_MUSHROOM_SPROUTS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.BLUE_MUSHROOM_SPROUTS,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Holder.Reference<Item> ORANGE_MUSHROOM_SPROUTS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.ORANGE_MUSHROOM_SPROUTS,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Holder.Reference<Item> PURPLE_MUSHROOM_SPROUTS = ModRegistry.REGISTRIES.registerBlockItem(
            ModBlocks.PURPLE_MUSHROOM_SPROUTS,
            () -> new Item.Properties().compostable(ContextIntProviders.COMPOSTABLE_LOW_MEDIUM));
    public static final Holder.Reference<Item> BROWN_SHROOMSPORES = ModRegistry.REGISTRIES.registerItem(
            "brown_shroomspores",
            (Item.Properties properties) -> new BlockItem(ModBlocks.TINY_BROWN_MUSHROOM.value(), properties),
            () -> new Item.Properties().useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Holder.Reference<Item> RED_SHROOMSPORES = ModRegistry.REGISTRIES.registerItem("red_shroomspores",
            (Item.Properties properties) -> new BlockItem(ModBlocks.TINY_RED_MUSHROOM.value(), properties),
            () -> new Item.Properties().useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Holder.Reference<Item> BLUE_SHROOMSPORES = ModRegistry.REGISTRIES.registerItem(
            "blue_shroomspores",
            (Item.Properties properties) -> new BlockItem(ModBlocks.TINY_BLUE_MUSHROOM.value(), properties),
            () -> new Item.Properties().useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Holder.Reference<Item> ORANGE_SHROOMSPORES = ModRegistry.REGISTRIES.registerItem(
            "orange_shroomspores",
            (Item.Properties properties) -> new BlockItem(ModBlocks.TINY_ORANGE_MUSHROOM.value(), properties),
            () -> new Item.Properties().useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Holder.Reference<Item> PURPLE_SHROOMSPORES = ModRegistry.REGISTRIES.registerItem(
            "purple_shroomspores",
            (Item.Properties properties) -> new BlockItem(ModBlocks.TINY_PURPLE_MUSHROOM.value(), properties),
            () -> new Item.Properties().useItemDescriptionPrefix().compostable(ContextIntProviders.COMPOSTABLE_LOW));
    public static final Holder.Reference<Item> SHROOMFIN = ModRegistry.REGISTRIES.registerItem("shroomfin",
            () -> new Item.Properties().food(SHROOMFIN_FOOD_PROPERTIES));
    public static final Holder.Reference<Item> COOKED_SHROOMFIN = ModRegistry.REGISTRIES.registerItem("cooked_shroomfin",
            () -> new Item.Properties().food(COOKED_SHROOMFIN_FOOD_PROPERTIES));
    public static final Holder.Reference<Item> SHROOMFIN_BUCKET = ModRegistry.REGISTRIES.registerItem("shroomfin_bucket",
            (Item.Properties properties) -> new MobBucketItem(ModEntityTypes.SHROOMFIN.value(),
                    Fluids.WATER,
                    SoundEvents.BUCKET_EMPTY_FISH,
                    properties),
            () -> new Item.Properties().stacksTo(1).component(DataComponents.BUCKET_ENTITY_DATA, CustomData.EMPTY)
                    .dispensed(DispenseBehaviorIds.FILLED_BUCKET));
    public static final Holder.Reference<Item> SHROOMFIN_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.SHROOMFIN);
    public static final Holder.Reference<Item> CLUCKSHROOM_SPAWN_EGG = ModRegistry.REGISTRIES.registerSpawnEggItem(
            ModEntityTypes.CLUCKSHROOM);
    public static final Holder.Reference<Item> BLUE_SHROOMBOMB = ModRegistry.REGISTRIES.registerItem("blue_shroombomb",
            LingeringPotionItem::new,
            () -> new Item.Properties().stacksTo(16)
                    .useCooldown(0.5F)
                    .component(DataComponents.POTION_CONTENTS,
                            PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(MobEffects.BLINDNESS, 220)))
                    .dispensed(DispenseBehaviorIds.DEFAULT_PROJECTILE));
    public static final Holder.Reference<Item> ORANGE_SHROOMBOMB = ModRegistry.REGISTRIES.registerItem(
            "orange_shroombomb",
            LingeringPotionItem::new,
            () -> new Item.Properties().stacksTo(16)
                    .useCooldown(0.5F)
                    .component(DataComponents.POTION_CONTENTS,
                            PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(MobEffects.POISON, 220)))
                    .dispensed(DispenseBehaviorIds.DEFAULT_PROJECTILE));
    public static final Holder.Reference<Item> PURPLE_SHROOMBOMB = ModRegistry.REGISTRIES.registerItem(
            "purple_shroombomb",
            LingeringPotionItem::new,
            () -> new Item.Properties().stacksTo(16)
                    .useCooldown(0.5F)
                    .component(DataComponents.POTION_CONTENTS,
                            PotionContents.EMPTY.withEffectAdded(new MobEffectInstance(MobEffects.NAUSEA, 140)))
                    .dispensed(DispenseBehaviorIds.DEFAULT_PROJECTILE));

    public static void bootstrap() {
        // NO-OP
    }
}
