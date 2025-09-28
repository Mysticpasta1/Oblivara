package com.mystic.oblivara.init;

import com.mystic.oblivara.utils.Lazy;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import org.jetbrains.annotations.NotNull;

public class ArmorInit {
    public static final ArmorMaterial LUMINITE_ARMOR_MATERIAL = new BasicArmorMaterial("luminite", 47, new int[]{5, 7, 9, 5}, 25, SoundEvents.ARMOR_EQUIP_IRON, 6.0F, 0.5F,  new Lazy<>(() -> Ingredient.of(ItemInit.LUMINITE_INGOT.get())));
    public static final ArmorMaterial STARLIT_ARMOR_MATERIAL = new BasicArmorMaterial("starlit", 42, new int[]{4, 7, 8, 4}, 20, SoundEvents.ARMOR_EQUIP_IRON, 3.0F, 0.3F, new Lazy<>(() -> Ingredient.of(ItemInit.STARLIT_INGOT.get())));

    private record BasicArmorMaterial(String name, int maxDamageFactor, int[] damageReductionAmountArray,
                                      int enchantability, SoundEvent soundEvent, float toughness,
                                      float knockbackResistance,
                                      Lazy<Ingredient> repairMaterial) implements ArmorMaterial {

        private static final int[] Max_Damage_Array = new int[]{13, 15, 16, 11};

        @Override
        public int getDurabilityForType(ArmorItem.Type pType) {
            return Max_Damage_Array[pType.getSlot().getIndex()] * maxDamageFactor;
        }

        @Override
        public int getDefenseForType(ArmorItem.Type pType) {
            return damageReductionAmountArray[pType.getSlot().getIndex()];
        }

        @Override
        public int getEnchantmentValue() {
            return enchantability;
        }

        @Override
        public @NotNull SoundEvent getEquipSound() {
            return soundEvent;
        }

        @Override
        public @NotNull Ingredient getRepairIngredient() {
            return repairMaterial.get();
        }

        @OnlyIn(Dist.CLIENT)
        @Override
        public @NotNull String getName() {
            return name;
        }

        @Override
        public float getToughness() {
            return toughness;
        }

        @Override
        public float getKnockbackResistance() {
            return this.knockbackResistance;
        }
    }
}