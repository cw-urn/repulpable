package repulpable;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.function.Function;

public class ModItems {
    public static void initialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, REPULPABLE_CREATIVE_TAB_KEY, REPULPABLE_CREATIVE_TAB);
    }

    public static Item register(ResourceKey<Item> itemKey, Function<Item.Properties, Item> itemFactory, Item.Properties settings) {
        // Create the item instance.
        Item item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    public static final Item SUSPICIOUS_SUBSTANCE = register(
        ModItemIds.SUSPICIOUS_SUBSTANCE,
        ModItemTooltips::new,
        new Item.Properties()
    );

    public static final ResourceKey<CreativeModeTab> REPULPABLE_CREATIVE_TAB_KEY = ResourceKey.create(
            BuiltInRegistries.CREATIVE_MODE_TAB.key(), Main.id("creative_tab")
    );
    public static final CreativeModeTab REPULPABLE_CREATIVE_TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(ModItems.SUSPICIOUS_SUBSTANCE))
            .title(Component.translatable("creativeTab.repulpable"))
            .displayItems((params, output) -> {
                output.accept(ModItems.SUSPICIOUS_SUBSTANCE);
            })
            .build();
}