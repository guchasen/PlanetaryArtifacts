package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;
import top.theillusivec4.curios.api.type.capability.ICurioItem;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

public class SimpleEarthNecklace extends PArtifactsBase {

    private String tooltip;

    public SimpleEarthNecklace(Properties pProperties) {
        super(pProperties);
    }
    public SimpleEarthNecklace(Properties pProperties,String tooltip) {
        super(pProperties,tooltip);
    }
    private static final UUID ARMOR_UUID = UUID.fromString("de91dd9f-987d-4a2d-8a24-a0446aa3df98");

//    @Override
//    public void curioTick(SlotContext slotContext, ItemStack stack) {
//        super.curioTick(slotContext, stack);
//        if(slotContext.entity().tickCount % 20 == 0){
//            applyAttributes(slotContext, stack);
//        }
//    }

    @Override
    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
        applyAttributes(slotContext, stack);
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        removeAttributes(slotContext);
    }

    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
//        if(attributes.getInstance(Attributes.ARMOR).getModifier(ARMOR_UUID) == null){
//            return;
//        }

        if (attributes.hasAttribute(Attributes.ARMOR)) {
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if (modifier != null) {
//                if(modifier.getModifier(ARMOR_UUID) != null && modifier.hasModifier(modifier.getModifier(ARMOR_UUID))){
//                    return;
//                }
                //modifier.removeModifier(ARMOR_UUID);
                if(modifier.getModifier(ARMOR_UUID) != null){
                    return;
                }
                modifier.addTransientModifier(new AttributeModifier(ARMOR_UUID,
                        "Simple Earth Necklace Armor", 2.0, AttributeModifier.Operation.ADDITION));
            }
        }
    }

    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();

        if (attributes.hasAttribute(Attributes.ARMOR)) {
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if (modifier != null) {
                modifier.removeModifier(ARMOR_UUID);
            }
        }
    }

    /*
    @Override
    public void appendHoverText(ItemStack stack, @Nullable Level level, List<Component> tooltip, TooltipFlag flag) {
        super.appendHoverText(stack, level, tooltip, flag);
        tooltip.add(Component.literal(""));
        tooltip.add(Component.translatable("item.enigmatic_gems.gem_of_concealment.desc1").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("item.enigmatic_gems.gem_of_concealment.desc2").withStyle(ChatFormatting.GRAY));
    }
     */


}
