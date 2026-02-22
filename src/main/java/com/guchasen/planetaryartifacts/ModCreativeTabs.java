package com.guchasen.planetaryartifacts;

import com.guchasen.planetaryartifacts.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.guchasen.planetaryartifacts.item.*;
import com.guchasen.planetaryartifacts.item.partifacts.*;
import static com.guchasen.planetaryartifacts.PlanetaryArtifacts.MOD_ID;


public class ModCreativeTabs {
    //public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, EnigmaticGems.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MOD_ID);
    public static final RegistryObject<CreativeModeTab> PLANETARY_ARTIFACTS_TAB = CREATIVE_TABS.register("planetary_artifacts_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.planetary_artifacts"))
            .icon(() -> new ItemStack(ModItems.EarthEndorsement.get()))
            .displayItems((params, output) -> {
                output.accept(ModItems.EarthEndorsement.get());
                output.accept(ModItems.MercuryCloak.get());
                output.accept(ModItems.VENUS_PROOF.get());
                output.accept(ModItems.SIMPLE_EARTH_NECKLACE.get());
                output.accept(ModItems.MoonEndorsement.get());
                output.accept(ModItems.MoonNecklace.get());
                output.accept(ModItems.MarsCloak.get());
                output.accept(ModItems.UNIVERSE_ENDORSEMENT.get());
            })
            .build()
    );
    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }

    /*
public static final RegistryObject<CreativeModeTab> ENIGMATIC_GEMS_TAB = CREATIVE_TABS.register("enigmatic_gems_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.enigmatic_gems"))
            .icon(() -> new ItemStack(ModItems.FIRE_GEM.get()))
            .displayItems((params, output) -> {
                output.accept(ModItems.STALWART_GEM.get());
                output.accept(ModItems.RED_GEM.get());
                output.accept(ModItems.FIRE_GEM.get());
                output.accept(ModItems.ANTI_POISON_GEM.get());
                output.accept(ModItems.ECHO_GEM.get());
                output.accept(ModItems.EYE_OF_PHANTOM.get());
                output.accept(ModItems.GEM_OF_CONCEALMENT.get());
                output.accept(ModItems.WATER_BREATHING_GEM.get());
                output.accept(ModItems.NIGHT_VISION_GEM.get());
            })
            .build());

    public static void register(IEventBus eventBus) {
        CREATIVE_TABS.register(eventBus);
    }



 */
}
