package net.bag.tutorialmod.datagen;

import net.bag.tutorialmod.TutorialMod;
import net.bag.tutorialmod.item.ModItems;
import net.bag.tutorialmod.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagProvider extends ItemTagsProvider {
    public ModItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                              CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, TutorialMod.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ModTags.Items.TRANSFORMABLE_ITEMS)
                .add(ModItems.BISMUTH.get())
                .add(ModItems.RAW_BISMUTH.get())
                .add(Items.COAL)
                .add(Items.STICK)
                .add(Items.COMPASS);

        tag(ItemTags.SWORDS)
                .add(ModItems.BISMUTH_SWORD.get())
                .add(ModItems.TOPAZ_SWORD.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.BISMUTH_PICKAXE.get())
                .add(ModItems.TOPAZ_PICKAXE.get());
        tag(ItemTags.PICKAXES)
                .add(ModItems.BISMUTH_HAMMER.get());
        tag(ItemTags.SHOVELS)
                .add(ModItems.BISMUTH_SHOVEL.get())
                .add(ModItems.TOPAZ_SHOVEL.get());
        tag(ItemTags.AXES)
                .add(ModItems.BISMUTH_AXE.get())
                .add(ModItems.TOPAZ_AXE.get());
        tag(ItemTags.HOES)
                .add(ModItems.BISMUTH_HOE.get())
                .add(ModItems.TOPAZ_HOE.get());

        this.tag(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.BISMUTH_HELMET.get())
                .add(ModItems.BISMUTH_CHESTPLATE.get())
                .add(ModItems.BISMUTH_LEGGINGS.get())
                .add(ModItems.BISMUTH_BOOTS.get())
                .add(ModItems.TOPAZ_HELMET.get())
                .add(ModItems.TOPAZ_CHESTPLATE.get())
                .add(ModItems.TOPAZ_LEGGINGS.get())
                .add(ModItems.TOPAZ_BOOTS.get());

        this.tag(ItemTags.ARMOR_ENCHANTABLE)
                .add(ModItems.BISMUTH_HELMET.get())
                .add(ModItems.BISMUTH_CHESTPLATE.get())
                .add(ModItems.BISMUTH_LEGGINGS.get())
                .add(ModItems.BISMUTH_BOOTS.get())
                .add(ModItems.TOPAZ_HELMET.get())
                .add(ModItems.TOPAZ_CHESTPLATE.get())
                .add(ModItems.TOPAZ_LEGGINGS.get())
                .add(ModItems.TOPAZ_BOOTS.get());


        this.tag(ItemTags.TRIM_MATERIALS)
                .add(ModItems.BISMUTH.get());

        this.tag(ItemTags.TRIM_TEMPLATES)
                .add(ModItems.BAG_SMITHING_TEMPLATE.get());

        this.tag(ItemTags.BOW_ENCHANTABLE)
                .add(ModItems.BISMUTH_BOW.get())
                .add(ModItems.TOPAZ_BOW.get());



    }
}