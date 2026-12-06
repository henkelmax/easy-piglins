package de.maxhenkel.easypiglins.items;

import com.mojang.serialization.MapCodec;
import de.maxhenkel.easypiglins.EasyPiglinsMod;
import de.maxhenkel.easypiglins.blocks.ModBlocks;
import de.maxhenkel.easypiglins.datacomponents.PiglinData;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

public class ModItems {

    private static final DeferredRegister.Items ITEM_REGISTER = DeferredRegister.createItems(EasyPiglinsMod.MODID);

    public static final DeferredHolder<Item, PiglinItem> PIGLIN = ITEM_REGISTER.registerItem("piglin", PiglinItem::new);
    public static final DeferredHolder<Item, BlockItem> BARTERER = ITEM_REGISTER.registerSimpleBlockItem(ModBlocks.BARTERER);

    private static final DeferredRegister<DataComponentType<?>> DATA_COMPONENT_TYPE_REGISTER = DeferredRegister.create(BuiltInRegistries.DATA_COMPONENT_TYPE, EasyPiglinsMod.MODID);
    public static final DeferredHolder<DataComponentType<?>, DataComponentType<PiglinData>> PIGLIN_DATA_COMPONENT = DATA_COMPONENT_TYPE_REGISTER.register("piglin", () -> DataComponentType.<PiglinData>builder().persistent(PiglinData.CODEC).networkSynchronized(PiglinData.STREAM_CODEC).build());

    private static final DeferredRegister<MapCodec<? extends DispenseBehavior>> DISPENSE_BEHAVIOR_TYPE_REGISTER = DeferredRegister.create(BuiltInRegistries.DISPENSE_BEHAVIOR_TYPE, EasyPiglinsMod.MODID);
    public static final DeferredHolder<MapCodec<? extends DispenseBehavior>, MapCodec<PiglinDispenseBehavior>> PIGLIN_DISPENSE_BEHAVIOR_TYPE = DISPENSE_BEHAVIOR_TYPE_REGISTER.register("piglin", () -> PiglinDispenseBehavior.MAP_CODEC);
    public static final ResourceKey<List<DispenseBehavior>> PIGLIN_DISPENSE_BEHAVIOR = ResourceKey.create(Registries.DISPENSE_BEHAVIOR, Identifier.fromNamespaceAndPath(EasyPiglinsMod.MODID, "piglin"));

    public static void init(IEventBus eventBus) {
        ITEM_REGISTER.register(eventBus);
        DATA_COMPONENT_TYPE_REGISTER.register(eventBus);
        DISPENSE_BEHAVIOR_TYPE_REGISTER.register(eventBus);
    }

}
