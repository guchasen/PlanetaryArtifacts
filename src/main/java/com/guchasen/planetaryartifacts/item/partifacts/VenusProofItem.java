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
//    private static final UUID ATTACK_DAMAGE_UUID = UUID.fromString("948225b0-b722-4a12-9364-a2204f651701");
//    private static final UUID ATTACK_SPEED_UUID = UUID.fromString("99134065-949e-4af9-a868-abd1a72c5b1d");
    private static final UUID MAX_HEALTH_UUID = UUID.fromString("46bcde49-471a-446c-8bfb-603b0b323b6f");
//    private static final UUID ARMOR_UUID = UUID.fromString("fe91dd9f-987d-4a2d-8a24-a0446aa3df96");
//    private static final UUID KNOCKBACK_RESISTANCE_UUID = UUID.fromString("b242bb85-66ee-4250-9537-85d23e9163cf");

    public VenusProofItem(Properties properties) {
        super(properties);
    }
    public VenusProofItem(Properties properties, String tooltip){
        super(properties, tooltip);
    }

//    @Override
//    public void curioTick(SlotContext slotContext, ItemStack stack) {
//        if (slotContext.entity().tickCount % 20 == 0) {
//            applyAttributes(slotContext, stack);
//        }
//    }

//    @Override
//    public void onEquip(SlotContext slotContext, ItemStack prevStack, ItemStack stack) {
//        applyAttributes(slotContext, stack);
//    }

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
        
//        if (attributes.hasAttribute(Attributes.ATTACK_DAMAGE)) {
//            var modifier = attributes.getInstance(Attributes.ATTACK_DAMAGE);
//            if (modifier != null) {
//                modifier.removeModifier(ATTACK_DAMAGE_UUID);
//                modifier.addTransientModifier(new AttributeModifier(ATTACK_DAMAGE_UUID,
//                    "Venus Proof Attack Damage", 10.0, AttributeModifier.Operation.ADDITION));
//            }
//        }
//
//        if (attributes.hasAttribute(Attributes.ATTACK_SPEED)) {
//            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
//            if (modifier != null) {
//                modifier.removeModifier(ATTACK_SPEED_UUID);
//                modifier.addTransientModifier(new AttributeModifier(ATTACK_SPEED_UUID,
//                    "Venus Proof Attack Speed", 0.1, AttributeModifier.Operation.ADDITION));
//            }
//        }
        
        if (attributes.hasAttribute(Attributes.MAX_HEALTH)) {
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if (modifier != null) {
                modifier.removeModifier(MAX_HEALTH_UUID);
                modifier.addTransientModifier(new AttributeModifier(MAX_HEALTH_UUID, 
                    "Venus Proof Max Health", 10.0, AttributeModifier.Operation.ADDITION));
            }
        }
        
//        if (attributes.hasAttribute(Attributes.ARMOR)) {
//            var modifier = attributes.getInstance(Attributes.ARMOR);
//            if (modifier != null) {
//                modifier.removeModifier(ARMOR_UUID);
//                modifier.addTransientModifier(new AttributeModifier(ARMOR_UUID,
//                    "Venus Proof Armor", 10.0, AttributeModifier.Operation.ADDITION));
//            }
//        }
//
//        if (attributes.hasAttribute(Attributes.KNOCKBACK_RESISTANCE)) {
//            var modifier = attributes.getInstance(Attributes.KNOCKBACK_RESISTANCE);
//            if (modifier != null) {
//                modifier.removeModifier(KNOCKBACK_RESISTANCE_UUID);
//                modifier.addTransientModifier(new AttributeModifier(KNOCKBACK_RESISTANCE_UUID,
//                    "Venus Proof Knockback Resistance", 1.0, AttributeModifier.Operation.ADDITION));
//            }
//        }
        

    }

    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        
//        if (attributes.hasAttribute(Attributes.ATTACK_DAMAGE)) {
//            var modifier = attributes.getInstance(Attributes.ATTACK_DAMAGE);
//            if (modifier != null) {
//                modifier.removeModifier(ATTACK_DAMAGE_UUID);
//            }
//        }
//
//        if (attributes.hasAttribute(Attributes.ATTACK_SPEED)) {
//            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
//            if (modifier != null) {
//                modifier.removeModifier(ATTACK_SPEED_UUID);
//            }
//        }
        
        if (attributes.hasAttribute(Attributes.MAX_HEALTH)) {
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if (modifier != null) {
                modifier.removeModifier(MAX_HEALTH_UUID);
            }
        }
        
//        if (attributes.hasAttribute(Attributes.ARMOR)) {
//            var modifier = attributes.getInstance(Attributes.ARMOR);
//            if (modifier != null) {
//                modifier.removeModifier(ARMOR_UUID);
//            }
//        }
//
//        if (attributes.hasAttribute(Attributes.KNOCKBACK_RESISTANCE)) {
//            var modifier = attributes.getInstance(Attributes.KNOCKBACK_RESISTANCE);
//            if (modifier != null) {
//                modifier.removeModifier(KNOCKBACK_RESISTANCE_UUID);
//            }
//        }
        

    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return true;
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