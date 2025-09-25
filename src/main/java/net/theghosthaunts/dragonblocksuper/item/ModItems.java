package net.theghosthaunts.dragonblocksuper.item;

import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theghosthaunts.dragonblocksuper.DragonBlockSuper;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DragonBlockSuper.MODID);

    public static final DeferredItem<Item> SENZUBEAN = ITEMS.register("senzubean",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FLYINGNIMBUS = ITEMS.register("flyingnimbus",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
