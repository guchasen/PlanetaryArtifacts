package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class SimpleEarthNecklace extends PArtifactsBase {
    public SimpleEarthNecklace(Properties pProperties,String tooltip) {
        super(pProperties,tooltip);
    }
    private static final UUID ARMOR_UUID = UUID.fromString("de91dd9f-987d-4a2d-8a24-a0446aa3df98");
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();

        if (attributes.hasAttribute(Attributes.ARMOR)) {
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if (modifier != null) {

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
}
