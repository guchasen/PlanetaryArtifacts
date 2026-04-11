package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeMap;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class MoonEndorsement extends PArtifactsBase {
    public MoonEndorsement(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }
    private static final UUID ARMOR_TOUGHNESS_UUID = UUID.fromString("f58d9935-8cb4-45e9-bb11-f05d53b9a921");
    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)) {
            var modifier = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if (modifier != null) {
                if(modifier.getModifier(ARMOR_TOUGHNESS_UUID) != null){
                    return;
                }
                modifier.addTransientModifier(new AttributeModifier(ARMOR_TOUGHNESS_UUID,
                        "Moon Endorsement Armor Toughness", 0.5, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
    }

    @Override
    public void removeAttributes(SlotContext slotContext) {
        AttributeMap attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)) {
            AttributeInstance instance = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if (instance != null) {
                instance.removeModifier(ARMOR_TOUGHNESS_UUID);
            }
        }
    }
}
