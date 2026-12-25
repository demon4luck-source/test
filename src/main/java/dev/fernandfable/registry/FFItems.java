package dev.fernandfable.registry;

import dev.fernandfable.FernAndFable;
import dev.fernandfable.block.FFSeedItem;
import dev.fernandfable.block.SeasonCalendarItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class FFItems {
    private FFItems() {}
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FernAndFable.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FernAndFable.MOD_ID);
    public static final Map<String, DeferredHolder<Item, Item>> SEEDS = new LinkedHashMap<>();
    public static final Map<String, DeferredHolder<Item, Item>> HARVESTS = new LinkedHashMap<>();
    public static final Map<String, DeferredHolder<Item, Item>> FOODS = new LinkedHashMap<>();
    public static final DeferredHolder<Item, Item> TURNIP_HARVEST = ITEMS.register("turnip", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> TURNIP_SEEDS = ITEMS.register("turnip_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("turnip").get(), new Item.Properties()));
    static { HARVESTS.put("turnip", TURNIP_HARVEST); SEEDS.put("turnip", TURNIP_SEEDS); }
    public static final DeferredHolder<Item, Item> CABBAGE_HARVEST = ITEMS.register("cabbage", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));
    public static final DeferredHolder<Item, Item> CABBAGE_SEEDS = ITEMS.register("cabbage_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("cabbage").get(), new Item.Properties()));
    static { HARVESTS.put("cabbage", CABBAGE_HARVEST); SEEDS.put("cabbage", CABBAGE_SEEDS); }
    public static final DeferredHolder<Item, Item> TOMATO_HARVEST = ITEMS.register("tomato", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));
    public static final DeferredHolder<Item, Item> TOMATO_SEEDS = ITEMS.register("tomato_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("tomato").get(), new Item.Properties()));
    static { HARVESTS.put("tomato", TOMATO_HARVEST); SEEDS.put("tomato", TOMATO_SEEDS); }
    public static final DeferredHolder<Item, Item> ONION_HARVEST = ITEMS.register("onion", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> ONION_SEEDS = ITEMS.register("onion_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("onion").get(), new Item.Properties()));
    static { HARVESTS.put("onion", ONION_HARVEST); SEEDS.put("onion", ONION_SEEDS); }
    public static final DeferredHolder<Item, Item> LETTUCE_HARVEST = ITEMS.register("lettuce", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> LETTUCE_SEEDS = ITEMS.register("lettuce_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("lettuce").get(), new Item.Properties()));
    static { HARVESTS.put("lettuce", LETTUCE_HARVEST); SEEDS.put("lettuce", LETTUCE_SEEDS); }
    public static final DeferredHolder<Item, Item> RICE_HARVEST = ITEMS.register("rice", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> RICE_SEEDS = ITEMS.register("rice_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("rice").get(), new Item.Properties()));
    static { HARVESTS.put("rice", RICE_HARVEST); SEEDS.put("rice", RICE_SEEDS); }
    public static final DeferredHolder<Item, Item> CORN_HARVEST = ITEMS.register("corn", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));
    public static final DeferredHolder<Item, Item> CORN_SEEDS = ITEMS.register("corn_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("corn").get(), new Item.Properties()));
    static { HARVESTS.put("corn", CORN_HARVEST); SEEDS.put("corn", CORN_SEEDS); }
    public static final DeferredHolder<Item, Item> STRAWBERRY_HARVEST = ITEMS.register("strawberry", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.4f).build())));
    public static final DeferredHolder<Item, Item> STRAWBERRY_SEEDS = ITEMS.register("strawberry_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("strawberry").get(), new Item.Properties()));
    static { HARVESTS.put("strawberry", STRAWBERRY_HARVEST); SEEDS.put("strawberry", STRAWBERRY_SEEDS); }
    public static final DeferredHolder<Item, Item> BLUEBERRY_HARVEST = ITEMS.register("blueberry", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> BLUEBERRY_SEEDS = ITEMS.register("blueberry_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("blueberry").get(), new Item.Properties()));
    static { HARVESTS.put("blueberry", BLUEBERRY_HARVEST); SEEDS.put("blueberry", BLUEBERRY_SEEDS); }
    public static final DeferredHolder<Item, Item> CRANBERRY_HARVEST = ITEMS.register("cranberry", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> CRANBERRY_SEEDS = ITEMS.register("cranberry_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("cranberry").get(), new Item.Properties()));
    static { HARVESTS.put("cranberry", CRANBERRY_HARVEST); SEEDS.put("cranberry", CRANBERRY_SEEDS); }
    public static final DeferredHolder<Item, Item> GARLIC_HARVEST = ITEMS.register("garlic", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> GARLIC_SEEDS = ITEMS.register("garlic_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("garlic").get(), new Item.Properties()));
    static { HARVESTS.put("garlic", GARLIC_HARVEST); SEEDS.put("garlic", GARLIC_SEEDS); }
    public static final DeferredHolder<Item, Item> HERB_HARVEST = ITEMS.register("herb", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(2).saturationModifier(0.3f).build())));
    public static final DeferredHolder<Item, Item> HERB_SEEDS = ITEMS.register("herb_seeds", () -> new FFSeedItem(FFBlocks.CROPS.get("herb").get(), new Item.Properties()));
    static { HARVESTS.put("herb", HERB_HARVEST); SEEDS.put("herb", HERB_SEEDS); }
    public static final DeferredHolder<Item, Item> APPLE_PIE = ITEMS.register("apple_pie", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8f).build())));
    static { FOODS.put("apple_pie", APPLE_PIE); }
    public static final DeferredHolder<Item, Item> BERRY_TART = ITEMS.register("berry_tart", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.7f).build())));
    static { FOODS.put("berry_tart", BERRY_TART); }
    public static final DeferredHolder<Item, Item> VEGETABLE_SOUP = ITEMS.register("vegetable_soup", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.8f).build())));
    static { FOODS.put("vegetable_soup", VEGETABLE_SOUP); }
    public static final DeferredHolder<Item, Item> TOMATO_SOUP = ITEMS.register("tomato_soup", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.7f).build())));
    static { FOODS.put("tomato_soup", TOMATO_SOUP); }
    public static final DeferredHolder<Item, Item> HERB_TEA = ITEMS.register("herb_tea", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.5f).build())));
    static { FOODS.put("herb_tea", HERB_TEA); }
    public static final DeferredHolder<Item, Item> BERRY_JAM = ITEMS.register("berry_jam", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build())));
    static { FOODS.put("berry_jam", BERRY_JAM); }
    public static final DeferredHolder<Item, Item> ROASTED_CORN = ITEMS.register("roasted_corn", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build())));
    static { FOODS.put("roasted_corn", ROASTED_CORN); }
    public static final DeferredHolder<Item, Item> GARDEN_SALAD = ITEMS.register("garden_salad", () -> new Item(new Item.Properties().food(new FoodProperties.Builder().nutrition(5).saturationModifier(0.6f).build())));
    static { FOODS.put("garden_salad", GARDEN_SALAD); }
    public static final DeferredHolder<Item, Item> FIELD_NOTES = ITEMS.registerSimpleItem("field_notes");
    public static final DeferredHolder<Item, Item> DRIED_HERBS = ITEMS.registerSimpleItem("dried_herbs");
    public static final DeferredHolder<Item, Item> HONEY_JAR = ITEMS.registerSimpleItem("honey_jar");
    public static final DeferredHolder<Item, Item> MILK_BOTTLE = ITEMS.registerSimpleItem("milk_bottle");
    public static final DeferredHolder<Item, Item> FISHING_JOURNAL = ITEMS.registerSimpleItem("fishing_journal");
    public static final DeferredHolder<Item, Item> SEASON_CALENDAR = ITEMS.register("season_calendar", () -> new SeasonCalendarItem(new Item.Properties().stacksTo(1)));

    private static Supplier<Item> blockItem(String id, Supplier<? extends Block> block) {
        return ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties()));
    }
    public static final Supplier<Item> KITCHEN_COUNTER_ITEM = blockItem("kitchen_counter", FFBlocks.KITCHEN_COUNTER);
    public static final Supplier<Item> PANTRY_ITEM = blockItem("pantry", FFBlocks.PANTRY);
    public static final Supplier<Item> FLOWER_BOX_ITEM = blockItem("flower_box", FFBlocks.FLOWER_BOX);
    public static final Supplier<Item> PLANTER_ITEM = blockItem("planter", FFBlocks.PLANTER);
    public static final Supplier<Item> PICNIC_BLANKET_ITEM = blockItem("picnic_blanket", FFBlocks.PICNIC_BLANKET);
    public static final Supplier<Item> CAMP_LANTERN_ITEM = blockItem("camp_lantern", FFBlocks.CAMP_LANTERN);
    public static final Supplier<Item> FIELD_JOURNAL_STAND_ITEM = blockItem("field_journal_stand", FFBlocks.FIELD_JOURNAL_STAND);

    public static final Supplier<CreativeModeTab> TAB = TABS.register("main", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.fernandfable.main"))
        .icon(() -> new ItemStack(STRAWBERRY_HARVEST.get()))
        .displayItems((params, output) -> {
            HARVESTS.values().forEach(h -> output.accept(h.get()));
            SEEDS.values().forEach(s -> output.accept(s.get()));
            FOODS.values().forEach(f -> output.accept(f.get()));
            output.accept(FIELD_NOTES.get()); output.accept(DRIED_HERBS.get()); output.accept(HONEY_JAR.get());
            output.accept(MILK_BOTTLE.get()); output.accept(FISHING_JOURNAL.get()); output.accept(SEASON_CALENDAR.get());
            output.accept(KITCHEN_COUNTER_ITEM.get()); output.accept(PANTRY_ITEM.get()); output.accept(FLOWER_BOX_ITEM.get());
            output.accept(PLANTER_ITEM.get()); output.accept(PICNIC_BLANKET_ITEM.get()); output.accept(CAMP_LANTERN_ITEM.get());
            output.accept(FIELD_JOURNAL_STAND_ITEM.get());
        }).build());

    public static void register(IEventBus bus) { ITEMS.register(bus); TABS.register(bus); }
}
