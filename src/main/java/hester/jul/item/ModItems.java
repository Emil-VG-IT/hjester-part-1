package hester.jul.item;


import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.AxeItem;
import hester.jul.Hjester;
import hester.jul.item.armor.SantaniumArmorMaterial;
import hester.jul.item.tool.SantaniumMaterial;




public class ModItems {

    public static final ResourceKey<CreativeModeTab> CUSTOM_ITEM_GROUP_KEY = ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), ResourceLocation.fromNamespaceAndPath(Hjester.MOD_ID, "item_group"));
    public static final CreativeModeTab CUSTOM_ITEM_GROUP = FabricItemGroup.builder()
		.icon(() -> new ItemStack(ModItems.SANTANIUM_HELMET))
		.title(Component.translatable("itemGroup.example-mod"))
		.build();

    public static final Item SANTANIUM_HELMET = register(
        new ArmorItem(SantaniumArmorMaterial.SANTANIUM,ArmorItem.Type.HELMET,new Item.Properties()
        .durability(ArmorItem.Type.HELMET.getDurability(SantaniumArmorMaterial.SANTANIUM_DURABILITY_MULTIPLIER))),
        "santanium_helmet");
    
    public  static final Item SANTANIUM_CHESTPLATE = register(
        new ArmorItem(SantaniumArmorMaterial.SANTANIUM, ArmorItem.Type.CHESTPLATE, new Item.Properties()
        .durability(ArmorItem.Type.CHESTPLATE.getDurability(SantaniumArmorMaterial.SANTANIUM_DURABILITY_MULTIPLIER))),
        "santanium_chestplate");

    public  static final Item SANTANIUM_LEGGINGS = register(
        new ArmorItem(SantaniumArmorMaterial.SANTANIUM, ArmorItem.Type.LEGGINGS, new Item.Properties()
        .durability(ArmorItem.Type.LEGGINGS.getDurability(SantaniumArmorMaterial.SANTANIUM_DURABILITY_MULTIPLIER))),
        "santanium_leggings");

    public static final Item SANTANIUM_BOOTS = register(
        new ArmorItem(SantaniumArmorMaterial.SANTANIUM, ArmorItem.Type.BOOTS, new Item.Properties()
        .durability(ArmorItem.Type.BOOTS.getDurability(SantaniumArmorMaterial.SANTANIUM_DURABILITY_MULTIPLIER))),
        "santanium_boots");

    public static final Item SANTANIUM_SWORD = register(
        new SwordItem(SantaniumMaterial.INSTANCE, new Item.Properties()),
        "santanium_sword");
    
    public static final Item SANTANIUM_AXE = register(
        new AxeItem(SantaniumMaterial.INSTANCE, new Item.Properties()),
        "santanium_axe");

    public static final Item SANTANIUM_HOE = register(
        new HoeItem(SantaniumMaterial.INSTANCE, new Item.Properties()),
        "santanium_hoe");

    public static final Item SANTANIUM_PICKAXE = register(
        new PickaxeItem(SantaniumMaterial.INSTANCE, new Item.Properties()), 
        "santanium_pickaxe");

    public static final Item SANTANIUM_SHOVEL = register(
        new ShovelItem(SantaniumMaterial.INSTANCE, new Item.Properties()),
        "santanium_shovel");
    
    public static final Item RAW_SANTANIUM = register(
        new Item(new Item.Properties()),
        "raw_santanium");

    public static final Item SANTANIUM_INGOT = register(
        new Item(new Item.Properties()),
        "santanium_ingot");

    public static final Item SANTANIUM_BLOCK = register(
        new Item(new Item.Properties()),
        "santanium_block");


    public static Item register(Item item, String id) {
        // Create the identifier for the item.
        ResourceLocation itemID = ResourceLocation.fromNamespaceAndPath(Hjester.MOD_ID, id);

        // Register the item.
        Item registeredItem = Registry.register(BuiltInRegistries.ITEM, itemID, item);

        // Return the registered item!
        return registeredItem;
    }

    public static void initialize() {

                // Register the group.
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, CUSTOM_ITEM_GROUP_KEY, CUSTOM_ITEM_GROUP);

        // Register items to the custom item group.
        ItemGroupEvents.modifyEntriesEvent(CUSTOM_ITEM_GROUP_KEY).register(itemGroup -> {
                itemGroup.accept(ModItems.RAW_SANTANIUM);
                itemGroup.accept(ModItems.SANTANIUM_INGOT);
                itemGroup.accept(ModItems.SANTANIUM_HELMET);
                itemGroup.accept(ModItems.SANTANIUM_CHESTPLATE);
                itemGroup.accept(ModItems.SANTANIUM_LEGGINGS);
                itemGroup.accept(ModItems.SANTANIUM_BOOTS);
                itemGroup.accept(ModItems.SANTANIUM_SHOVEL);
                itemGroup.accept(ModItems.SANTANIUM_PICKAXE);
                itemGroup.accept(ModItems.SANTANIUM_AXE);
                itemGroup.accept(ModItems.SANTANIUM_HOE);
                itemGroup.accept(ModItems.SANTANIUM_SWORD);
        });
///      ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS)
 //           .register((itemGroup) -> {
   //             itemGroup.accept(ModItems.RAW_SANTANIUM);
   //             itemGroup.accept(ModItems.SANTANIUM_INGOT);
  //          });
   //     ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT)
  //          .register((itemGroup) -> {
   //             itemGroup.accept(ModItems.SANTANIUM_HELMET);
   //             itemGroup.accept(ModItems.SANTANIUM_CHESTPLATE);
  //              itemGroup.accept(ModItems.SANTANIUM_LEGGINGS);
   //             itemGroup.accept(ModItems.SANTANIUM_BOOTS);
//                });
  //      ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
   //         .register((itemGroup) -> {
    //        itemGroup.accept(ModItems.SANTANIUM_SHOVEL);
   //         itemGroup.accept(ModItems.SANTANIUM_PICKAXE);
   //         itemGroup.accept(ModItems.SANTANIUM_AXE);
   //         itemGroup.accept(ModItems.SANTANIUM_HOE);
    //        });
    };
}
