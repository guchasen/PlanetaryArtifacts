package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class MoonNecklace extends PArtifactsBase {
    private String tooltip;
    private static final UUID ARMOR_TOUGHNESS_UUID = UUID.fromString("76690676-f48d-4c04-9f88-f4bf1d1587e7");

    public MoonNecklace(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }

    public MoonNecklace(Properties pProperties) {
        super(pProperties);
    }


    @Override
//    public void curioTick(SlotContext slotContext, ItemStack stack) {
//        if(slotContext.entity().tickCount % 20 == 0){
//            applyAttributes(slotContext, stack);
//        }
//    }


//    @Override
//    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
//
//        applyAttributes(slotContext, stack);
//    }
//
//    @Override
//    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
//
//        removeAttributes(slotContext);
//    }


    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)) {
            var modifier = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if (modifier != null) {
                if(modifier.getModifier(ARMOR_TOUGHNESS_UUID) != null){
                    return;
                }
                //modifier.removeModifier(ARMOR_TOUGHNESS_UUID);
                modifier.addTransientModifier(new AttributeModifier(ARMOR_TOUGHNESS_UUID,
                        "Moon Necklace Armor Toughness", 2.0, AttributeModifier.Operation.ADDITION));
            }
        }
    }
    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)) {
            var modifier = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if (modifier != null) {
                modifier.removeModifier(ARMOR_TOUGHNESS_UUID);
            }
        }
    }
}
