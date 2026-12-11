package hester.jul.item.tool;

import hester.jul.item.ModItems;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

public class SantaniumMaterial implements Tier{

    public static final SantaniumMaterial INSTANCE = new SantaniumMaterial();

    @Override
    public int getUses() {
        return 800;
    }

    @Override
    public float getSpeed(){
        return 7.0F;
    }


    @Override
    public float getAttackDamageBonus() {
        return 1.5F;
    }

	@Override
	public TagKey<Block> getIncorrectBlocksForDrops() {
		return BlockTags.INCORRECT_FOR_DIAMOND_TOOL;
	}


    @Override
    public int getEnchantmentValue() {
	return 22;
    }

    @Override
    public Ingredient getRepairIngredient() {
	return Ingredient.of(ModItems.SANTANIUM_INGOT);
    }
}
