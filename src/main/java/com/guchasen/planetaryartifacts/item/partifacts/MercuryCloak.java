package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import top.theillusivec4.curios.api.SlotContext;

import java.util.UUID;

public class MercuryCloak extends PArtifactsBase {
    private static final UUID MOVEMENT_SPEED_UUID = UUID.fromString("65611cb3-b61a-418e-8ce2-fbb5281ec119");
    private String tooltip;
    public MercuryCloak(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }

    public MercuryCloak(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public void curioTick(SlotContext slotContext, ItemStack stack) {
        if(slotContext.entity().tickCount % 20 == 0){
            this.applyAttributes(slotContext, stack);
            var entity = slotContext.entity();
            if(!entity.hasEffect(MobEffects.FIRE_RESISTANCE)){
                MobEffectInstance effectInstance = new MobEffectInstance(MobEffects.FIRE_RESISTANCE, Integer.MAX_VALUE, 0, false, false,true);
                entity.addEffect(effectInstance);
            }
        }
    }

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        super.onUnequip(slotContext, newStack, stack);
        if(slotContext.entity().hasEffect(MobEffects.FIRE_RESISTANCE)){
            slotContext.entity().removeEffect(MobEffects.FIRE_RESISTANCE);
        }
    }

    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.MOVEMENT_SPEED)) {
            var modifier = attributes.getInstance(Attributes.MOVEMENT_SPEED);
            if (modifier != null) {
                if(modifier.getModifier(MOVEMENT_SPEED_UUID) != null){
                    return;
                }
                modifier.addTransientModifier(new AttributeModifier(MOVEMENT_SPEED_UUID,
                        "MercuryCloak Movement Speed", 0.1, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }

    }

    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        if (attributes.hasAttribute(Attributes.MOVEMENT_SPEED)) {
            var modifier = attributes.getInstance(Attributes.MOVEMENT_SPEED);
            if (modifier != null && modifier.getModifier(MOVEMENT_SPEED_UUID) != null) {
                modifier.removeModifier(MOVEMENT_SPEED_UUID);
            }
        }
    }
}
