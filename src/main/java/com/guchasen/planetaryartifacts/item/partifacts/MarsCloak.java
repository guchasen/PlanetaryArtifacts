package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class MarsCloak extends PArtifactsBase {
    private String tooltip;
    private static final UUID ATTACK_SPEED_UUID = UUID.fromString("f5bcb992-c451-4e98-87b5-2f0e99d36637");
    public MarsCloak(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }

    public MarsCloak(Properties pProperties) {
        super(pProperties);
    }


    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ATTACK_SPEED)) {
            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
            if (modifier != null) {
                if(modifier.getModifier(ATTACK_SPEED_UUID) != null){
                    return;
                }
                //modifier.removeModifier(ARMOR_TOUGHNESS_UUID);
                modifier.addTransientModifier(new AttributeModifier(ATTACK_SPEED_UUID,
                        "MarsCloak Attack Speed", 0.1, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
    }
    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.ATTACK_SPEED)) {
            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
            if (modifier != null) {
                modifier.removeModifier(ATTACK_SPEED_UUID);
            }
        }
    }
}
