package com.guchasen.planetaryartifacts.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;

public abstract class PArtifactsBase extends Item implements ICurioItem {

    private String tooltip;

    public PArtifactsBase(Properties pProperties,String tooltip) {
        super(pProperties.stacksTo(1).fireResistant());
        this.tooltip = tooltip;
    }
    public PArtifactsBase(Properties pProperties){
        super(pProperties.stacksTo(1).fireResistant());
    }




    //是否有附魔光泽
    @Override
    public boolean isFoil(@NotNull ItemStack stack) {
        return false;
    }


    //附魔相关
    @Override
    public boolean canApplyAtEnchantingTable(ItemStack stack, Enchantment enchantment) {
        return false;
    }

    @Override
    public boolean isBookEnchantable(ItemStack stack, ItemStack book) {
        return false;
    }

    @Override
    public boolean isEnchantable(@NotNull ItemStack stack) {
        return false;
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        super.appendHoverText(pStack, pLevel, pTooltipComponents, pIsAdvanced);
        pTooltipComponents.add(Component.literal(""));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.common").withStyle(ChatFormatting.WHITE));
        pTooltipComponents.add(Component.translatable(this.tooltip).withStyle(ChatFormatting.GRAY));
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if(slotContext.entity().tickCount % 20 == 0){
            this.applyAttributes(slotContext, stack);
        }
    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack){
        this.applyAttributes(slotContext,stack);
    }
    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack){
        this.removeAttributes(slotContext);
    }

    public abstract void applyAttributes(SlotContext slotContext, ItemStack stack);
    public abstract void removeAttributes(SlotContext slotContext);
}
