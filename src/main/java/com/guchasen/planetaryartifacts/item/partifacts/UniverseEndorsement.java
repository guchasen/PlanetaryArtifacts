package com.guchasen.planetaryartifacts.item.partifacts;

import com.guchasen.planetaryartifacts.item.PArtifactsBase;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import top.theillusivec4.curios.api.SlotContext;

import java.util.List;
import java.util.UUID;

public class UniverseEndorsement extends PArtifactsBase {

    private String tooltip;
    public UniverseEndorsement(Properties pProperties, String tooltip) {
        super(pProperties, tooltip);
    }

    public UniverseEndorsement(Properties pProperties) {
        super(pProperties);
    }
    private static final UUID MOVEMENT_SPEED_UUID = UUID.fromString("d21b4fc4-ff15-41b4-82b7-76adbd2b3279");
    private static final UUID ATTACK_SPEED_UUID = UUID.fromString("fd0a1cc2-86fb-4578-a3a0-d4c095d5e48b");
    private static final UUID MAX_HEALTH_UUID = UUID.fromString("afec6a41-3bf8-4abf-8b68-fde2df9240ef");
    private static final UUID ARMOR_UUID = UUID.fromString("3f8f9980-df3d-40cd-84aa-d1adc293d1ef");
    private static final UUID ARMOR_TOUGHNESS_UUID = UUID.fromString("aefe1eab-ef16-4c22-a6d9-97f03199f165");

    @Override
    public void onUnequip(SlotContext slotContext, ItemStack newStack, ItemStack stack) {
        super.onUnequip(slotContext, newStack, stack);
        if(slotContext.entity().getHealth() > slotContext.entity().getMaxHealth()){
            slotContext.entity().setHealth(slotContext.entity().getMaxHealth());
        }
    }

    @Override
    public void applyAttributes(SlotContext slotContext, ItemStack stack) {
        var attributes = slotContext.entity().getAttributes();
        if(attributes.hasAttribute(Attributes.MOVEMENT_SPEED)){
            var modifier = attributes.getInstance(Attributes.MOVEMENT_SPEED);
            if(modifier != null){
                modifier.removeModifier(MOVEMENT_SPEED_UUID);
                modifier.addTransientModifier(new AttributeModifier(MOVEMENT_SPEED_UUID,
                        "UniverseEndorsement Movement Speed", 0.2, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
        if(attributes.hasAttribute(Attributes.ATTACK_SPEED)){
            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
            if(modifier != null){
                modifier.removeModifier(ATTACK_SPEED_UUID);
                modifier.addTransientModifier(new AttributeModifier(ATTACK_SPEED_UUID,
                        "UniverseEndorsement Attack Speed", 0.2, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
        if(attributes.hasAttribute(Attributes.MAX_HEALTH)){
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if(modifier != null){
                modifier.removeModifier(MAX_HEALTH_UUID);
                modifier.addTransientModifier(new AttributeModifier(MAX_HEALTH_UUID,
                        "UniverseEndorsement Max Health", 0.5, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
        if(attributes.hasAttribute(Attributes.ARMOR)){
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if(modifier != null){
                modifier.removeModifier(ARMOR_UUID);
                modifier.addTransientModifier(new AttributeModifier(ARMOR_UUID,
                        "UniverseEndorsement Armor", 1.0, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
        if(attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)){
            var modifier = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if(modifier != null){
                modifier.removeModifier(ARMOR_TOUGHNESS_UUID);
                modifier.addTransientModifier(new AttributeModifier(ARMOR_TOUGHNESS_UUID,
                        "UniverseEndorsement Armor Toughness", 1.0, AttributeModifier.Operation.MULTIPLY_BASE));
            }
        }
    }

    @Override
    public void removeAttributes(SlotContext slotContext) {
        var attributes = slotContext.entity().getAttributes();
        if(attributes.hasAttribute(Attributes.MOVEMENT_SPEED)){
            var modifier = attributes.getInstance(Attributes.MOVEMENT_SPEED);
            if(modifier != null){
                modifier.removeModifier(MOVEMENT_SPEED_UUID);
            }
        }
        if(attributes.hasAttribute(Attributes.ATTACK_SPEED)){
            var modifier = attributes.getInstance(Attributes.ATTACK_SPEED);
            if(modifier != null){
                modifier.removeModifier(ATTACK_SPEED_UUID);
            }
        }
        if(attributes.hasAttribute(Attributes.MAX_HEALTH)){
            var modifier = attributes.getInstance(Attributes.MAX_HEALTH);
            if(modifier != null){
                modifier.removeModifier(MAX_HEALTH_UUID);
            }
        }
        if (attributes.hasAttribute(Attributes.ARMOR)){
            var modifier = attributes.getInstance(Attributes.ARMOR);
            if (modifier != null) {
                modifier.removeModifier(ARMOR_UUID);
            }
        }
        if(attributes.hasAttribute(Attributes.ARMOR_TOUGHNESS)){
            var modifier = attributes.getInstance(Attributes.ARMOR_TOUGHNESS);
            if(modifier != null){
                modifier.removeModifier(ARMOR_TOUGHNESS_UUID);
            }
        }
    }

    @Override
    public void appendHoverText(ItemStack pStack, @Nullable Level pLevel, List<Component> pTooltipComponents, TooltipFlag pIsAdvanced) {
        pTooltipComponents.add(Component.literal(""));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.common").withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.uni01").withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.uni02").withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.uni03").withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.uni04").withStyle(ChatFormatting.GRAY));
        pTooltipComponents.add(Component.translatable("item.planetary_artifacts.uni05").withStyle(ChatFormatting.GRAY));
    }
}
