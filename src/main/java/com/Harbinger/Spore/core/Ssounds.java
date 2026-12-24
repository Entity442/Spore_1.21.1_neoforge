package com.Harbinger.Spore.core;

import com.Harbinger.Spore.Spore;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.JukeboxSong;
import net.minecraft.world.item.JukeboxSongs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;
import java.util.function.Supplier;

public class Ssounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, Spore.MODID);
    public static void register(IEventBus eventBus) {SOUNDS.register(eventBus);}
    private static List<SoundEvent> defaultPlaylistCache;
    private static List<SoundEvent> postPlaylistCache;
    private static List<SoundEvent> postMatriarchPlaylistCache;
    public static final DeferredRegister<JukeboxSong> SONGS =
            DeferredRegister.create(Registries.JUKEBOX_SONG, Spore.MODID);
    public static void registerSong(IEventBus eventBus) {SONGS.register(eventBus);}

    private static Holder<SoundEvent> soundRegistry(String id) {
        return SOUNDS.register(id, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Spore.MODID, id)));
    }
    ///The sound events
    public static final Holder<SoundEvent> CORRUPTED_RECORD = soundRegistry("corrupted_record");

    public static final Holder<SoundEvent> FORGOTTEN_PATIENT = soundRegistry("forgotten_patient");

    public static final Holder<SoundEvent> FORSAKEN_FUTURE = soundRegistry("forsaken_future");
    ///SongRegistry
    public static final Supplier<JukeboxSong> CORRUPTED_RECORD_SONG =
            SONGS.register("corrupted_record", () -> new JukeboxSong(CORRUPTED_RECORD,
                    Component.translatable("item.spore.corrupted_record.desc"),
                    1680, 1));
    public static final Supplier<JukeboxSong> FORGOTTEN_PATIENT_SONG =
            SONGS.register("forgotten_record", () -> new JukeboxSong(
                    FORGOTTEN_PATIENT,
                    Component.translatable("item.spore.forgotten_record.desc"),
                    1100, 1));
    public static final Supplier<JukeboxSong> FORSAKEN_FUTURE_SONG =
            SONGS.register("forsaken_record", () -> new JukeboxSong(
                    FORSAKEN_FUTURE,
                    Component.translatable("item.spore.forsaken_record.desc"),
                    1200, 1));

    ///SongKeys
    public static final ResourceKey<JukeboxSong> CORRUPTED_RECORD_SONG_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            ResourceLocation.fromNamespaceAndPath(Spore.MODID, "corrupted_record"));

    public static final ResourceKey<JukeboxSong> FORGOTTEN_PATIENT_SONG_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            ResourceLocation.fromNamespaceAndPath(Spore.MODID, "forgotten_record"));

    public static final ResourceKey<JukeboxSong> FORSAKEN_FUTURE_SONG_KEY = ResourceKey.create(Registries.JUKEBOX_SONG,
            ResourceLocation.fromNamespaceAndPath(Spore.MODID, "forsaken_record"));
    ///Hate this fuck you mojang
    public static final Holder<SoundEvent> NUKE = soundRegistry("nuke");

    public static final Holder<SoundEvent> AREA_AMBIENT = soundRegistry("spore_area_ambient");

    public static final Holder<SoundEvent> REBIRTH = soundRegistry("rebirth");

    public static final Holder<SoundEvent> INF_DAMAGE = soundRegistry("inf_damage");

    public static final Holder<SoundEvent> INF_GROWL = soundRegistry("inf_growl");

    public static final Holder<SoundEvent> HOWLER_GROWL = soundRegistry("howler_growl");

    public static final Holder<SoundEvent> INF_VILLAGER_DAMAGE = soundRegistry("inf_villager_damage");

    public static final Holder<SoundEvent> INF_VILLAGER_GROWL = soundRegistry("inf_villager_growl");

    public static final Holder<SoundEvent> INF_VILLAGER_DEATH = soundRegistry("inf_villager_death");

    public static final Holder<SoundEvent> INF_EVOKER_DAMAGE = soundRegistry("inf_evoker_damage");

    public static final Holder<SoundEvent> INF_EVOKER_GROWL = soundRegistry("inf_evoker_growl");

    public static final Holder<SoundEvent> INF_EVOKER_DEATH = soundRegistry("inf_evoker_death");

    public static final Holder<SoundEvent> BRAIOMIL_ATTACK = soundRegistry("braiomil_attack");

    public static final Holder<SoundEvent> SIEGER_AMBIENT = soundRegistry("sieger_ambient");

    public static final Holder<SoundEvent> SIEGER_BITE = soundRegistry("sieger_bite");

    public static final Holder<SoundEvent> GAZEN_AMBIENT = soundRegistry("gazen_ambient");

    public static final Holder<SoundEvent> HINDEN_AMBIENT = soundRegistry("hinden_ambient");

    public static final Holder<SoundEvent> BRAUREI_AMBIENT = soundRegistry("braurei_ambient");

    public static final Holder<SoundEvent> HINDEN_NUKE = soundRegistry("hinden_nuke");

    public static final Holder<SoundEvent> SONAR = soundRegistry("sonar");

    public static final Holder<SoundEvent> LANDING = soundRegistry("landing");

    public static final Holder<SoundEvent> HOWITZER_AMBIENT = soundRegistry("howitzer_ambient");

    public static final Holder<SoundEvent> FALLING_BOMB = soundRegistry("falling_bomb");

    public static final Holder<SoundEvent> SIGNAL = soundRegistry("signal");

    public static final Holder<SoundEvent> UMARMER_AMBIENT = soundRegistry("umarmer_ambient");

    public static final Holder<SoundEvent> VIGIL_AMBIENT = soundRegistry("vigil_ambient");

    public static final Holder<SoundEvent> WENDIGO_AMBIENT = soundRegistry("wendigo_ambient");

    public static final Holder<SoundEvent> WENDIGO_SCREECH = soundRegistry("wendigo_screech");

    public static final Holder<SoundEvent> WOMB_AMBIENT = soundRegistry("womb_ambient");

    public static final Holder<SoundEvent> USURPER_AMBIENT = soundRegistry("usurper_ambient");

    public static final Holder<SoundEvent> INQUISITOR_AMBIENT = soundRegistry("inquisitor_ambient");

    public static final Holder<SoundEvent> BROT_AMBIENT = soundRegistry("brot_ambient");

    public static final Holder<SoundEvent> DELUSIONER_AMBIENT = soundRegistry("delusioner_ambient");

    public static final Holder<SoundEvent> DELUSIONER_CASTING = soundRegistry("delusioner_casting");

    public static final Holder<SoundEvent> BIOBLOB = soundRegistry("bioblob");

    public static final Holder<SoundEvent> SPIT = soundRegistry("spit");

    public static final Holder<SoundEvent> MADNESS = soundRegistry("madness");

    public static final Holder<SoundEvent> LIMB_SLASH = soundRegistry("limb_slash");

    public static final Holder<SoundEvent> PROTO_AMBIENT = soundRegistry("proto_ambient");

    public static final Holder<SoundEvent> FUNGAL_BURST = soundRegistry("fungal_burst");

    public static final Holder<SoundEvent> FUNGAL_BOOM = soundRegistry("fungal_boom");

    public static final Holder<SoundEvent> HEART_BEAT = soundRegistry("heart_beat");

    public static final Holder<SoundEvent> PUFF = soundRegistry("puff");

    public static final Holder<SoundEvent> PRINTING = soundRegistry("printing");

    public static final Holder<SoundEvent> GAST_AMBIENT = soundRegistry("gast_ambient");

    public static final Holder<SoundEvent> SAW_SOUND = soundRegistry("saw_sound");

    public static final Holder<SoundEvent> ENGINE = soundRegistry("engine");

    public static final Holder<SoundEvent> SPECTER_AMBIENT = soundRegistry("specter_ambient");

    public static final Holder<SoundEvent> CONSTRUCT_AMBIENT = soundRegistry("construct_ambient");

    public static final Holder<SoundEvent> SCAVENGER_SCREECH = soundRegistry("scavenger_screech");

    public static final Holder<SoundEvent> BROKEN_SCREAMS = soundRegistry("broken_screams");

    public static final Holder<SoundEvent> HYPER_EVOLVE = soundRegistry("hyper_evolve");

    public static final Holder<SoundEvent> OGRE_AMBIENT = soundRegistry("ogre_ambient");

    public static final Holder<SoundEvent> CALAMITY_SPAWN = soundRegistry("calamity_spawn");

    public static final Holder<SoundEvent> CALAMITY_INCOMING = soundRegistry("calamity_incoming");

    public static final Holder<SoundEvent> SURGERY = soundRegistry("surgery");

    public static final Holder<SoundEvent> EVOLVE_HURT = soundRegistry("evolve_hurt");

    public static final Holder<SoundEvent> HEVOKER_AMBIENT = soundRegistry("hevoker_ambient");

    public static final Holder<SoundEvent> HINDICATOR_AMBIENT = soundRegistry("hindicator_ambient");

    public static final Holder<SoundEvent> INFECTED_WEAPON_THROW = soundRegistry("infected_weapon_throw");

    public static final Holder<SoundEvent> INFECTED_WEAPON_HIT_ENTITY = soundRegistry("infected_weapon_hit_entity");

    public static final Holder<SoundEvent> INFECTED_WEAPON_HIT_BLOCK = soundRegistry("infected_weapon_hit_block");

    public static final Holder<SoundEvent> CDU_INSERT = soundRegistry("cdu_insert");

    public static final Holder<SoundEvent> CDU_AMBIENT = soundRegistry("cdu_ambient");

    public static final Holder<SoundEvent> CLEAVER_SPIN = soundRegistry("cleaver_spin");

    public static final Holder<SoundEvent> INFECTED_PICKAXE = soundRegistry("infected_pickaxe");

    public static final Holder<SoundEvent> REAVER_REAVE = soundRegistry("reaver_reave");

    public static final Holder<SoundEvent> SABER_LEAP = soundRegistry("saber_leap");

    public static final Holder<SoundEvent> SCANNER_ITEM = soundRegistry("scanner_item");

    public static final Holder<SoundEvent> SCANNER_EMPTY = soundRegistry("scanner_empty");

    public static final Holder<SoundEvent> SCANNER_MOB = soundRegistry("scanner_mob");

    public static final Holder<SoundEvent> VIGIL_EYE_USE = soundRegistry("vigil_eye_use");

    public static final Holder<SoundEvent> SYRINGE_SUCK = soundRegistry("syringe_suck");

    public static final Holder<SoundEvent> SYRINGE_INJECT = soundRegistry("syringe_inject");

    public static final Holder<SoundEvent> PCI_INJECT = soundRegistry("pci_inject");

    public static final Holder<SoundEvent> REAGENT = soundRegistry("reagent");

    public static final Holder<SoundEvent> INFECTED_GEAR_BREAK = soundRegistry("infected_gear_break");

    public static final Holder<SoundEvent> INFECTED_GEAR_EQUIP = soundRegistry("infected_gear_equip");

    public static final Holder<SoundEvent> SHIELD_BASH = soundRegistry("shield_bash");

    public static final Holder<SoundEvent> TUMOROID_EXPLOSION = soundRegistry("tumoroid_explosion");

    public static final Holder<SoundEvent> INF_VILLAGER_AMBIENT = soundRegistry("villager_ambient");

    public static final Holder<SoundEvent> INF_PILLAGER_AMBIENT = soundRegistry("pillager_ambient");

    public static final Holder<SoundEvent> ADVENTURER_AMBIENT = soundRegistry("adventurer_ambient");

    public static final Holder<SoundEvent> TRADER_AMBIENT = soundRegistry("trader_ambient");

    public static final Holder<SoundEvent> WITCH_AMBIENT = soundRegistry("witch_ambient");

    public static final Holder<SoundEvent> DROWNED_AMBIENT = soundRegistry("drowned_ambient");

    public static final Holder<SoundEvent> HUSK_AMBIENT = soundRegistry("husk_ambient");

    public static final Holder<SoundEvent> VINDICATOR_AMBIENT = soundRegistry("vindicator_ambient");

    public static final Holder<SoundEvent> SCAMPER_AMBIENT = soundRegistry("scamper_ambient");

    public static final Holder<SoundEvent> ORGANOID_DAMAGE = soundRegistry("organoid_damage");

    public static final Holder<SoundEvent> HYPER_DAMAGE = soundRegistry("hyper_damage");

    public static final Holder<SoundEvent> CALAMITY_DAMAGE = soundRegistry("calamity_damage");

    public static final Holder<SoundEvent> INEBRIATER_INJECT = soundRegistry("inebriater_inject");

    public static final Holder<SoundEvent> LACERATOR_AMBIENT = soundRegistry("lacerator_ambient");

    public static final Holder<SoundEvent> SAUGLING_AMBIENT = soundRegistry("saugling_ambient");

    public static final Holder<SoundEvent> PLAGUED_AMBIENT = soundRegistry("plagued_ambient");

    public static final Holder<SoundEvent> SAUGLING_CHEST_AMBIENT = soundRegistry("saugling_chest_ambient");

    public static final Holder<SoundEvent> SAUGLING_JUMPSCARE = soundRegistry("saugling_jumpscare");

    public static final Holder<SoundEvent> SCIENTIST_AMBIENT = soundRegistry("scientist_ambient");

    public static final Holder<SoundEvent> SPORE_BURST = soundRegistry("spore_burst");

    public static final Holder<SoundEvent> WORM_DIGGING = soundRegistry("worm_digging");

    public static final Holder<SoundEvent> HOHL_AMBIENT = soundRegistry("hohl_ambient");

    public static final Holder<SoundEvent> CALAMITY_DEATH = soundRegistry("calamity_death");

    public static final Holder<SoundEvent> SYRINGE_RELOAD = soundRegistry("syringe_reload");

    public static final Holder<SoundEvent> SYRINGE_SPIN = soundRegistry("syringe_spin");

    public static final Holder<SoundEvent> SYRINGE_SHOOT = soundRegistry("syringe_shoot");

    public static final Holder<SoundEvent> SYRINGE_GUN_INJECT = soundRegistry("syringe_gun_inject");

    public static final Holder<SoundEvent> SCIENTIST_FUSE = soundRegistry("scientist_fuse");

    public static final Holder<SoundEvent> CHEMIST_FUSE = soundRegistry("chemist_fuse");

    public static final Holder<SoundEvent> EVOKER_SUCK = soundRegistry("evoker_suck");

    public static final Holder<SoundEvent> HEXEN_SUCK = soundRegistry("hexen_suck");

    public static final Holder<SoundEvent> HEXEN_BLOW = soundRegistry("hexen_blow");

    public static final Holder<SoundEvent> SLASHER_PULL = soundRegistry("slasher_pull");

    public static final Holder<SoundEvent> SLASHER_STAB = soundRegistry("slasher_stab");

    public static final Holder<SoundEvent> SPECTER_CLOAK = soundRegistry("specter_cloak");

    public static final Holder<SoundEvent> SPECTER_UNCLOAK = soundRegistry("specter_uncloak");

    public static final Holder<SoundEvent> VANGUARD_AMBIENT = soundRegistry("vanguard_ambient");

    public static final Holder<SoundEvent> VANGUARD_SLASH = soundRegistry("vanguard_slash");

    public static final Holder<SoundEvent> VANGUARD_SHOOT = soundRegistry("vanguard_shoot");

    public static final Holder<SoundEvent> VANGUARD_FIREWORKS = soundRegistry("vanguard_fireworks");

    public static final Holder<SoundEvent> VANGUARD_GRIEF = soundRegistry("vanguard_grief");

    public static final Holder<SoundEvent> VANGUARD_CALL = soundRegistry("vanguard_call");

    public static final Holder<SoundEvent> VANGUARD_RAID = soundRegistry("vanguard_raid");

    public static final Holder<SoundEvent> KRAKEN_GROWL = soundRegistry("kraken_growl");

    public static final Holder<SoundEvent> BAIRN = soundRegistry("bairn");

    public static final Holder<SoundEvent> STAHL_AMBIENT = soundRegistry("stahl_ambient");

    public static final Holder<SoundEvent> STAHL_KICK = soundRegistry("stahl_kick");

    public static final Holder<SoundEvent> STAHL_SLAP = soundRegistry("stahl_slap");

    public static final Holder<SoundEvent> STAHL_SLASH = soundRegistry("stahl_slash");

    public static final Holder<SoundEvent> PHAYRES_SCREECH = soundRegistry("phayres_screech");

    public static final Holder<SoundEvent> TUMOR_SPAWN = soundRegistry("tumor_spawn");

    public static final Holder<SoundEvent> TUMOR_AMBIENT = soundRegistry("tumor_ambient");

    public static final Holder<SoundEvent> GROBER_AMBIENT = soundRegistry("grober_ambient");

    public static final Holder<SoundEvent> OMNI_AMBIENT = soundRegistry("omni_ambient");

    public static final Holder<SoundEvent> ELECTRIC = soundRegistry("electric");

    public static final Holder<SoundEvent> GROBER_SLAP = soundRegistry("grober_slap");

    public static final Holder<SoundEvent> GROBER_SMASH = soundRegistry("grober_smash");

    public static final Holder<SoundEvent> GROBER_KICK = soundRegistry("grober_kick");

    public static final Holder<SoundEvent> GROBER_CHARGE = soundRegistry("grober_charge");

    public static final Holder<SoundEvent> GROBER_CHOKE = soundRegistry("grober_choke");

    public static final Holder<SoundEvent> ELECTRIC_SPARK = soundRegistry("electric_spark");

    public static final Holder<SoundEvent> ELECTRIC_DISCHARGE = soundRegistry("electric_discharge");

    public static final Holder<SoundEvent> LEVIATHAN_AMBIENT = soundRegistry("leviathan_ambient");

    public static final Holder<SoundEvent> REAPER_AMBIENT = soundRegistry("reaper_ambient");

    public static final Holder<SoundEvent> REAPER_ATTACK = soundRegistry("reaper_attack");

    public static final Holder<SoundEvent> REAPER_SPIT = soundRegistry("reaper_spit");

    public static final Holder<SoundEvent> REAPER_HARVEST = soundRegistry("reaper_harvest");

    public static final Holder<SoundEvent> REAPER_COMPOST = soundRegistry("reaper_compost");

    public static final Holder<SoundEvent> BIOGUN_NO_AMMO = soundRegistry("biogun_out_of_ammo");

    public static final Holder<SoundEvent> MISTMAKER_BITE = soundRegistry("mistmaker_bite");

    public static final Holder<SoundEvent> MISTMAKER_BULLET_BLOCK = soundRegistry("mistmaker_bullet_block");

    public static final Holder<SoundEvent> MISTMAKER_BULLET_ENTITY = soundRegistry("mistmaker_bullet_entity");

    public static final Holder<SoundEvent> MISTMAKER_DEPLOY = soundRegistry("mistmaker_deploy");

    public static final Holder<SoundEvent> MISTMAKER_RETRACT = soundRegistry("mistmaker_retract");

    public static final Holder<SoundEvent> MISTMAKER_SHOT = soundRegistry("mistmaker_shot");

    public static final Holder<SoundEvent> BILE_BLASTER_SHOT = soundRegistry("bile_blaster_shot");

    public static final Holder<SoundEvent> BILE_BLASTER_BULLET_BLOCK = soundRegistry("bile_blaster_bullet_block");

    public static final Holder<SoundEvent> BILE_BLASTER_BULLET_ENTITY = soundRegistry("bile_blaster_bullet_entity");

    public static final Holder<SoundEvent> ASSASSIN_SHOT = soundRegistry("assassin_shot");

    public static final Holder<SoundEvent> ASSASSIN_BULLET_BLOCK = soundRegistry("assassin_bullet_block");

    public static final Holder<SoundEvent> ASSASSIN_BULLET_ENTITY = soundRegistry("assassin_bullet_entity");

    public static final Holder<SoundEvent> BIOGUN_RELOAD = soundRegistry("biogun_reload");

    public static final Holder<SoundEvent> BIOGUN_HIT_PLAYER = soundRegistry("biogun_hit_player");

    public static final Holder<SoundEvent> GORGON_SPEW = soundRegistry("gorgon_spew");

    public static final Holder<SoundEvent> VERFALL_AMBIENT = soundRegistry("verfall_ambient");

    public static final Holder<SoundEvent> VERFALL_TAR_HEAD_AMBIENT = soundRegistry("verfall_tar_head_ambient");

    public static final Holder<SoundEvent> VERFALL_SONIC_HEAD_AMBIENT = soundRegistry("verfall_sonic_head_ambient");

    public static final Holder<SoundEvent> VERFALL_FLAP = soundRegistry("verfall_flap");

    public static final Holder<SoundEvent> VERFALL_ELECTRICITY_ATTACK = soundRegistry("verfall_electricity_attack");

    public static final Holder<SoundEvent> VERFALL_TAR_ATTACK = soundRegistry("verfall_tar_attack");

    public static final Holder<SoundEvent> VERFALL_SPECIAL_ATTACK = soundRegistry("verfall_special_attack");

    public static final Holder<SoundEvent> VERFALL_NECK_REGROW = soundRegistry("verfall_neck_regrow");

    public static final Holder<SoundEvent> VERFALL_HEAD_REGROW = soundRegistry("verfall_head_regrow");

    public static final Holder<SoundEvent> VERFALL_ATTACK = soundRegistry("verfall_attack");

    public static final Holder<SoundEvent> FIRE_EXPLOSION = soundRegistry("fire_explosion");

    public static final Holder<SoundEvent> SPITTER_SPIT = soundRegistry("spitter_spit");

    public static final Holder<SoundEvent> SPITTER_VOMIT = soundRegistry("spitter_vomit");

    public static final Holder<SoundEvent> HOLLEN_AMBIENT = soundRegistry("hollen_ambient");

    public static final Holder<SoundEvent> HOLLEN_SPIT = soundRegistry("hollen_spit");

    public static final Holder<SoundEvent> HOLLEN_STAB = soundRegistry("hollen_stab");

    public static final Holder<SoundEvent> TERRORISER_SHOT = soundRegistry("terroriser_shot");

    public static final Holder<SoundEvent> TERRORISER_PROJECTILE = soundRegistry("terroriser_projectile");

    public static final Holder<SoundEvent> CHARGER_AMBIENT = soundRegistry("charger_ambient");

    public static final Holder<SoundEvent> CHARGER_EARS = soundRegistry("charger_ears");

    public static final Holder<SoundEvent> CHARGER_ECO = soundRegistry("charger_eco");

    public static final Holder<SoundEvent> UBER_AMBIENT = soundRegistry("uber_ambient");

    public static final Holder<SoundEvent> MATRIARCH_AMBIENT = soundRegistry("matriarch_ambient");

    public static final Holder<SoundEvent> MATRIARCH_OPENING = soundRegistry("matriarch_opening");

    public static final Holder<SoundEvent> MATRIARCH_GRAB = soundRegistry("matriarch_grab");

    public static final Holder<SoundEvent> MATRIARCH_ROAR = soundRegistry("matriarch_roar");

    public static final Holder<SoundEvent> MATRIARCH_RETRACT = soundRegistry("matriarch_retract");

    public static final Holder<SoundEvent> MATRIARCH_TELEGRAPH_RANGED = soundRegistry("matriarch_telegraph_ranged");

    public static final Holder<SoundEvent> MATRIARCH_TELEGRAPH_MELEE = soundRegistry("matriarch_telegraph_melee");

    public static final Holder<SoundEvent> MATRIARCH_SWIPE = soundRegistry("matriarch_swipe");

    public static final Holder<SoundEvent> MATRIARCH_IMPACT = soundRegistry("matriarch_impact");

    public static final Holder<SoundEvent> MATRIARCH_COOLING_TENTACLES = soundRegistry("matriarch_cooling_tentacles");

    public static final Holder<SoundEvent> MATRIARCH_DEATH_START = soundRegistry("matriarch_death_start");

    public static final Holder<SoundEvent> MATRIARCH_DEATH_FINAL = soundRegistry("matriarch_death_final");

    public static final Holder<SoundEvent> CRADLE_AMBIENT = soundRegistry("cradle_ambient");

    public static final Holder<SoundEvent> PTERA_AMBIENT = soundRegistry("ptera_ambient");

    public static final Holder<SoundEvent> PTERA_SHOT = soundRegistry("ptera_shot");

    public static final Holder<SoundEvent> BERSERKER_AMBIENT = soundRegistry("berserker_ambient");

    public static final Holder<SoundEvent> BERSERKER_HIT = soundRegistry("berserker_hit");

    public static final Holder<SoundEvent> BERSERKER_ECHOLOCATION = soundRegistry("berserker_echolocation");

    public static final Holder<SoundEvent> BERSERKER_EARS = soundRegistry("berserker_ears");

    public static final Holder<SoundEvent> WORKER_AMBIENT = soundRegistry("worker_ambient");

    public static final Holder<SoundEvent> FUNGOID_HURT = soundRegistry("fungoid_hurt");

    public static final Holder<SoundEvent> TGP_ACTIVE = soundRegistry("tgp_active");
    ///SONGS///

    public static final Holder<SoundEvent> BANE_OF_SETTLEMENT = soundRegistry("bane_of_settlement");
    public static final Holder<SoundEvent> BICENTENNIAL = soundRegistry("bicentennial");
    public static final Holder<SoundEvent> BROKEN_REFLECTION = soundRegistry("broken_reflection");
    public static final Holder<SoundEvent> CYCLE_OF_EVOLUTION = soundRegistry("cycle_of_evolution");
    public static final Holder<SoundEvent> DECAY = soundRegistry("decay");
    public static final Holder<SoundEvent> DESOLATION = soundRegistry("desolation");
    public static final Holder<SoundEvent> ENDLESS_FEAST = soundRegistry("endless_feast");
    public static final Holder<SoundEvent> FALL_OF_MAN = soundRegistry("fall_of_man");
    public static final Holder<SoundEvent> INSOLENCE = soundRegistry("insolence");
    public static final Holder<SoundEvent> INSOLENCE_INTRO = soundRegistry("insolence_intro");
    public static final Holder<SoundEvent> MANMADE_HORRORS = soundRegistry("manmade_horrors");
    public static final Holder<SoundEvent> MENTAL_MUTILATION = soundRegistry("mental_mutilation");
    public static final Holder<SoundEvent> MYCONAUT = soundRegistry("myconaut");
    public static final Holder<SoundEvent> MYCONOCLAST = soundRegistry("myconoclast");
    public static final Holder<SoundEvent> MYCOPHOBIA = soundRegistry("mycophobia");
    public static final Holder<SoundEvent> NATURAL_OCCURANCE = soundRegistry("natural_occurance");
    public static final Holder<SoundEvent> NEUROGENESIS = soundRegistry("neurogenesis");
    public static final Holder<SoundEvent> NOURISHMENT = soundRegistry("nourishment");
    public static final Holder<SoundEvent> ONCE_HERE = soundRegistry("once_here");
    public static final Holder<SoundEvent> PROJECT_REGENESIS = soundRegistry("project_regenesis");
    public static final Holder<SoundEvent> PROTOTYPE = soundRegistry("prototype");
    public static final Holder<SoundEvent> RECLAIMATION = soundRegistry("reclaimation");
    public static final Holder<SoundEvent> REPURPOSED = soundRegistry("repurposed");
    public static final Holder<SoundEvent> RESTLESS_REACH = soundRegistry("restless_reach");
    public static final Holder<SoundEvent> ROADS_ONCE_TRAVELLED = soundRegistry("roads_once_travelled");
    public static final Holder<SoundEvent> ROT = soundRegistry("rot");
    public static final Holder<SoundEvent> SLEEPLESS_DREAMING = soundRegistry("sleepless_dreaming");
    public static final Holder<SoundEvent> SOMETHING_ONCE_GREAT = soundRegistry("something_once_great");
    public static final Holder<SoundEvent> SPORE_BURST_SONG = soundRegistry("spore_burst_song");
    public static final Holder<SoundEvent> START_ANEW = soundRegistry("start_anew");
    public static final Holder<SoundEvent> SYNAPTIC_RELAPSE = soundRegistry("synaptic_relapse");
    public static final Holder<SoundEvent> THE_SOIL_TALKS = soundRegistry("the_soil_talks");
    public static final Holder<SoundEvent> THEY_AWAKEN = soundRegistry("they_awaken");
    public static final Holder<SoundEvent> THEY_GROW_BELOW = soundRegistry("they_grow_below");
    public static final Holder<SoundEvent> THEY_LISTEN = soundRegistry("they_listen");
    public static final Holder<SoundEvent> VIRULENT_VIGIL = soundRegistry("virulent_vigil");
    public static final Holder<SoundEvent> WHISPERS = soundRegistry("whispers");
    public static final Holder<SoundEvent> WHAT_WE_BECOME = soundRegistry("what_we_become");
    public static final Holder<SoundEvent> BIOINTEGRATION = soundRegistry("biointegration");
    public static final Holder<SoundEvent> CALCIFIED = soundRegistry("calcified");
    public static final Holder<SoundEvent> MEMORY = soundRegistry("memory");
    public static final Holder<SoundEvent> MYCOTHERAPY = soundRegistry("mycotherapy");
    public static final Holder<SoundEvent> PERSEVERE = soundRegistry("persevere");
    public static final Holder<SoundEvent> THOSE_REMAINING = soundRegistry("those_remaining");
    public static final Holder<SoundEvent> ABSOLUTION = soundRegistry("absolution");
    public static final Holder<SoundEvent> BLACK_MOLD = soundRegistry("black_mold");
    public static final Holder<SoundEvent> BREATHING_HYPHAE = soundRegistry("breathing_hyphae");
    public static final Holder<SoundEvent> DEINDIVIDUATION = soundRegistry("deindividuation");
    public static final Holder<SoundEvent> DOMINION = soundRegistry("dominion");
    public static final Holder<SoundEvent> FINALITY = soundRegistry("finality");
    public static final Holder<SoundEvent> HEAR_HER_CALL = soundRegistry("hear_her_call");
    public static final Holder<SoundEvent> MALFORMATION = soundRegistry("malformation");
    public static final Holder<SoundEvent> MYCOPOTHEOSIS = soundRegistry("mycophotheosis");
    public static final Holder<SoundEvent> OMNIPRESENT = soundRegistry("omnipresent");
    public static final Holder<SoundEvent> REASSES = soundRegistry("reasses");
    public static final Holder<SoundEvent> SUSTAINABILITY = soundRegistry("sustainability");
    public static final Holder<SoundEvent> SYMBIOSIS = soundRegistry("symbiosis");
    public static final Holder<SoundEvent> MAKING_CLAIM = soundRegistry("making_claim");
    public static final Holder<SoundEvent> REPENT = soundRegistry("repent");
    public static final Holder<SoundEvent> TMR_INTRO = soundRegistry("tmr_intro");
    public static final Holder<SoundEvent> TMR_PHASE_1 = soundRegistry("tmr_phase_1");
    public static final Holder<SoundEvent> TMR_PHASE_2 = soundRegistry("tmr_phase_2");
    public static final Holder<SoundEvent> TMR_PHASE_3 = soundRegistry("tmr_phase_3");
    public static final Holder<SoundEvent> TMR_PART_1_LOOP = soundRegistry("tmr_part_1_loop");
    public static final Holder<SoundEvent> TMR_PART_2_LOOP = soundRegistry("tmr_part_2_loop");
    public static final Holder<SoundEvent> TMR_PART_3_LOOP = soundRegistry("tmr_part_3_loop");
    public static final Holder<SoundEvent> TMR_END_LEAD = soundRegistry("tmr_end_lead");
    public static final Holder<SoundEvent> TMR_FINAL_STAND = soundRegistry("tmr_final_stand");
    public static final Holder<SoundEvent> TMR_DEATH = soundRegistry("tmr_death");
    public static final Holder<SoundEvent> ONCE_HERE_REPRISED = soundRegistry("once_here_reprised");
    public static final Holder<SoundEvent> EMINENCE_INTRO = soundRegistry("eminence_intro");
    public static final Holder<SoundEvent> EMINENCE_LOOP = soundRegistry("eminence_loop");

    private Ssounds() {
    }
    public static List<SoundEvent> getDefaultPlaylist() {
        if (defaultPlaylistCache == null) {
            defaultPlaylistCache = List.of(
                    Ssounds.BICENTENNIAL.value(),
                    Ssounds.CYCLE_OF_EVOLUTION.value(),
                    Ssounds.DESOLATION.value(),
                    Ssounds.FALL_OF_MAN.value(),
                    Ssounds.MANMADE_HORRORS.value(),
                    Ssounds.MYCONOCLAST.value(),
                    Ssounds.NOURISHMENT.value(),
                    Ssounds.PROJECT_REGENESIS.value(),
                    Ssounds.RECLAIMATION.value(),
                    Ssounds.RESTLESS_REACH.value(),
                    Ssounds.ROADS_ONCE_TRAVELLED.value(),
                    Ssounds.SLEEPLESS_DREAMING.value(),
                    Ssounds.START_ANEW.value(),
                    Ssounds.THE_SOIL_TALKS.value(),
                    Ssounds.THEY_AWAKEN.value(),
                    Ssounds.THEY_GROW_BELOW.value(),
                    PERSEVERE.value(),
                    THOSE_REMAINING.value()
            );
        }
        return defaultPlaylistCache;
    }

    public static List<SoundEvent> getPostPlaylist() {
        if (postPlaylistCache == null) {
            postPlaylistCache = List.of(
                    Ssounds.BROKEN_REFLECTION.value(),
                    Ssounds.DECAY.value(),
                    Ssounds.ENDLESS_FEAST.value(),
                    Ssounds.MYCONAUT.value(),
                    Ssounds.NATURAL_OCCURANCE.value(),
                    Ssounds.NEUROGENESIS.value(),
                    Ssounds.PROTOTYPE.value(),
                    Ssounds.REPURPOSED.value(),
                    Ssounds.ROT.value(),
                    Ssounds.SPORE_BURST_SONG.value(),
                    Ssounds.SYNAPTIC_RELAPSE.value(),
                    Ssounds.THEY_LISTEN.value(),
                    Ssounds.WHAT_WE_BECOME.value(),
                    Ssounds.WHISPERS.value(),
                    Ssounds.BIOINTEGRATION.value(),
                    Ssounds.CALCIFIED.value(),
                    Ssounds.MEMORY.value(),
                    Ssounds.MYCOTHERAPY.value(),
                    Ssounds.MENTAL_MUTILATION.value()
            );
        }
        return postPlaylistCache;
    }
    public static List<SoundEvent> getMatriarchPostPlaylist() {
        if (postMatriarchPlaylistCache == null) {
            postMatriarchPlaylistCache = List.of(
                    Ssounds.ABSOLUTION.value(),
                    Ssounds.BLACK_MOLD.value(),
                    Ssounds.BREATHING_HYPHAE.value(),
                    Ssounds.DEINDIVIDUATION.value(),
                    Ssounds.DOMINION.value(),
                    Ssounds.FINALITY.value(),
                    Ssounds.HEAR_HER_CALL.value(),
                    Ssounds.MALFORMATION.value(),
                    Ssounds.MYCOPOTHEOSIS.value(),
                    Ssounds.OMNIPRESENT.value(),
                    Ssounds.REASSES.value(),
                    Ssounds.SUSTAINABILITY.value(),
                    Ssounds.SYMBIOSIS.value()
            );
        }
        return postMatriarchPlaylistCache;
    }
}
