package dev.fernandfable.registry;

import dev.fernandfable.FernAndFable;
import dev.fernandfable.block.FFSeedItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

public final class FFBlocks {
    private FFBlocks() {}
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, FernAndFable.MOD_ID);
    public static final Map<String, DeferredHolder<Block, CropBlock>> CROPS = new LinkedHashMap<>();
    public static final DeferredHolder<Block, Block> KITCHEN_COUNTER = decor("kitchen_counter", MapColor.WOOD);
    public static final DeferredHolder<Block, Block> PANTRY = decor("pantry", MapColor.WOOD);
    public static final DeferredHolder<Block, Block> FLOWER_BOX = decor("flower_box", MapColor.PLANT);
    public static final DeferredHolder<Block, Block> PLANTER = decor("planter", MapColor.DIRT);
    public static final DeferredHolder<Block, Block> PICNIC_BLANKET = decor("picnic_blanket", MapColor.COLOR_RED);
    public static final DeferredHolder<Block, Block> CAMP_LANTERN = BLOCKS.register("camp_lantern", () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.METAL).strength(1.0F).lightLevel(s -> 13).sound(SoundType.LANTERN)));
    public static final DeferredHolder<Block, Block> FIELD_JOURNAL_STAND = decor("field_journal_stand", MapColor.WOOD);


    static {
        crop("turnip", () -> FFItems.TURNIP_SEEDS.get());
        crop("cabbage", () -> FFItems.CABBAGE_SEEDS.get());
        crop("tomato", () -> FFItems.TOMATO_SEEDS.get());
        crop("onion", () -> FFItems.ONION_SEEDS.get());
        crop("lettuce", () -> FFItems.LETTUCE_SEEDS.get());
        crop("rice", () -> FFItems.RICE_SEEDS.get());
        crop("corn", () -> FFItems.CORN_SEEDS.get());
        crop("strawberry", () -> FFItems.STRAWBERRY_SEEDS.get());
        crop("blueberry", () -> FFItems.BLUEBERRY_SEEDS.get());
        crop("cranberry", () -> FFItems.CRANBERRY_SEEDS.get());
        crop("garlic", () -> FFItems.GARLIC_SEEDS.get());
        crop("herb", () -> FFItems.HERB_SEEDS.get());
    }

    private static DeferredHolder<Block, Block> decor(String id, MapColor color) {
        return BLOCKS.register(id, () -> new Block(BlockBehaviour.Properties.of().mapColor(color).strength(1.5F).sound(SoundType.WOOD)));
    }

    public static DeferredHolder<Block, CropBlock> crop(String id, Supplier<? extends net.minecraft.world.item.Item> seed) {
        DeferredHolder<Block, CropBlock> holder = BLOCKS.register(id, () -> new CropBlock(BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.CROP)) {
            @Override protected net.minecraft.world.level.ItemLike getBaseSeedId() { return seed.get(); }
        });
        CROPS.put(id, holder);
        return holder;
    }

    public static void register(IEventBus bus) { BLOCKS.register(bus); }
}
