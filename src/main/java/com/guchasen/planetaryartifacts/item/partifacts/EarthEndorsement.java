package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class EarthEndorsement extends PArtifactsBase {
    public EarthEndorsement(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }

    public EarthEndorsement(Properties pProperties) {
        super(pProperties);
    }
    private static final UUID ARMOR_UUID = UUID.fromString("ee10fddd-b821-40fc-8a45-ec73c7224fe3");

    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ARMOR)) {
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if (modifier != null) {
                if(modifier.getModifier(ARMOR_UUID) != null){
                    return;
                }
                modifier.addTransientModifier(new AttributeModifier(ARMOR_UUID,
                        "Earth Endorsement Armor", 0.5, AttributeModifier.Operation.MULTIPLY_BASE));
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
