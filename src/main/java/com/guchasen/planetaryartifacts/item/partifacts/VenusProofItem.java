package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.Properties;
import java.util.UUID;

public class VenusProofItem extends PArtifactsBase {

    private String tooltip;
    private static final UUID MAX_HEALTH_UUID = UUID.fromString("46bcde49-471a-446c-8bfb-603b0b323b6f");

    public VenusProofItem(Properties properties) {
        super(properties);
    }
    public VenusProofItem(Properties properties, String tooltip){
        super(properties, tooltip);
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        removeAttributes(slotContext);
        if(slotContext.entity().getHealth() > slotContext.entity().getMaxHealth()){
            slotContext.entity().setHealth(slotContext.entity().getMaxHealth());
        }
    }

    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        
        if (attributes.hasAttribute(Attributes.MAX_HEALTH)) {
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if (modifier != null) {
                modifier.removeModifier(MAX_HEALTH_UUID);
                modifier.addTransientModifier(new AttributeModifier(MAX_HEALTH_UUID, 
                    "Venus Proof Max Health", 10.0, AttributeModifier.Operation.ADDITION));
            }
        }
    }
    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        
        if (attributes.hasAttribute(Attributes.MAX_HEALTH)) {
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if (modifier != null) {
                modifier.removeModifier(MAX_HEALTH_UUID);
            }
        }
    }
    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
    }

}