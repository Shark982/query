package andrew.query.item;

import andrew.query.Query;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {

    public static final Item PINK_GARNET = registerItem("pink_garnet", new Item.Settings());
    public static final Item RAW_PINK_GARNET = registerItem("raw_pink_garnet", new Item.Settings());

    /**
    This method register an item in a registry(where Minecraft holds its objects).
    The register method that we use needs a:
    <p>1. specific registry key (denoted in the method as var key) that describes (identifies it using our mod id and the name of the item) the item that we want to store there
    <p>2. it also needs item settings that we can get from the registry key
    <p>(Hope this is correct)
    */

    private static Item registerItem(String name, Item.Settings settings) {
        var key = RegistryKey.of(RegistryKeys.ITEM, Identifier.of(Query.MOD_ID, name));
        return Items.register(key, Item::new, settings.registryKey(key));
    }

    /**
     * This method adds all mod items to the creative menu
     */
    public static void registerModItems() {
        Query.LOGGER.info("Registering mod items for " + Query.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(PINK_GARNET);
            fabricItemGroupEntries.add(RAW_PINK_GARNET);
        });
    }
}
