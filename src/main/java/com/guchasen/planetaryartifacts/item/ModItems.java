package com.guchasen.planetaryartifacts.item;

import com.guchasen.planetaryartifacts.item.partifacts.*;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import com.guchasen.planetaryartifacts.PlanetaryArtifacts;
import net.minecraft.world.item.Rarity;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, PlanetaryArtifacts.MOD_ID);
    /*
        public static final RegistryObject<Item> NIGHT_VISION_GEM = ITEMS.register("night_vision_gem",
            () -> new NightVisionGemItem(new Item.Properties().stacksTo(1).rarity(Rarity.RARE)));
     */
    public static final RegistryObject<Item> VENUS_PROOF = ITEMS.register("venus_proof", 
        () -> new VenusProofItem(new Item.Properties().rarity(Rarity.RARE),"item.venus_proof.des1"));
    public static final RegistryObject<Item> SIMPLE_EARTH_NECKLACE = ITEMS.register("simple_earth_necklace",
        () -> new SimpleEarthNecklace(new Item.Properties().rarity(Rarity.UNCOMMON),"item.simple_earth_necklace.des1"));
    public static final RegistryObject<Item> MoonNecklace = ITEMS.register("moon_necklace",
        () -> new MoonNecklace(new Item.Properties().rarity(Rarity.UNCOMMON),"item.moon_necklace.des1"));
    public static final RegistryObject<Item> MarsCloak = ITEMS.register("mars_cloak",
        () -> new MarsCloak(new Item.Properties().rarity(Rarity.UNCOMMON),"item.mars_cloak.des1"));
    public static final RegistryObject<Item> MercuryCloak = ITEMS.register("mercury_cloak",
        () -> new MercuryCloak(new Item.Properties().rarity(Rarity.RARE),"item.mercury_cloak.des1"));
    public static final RegistryObject<Item> MoonEndorsement = ITEMS.register("moon_endorsement",
        () -> new MoonEndorsement(new Item.Properties().rarity(Rarity.RARE),"item.moon_endorsement.des1"));
    public static final RegistryObject<Item> EarthEndorsement = ITEMS.register("earth_endorsement",
        () -> new EarthEndorsement(new Item.Properties().rarity(Rarity.RARE),"item.earth_endorsement.des1"));
    public static final RegistryObject<Item> UNIVERSE_ENDORSEMENT = ITEMS.register("universe_endorsement",
        () -> new UniverseEndorsement(new Item.Properties().rarity(Rarity.EPIC)));
}
