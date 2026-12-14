// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pet;

import io.github.programmiererefz.codegschpaenli.pixel.PixelSheet;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * A species of pet and its colour variants.
 *
 * <ul>
 *   <li>Pixel-art species are hand-made sprite sheets in {@link io.github.programmiererefz.codegschpaenli.pixel}.</li>
 *   <li>Custom species are pixel-art sprite sheets the user imported from text files (see
 *       {@link io.github.programmiererefz.codegschpaenli.custom.CustomPets}); they exist only at runtime, so this is a
 *       class with constants for the built-in species rather than an enum.</li>
 * </ul>
 *
 * Species are compared by identity. {@link #name()} is the stable id that is stored in the settings.
 */
public final class PetKind {
    // Hand-made sprite sheets in io.github.programmiererefz.codegschpaenli.pixel
    public static final PetKind PIXEL_CAT = new PetKind("PIXEL_CAT", "Cat", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.catPalettes());
    public static final PetKind PIXEL_DOG = new PetKind("PIXEL_DOG", "Dog", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.dogPalettes());
    public static final PetKind PIXEL_DUCK = new PetKind("PIXEL_DUCK", "Duck", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.duckPalettes());
    public static final PetKind PIXEL_FROG = new PetKind("PIXEL_FROG", "Frog", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.frogPalettes());
    public static final PetKind PIXEL_HEDGEHOG = new PetKind("PIXEL_HEDGEHOG", "Hedgehog", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.hedgehogPalettes());
    public static final PetKind PIXEL_PENGUIN = new PetKind("PIXEL_PENGUIN", "Penguin", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.penguinPalettes());
    public static final PetKind PIXEL_MOUSE = new PetKind("PIXEL_MOUSE", "Mouse", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.mousePalettes());
    public static final PetKind PIXEL_TURTLE = new PetKind("PIXEL_TURTLE", "Turtle", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.turtlePalettes());
    public static final PetKind PIXEL_OWL = new PetKind("PIXEL_OWL", "Owl", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.owlPalettes());
    public static final PetKind PIXEL_SQUIRREL = new PetKind("PIXEL_SQUIRREL", "Squirrel", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.squirrelPalettes());
    public static final PetKind PIXEL_LADYBUG = new PetKind("PIXEL_LADYBUG", "Ladybug", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.ladybugPalettes());
    public static final PetKind PIXEL_SEAL = new PetKind("PIXEL_SEAL", "Seal", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.sealPalettes());
    public static final PetKind PIXEL_CHICKEN = new PetKind("PIXEL_CHICKEN", "Chicken", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.chickenPalettes());
    public static final PetKind PIXEL_AXOLOTL = new PetKind("PIXEL_AXOLOTL", "Axolotl", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.axolotlPalettes());
    public static final PetKind PIXEL_PARROT = new PetKind("PIXEL_PARROT", "Parrot", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.parrotPalettes());
    public static final PetKind PIXEL_COCKATOO = new PetKind("PIXEL_COCKATOO", "Cockatoo", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.cockatooPalettes());
    public static final PetKind PIXEL_BEE = new PetKind("PIXEL_BEE", "Bee", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.beePalettes());
    public static final PetKind PIXEL_CRAB = new PetKind("PIXEL_CRAB", "Crab", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.crabPalettes());
    public static final PetKind PIXEL_SNAIL = new PetKind("PIXEL_SNAIL", "Snail", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.snailPalettes());
    public static final PetKind PIXEL_BAT = new PetKind("PIXEL_BAT", "Bat", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.batPalettes());
    public static final PetKind PIXEL_OCELOT = new PetKind("PIXEL_OCELOT", "Ocelot", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.ocelotPalettes());
    public static final PetKind PIXEL_OTTER = new PetKind("PIXEL_OTTER", "Otter", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.otterPalettes());
    public static final PetKind PIXEL_FOX = new PetKind("PIXEL_FOX", "Fox", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.foxPalettes());
    public static final PetKind PIXEL_BUNNY = new PetKind("PIXEL_BUNNY", "Bunny", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.bunnyPalettes());
    public static final PetKind PIXEL_RED_PANDA = new PetKind("PIXEL_RED_PANDA", "Red panda", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.redPandaPalettes());
    public static final PetKind PIXEL_SLOTH = new PetKind("PIXEL_SLOTH", "Sloth", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.slothPalettes());
    public static final PetKind PIXEL_FLAMINGO = new PetKind("PIXEL_FLAMINGO", "Flamingo", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.flamingoPalettes());
    public static final PetKind PIXEL_GOAT = new PetKind("PIXEL_GOAT", "Goat", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.goatPalettes());
    public static final PetKind PIXEL_COW = new PetKind("PIXEL_COW", "Cow", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.cowPalettes());
    public static final PetKind PIXEL_PONY = new PetKind("PIXEL_PONY", "Pony", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.ponyPalettes());
    public static final PetKind PIXEL_FAWN = new PetKind("PIXEL_FAWN", "Fawn", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.fawnPalettes());
    public static final PetKind PIXEL_HIPPO = new PetKind("PIXEL_HIPPO", "Hippo", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.hippoPalettes());
    public static final PetKind PIXEL_ELEPHANT = new PetKind("PIXEL_ELEPHANT", "Elephant", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.elephantPalettes());
    public static final PetKind PIXEL_KANGAROO = new PetKind("PIXEL_KANGAROO", "Kangaroo", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.kangarooPalettes());
    public static final PetKind PIXEL_PLATYPUS = new PetKind("PIXEL_PLATYPUS", "Platypus", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.platypusPalettes());
    public static final PetKind PIXEL_CHAMELEON = new PetKind("PIXEL_CHAMELEON", "Chameleon", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.chameleonPalettes());
    public static final PetKind PIXEL_PUFFIN = new PetKind("PIXEL_PUFFIN", "Puffin", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.puffinPalettes());
    public static final PetKind PIXEL_TOUCAN = new PetKind("PIXEL_TOUCAN", "Toucan", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.toucanPalettes());
    public static final PetKind PIXEL_MEERKAT = new PetKind("PIXEL_MEERKAT", "Meerkat", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.meerkatPalettes());
    public static final PetKind PIXEL_KOALA = new PetKind("PIXEL_KOALA", "Koala", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.koalaPalettes());
    public static final PetKind PIXEL_ARMADILLO = new PetKind("PIXEL_ARMADILLO", "Armadillo", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.armadilloPalettes());
    public static final PetKind PIXEL_BEAVER = new PetKind("PIXEL_BEAVER", "Beaver", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.beaverPalettes());
    public static final PetKind PIXEL_POLAR_BEAR = new PetKind("PIXEL_POLAR_BEAR", "Polar bear", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.polarBearPalettes());
    public static final PetKind PIXEL_OCTOPUS = new PetKind("PIXEL_OCTOPUS", "Octopus", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.octopusPalettes());
    public static final PetKind PIXEL_CATERPILLAR = new PetKind("PIXEL_CATERPILLAR", "Caterpillar", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.caterpillarPalettes());
    public static final PetKind PIXEL_ALPACA = new PetKind("PIXEL_ALPACA", "Alpaca", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.alpacaPalettes());
    public static final PetKind PIXEL_WOLF = new PetKind("PIXEL_WOLF", "Wolf", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.wolfPalettes());
    public static final PetKind PIXEL_LEMUR = new PetKind("PIXEL_LEMUR", "Lemur", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.lemurPalettes());
    public static final PetKind PIXEL_MOLE = new PetKind("PIXEL_MOLE", "Mole", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.molePalettes());
    public static final PetKind PIXEL_DRAGON = new PetKind("PIXEL_DRAGON", "Dragon", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.dragonPalettes());
    public static final PetKind PIXEL_BADGER = new PetKind("PIXEL_BADGER", "Badger", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.badgerPalettes());
    public static final PetKind PIXEL_PANDA = new PetKind("PIXEL_PANDA", "Panda", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.pandaPalettes());
    public static final PetKind PIXEL_RACCOON = new PetKind("PIXEL_RACCOON", "Raccoon", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.raccoonPalettes());
    public static final PetKind PIXEL_TIGER = new PetKind("PIXEL_TIGER", "Tiger", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.tigerPalettes());
    public static final PetKind PIXEL_GIRAFFE = new PetKind("PIXEL_GIRAFFE", "Giraffe", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.giraffePalettes());
    public static final PetKind PIXEL_SKUNK = new PetKind("PIXEL_SKUNK", "Skunk", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.skunkPalettes());
    public static final PetKind PIXEL_PEACOCK = new PetKind("PIXEL_PEACOCK", "Peacock", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.peacockPalettes());
    public static final PetKind PIXEL_GECKO = new PetKind("PIXEL_GECKO", "Gecko", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.geckoPalettes());
    public static final PetKind PIXEL_GUINEA_PIG = new PetKind("PIXEL_GUINEA_PIG", "Guinea pig", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.guineaPigPalettes());
    public static final PetKind PIXEL_SNAKE = new PetKind("PIXEL_SNAKE", "Snake", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.snakePalettes());
    public static final PetKind PIXEL_HAMSTER = new PetKind("PIXEL_HAMSTER", "Hamster", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.hamsterPalettes());
    public static final PetKind PIXEL_LION = new PetKind("PIXEL_LION", "Lion", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.lionPalettes());
    public static final PetKind PIXEL_ZEBRA = new PetKind("PIXEL_ZEBRA", "Zebra", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.zebraPalettes());
    public static final PetKind PIXEL_RHINO = new PetKind("PIXEL_RHINO", "Rhino", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.rhinoPalettes());
    public static final PetKind PIXEL_CROCODILE = new PetKind("PIXEL_CROCODILE", "Crocodile", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.crocodilePalettes());
    public static final PetKind PIXEL_SWAN = new PetKind("PIXEL_SWAN", "Swan", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.swanPalettes());
    public static final PetKind PIXEL_RAVEN = new PetKind("PIXEL_RAVEN", "Raven", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.ravenPalettes());
    public static final PetKind PIXEL_MONKEY = new PetKind("PIXEL_MONKEY", "Monkey", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.monkeyPalettes());
    public static final PetKind PIXEL_WOMBAT = new PetKind("PIXEL_WOMBAT", "Wombat", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.wombatPalettes());
    public static final PetKind PIXEL_KIWI = new PetKind("PIXEL_KIWI", "Kiwi", Group.PIXEL, io.github.programmiererefz.codegschpaenli.pixel.PixelArt.kiwiPalettes());

    /** The built-in species in menu order. */
    private static final List<PetKind> BUILT_IN = List.of(
            PIXEL_CAT, PIXEL_DOG, PIXEL_DUCK, PIXEL_FROG, PIXEL_HEDGEHOG, PIXEL_PENGUIN, PIXEL_MOUSE, PIXEL_TURTLE,
            PIXEL_OWL, PIXEL_SQUIRREL, PIXEL_LADYBUG, PIXEL_SEAL, PIXEL_CHICKEN, PIXEL_AXOLOTL, PIXEL_PARROT,
            PIXEL_COCKATOO, PIXEL_BEE, PIXEL_CRAB, PIXEL_SNAIL, PIXEL_BAT, PIXEL_OCELOT, PIXEL_OTTER, PIXEL_FOX,
            PIXEL_BUNNY, PIXEL_RED_PANDA, PIXEL_SLOTH, PIXEL_FLAMINGO, PIXEL_GOAT, PIXEL_COW, PIXEL_PONY, PIXEL_FAWN,
            PIXEL_HIPPO, PIXEL_ELEPHANT, PIXEL_KANGAROO, PIXEL_PLATYPUS, PIXEL_CHAMELEON, PIXEL_PUFFIN, PIXEL_TOUCAN,
            PIXEL_MEERKAT, PIXEL_KOALA, PIXEL_ARMADILLO, PIXEL_BEAVER, PIXEL_POLAR_BEAR, PIXEL_OCTOPUS,
            PIXEL_CATERPILLAR, PIXEL_ALPACA, PIXEL_WOLF, PIXEL_LEMUR, PIXEL_MOLE, PIXEL_DRAGON, PIXEL_BADGER,
            PIXEL_PANDA, PIXEL_RACCOON, PIXEL_TIGER, PIXEL_GIRAFFE, PIXEL_SKUNK, PIXEL_PEACOCK, PIXEL_GECKO,
            PIXEL_GUINEA_PIG, PIXEL_SNAKE, PIXEL_HAMSTER, PIXEL_LION, PIXEL_ZEBRA, PIXEL_RHINO, PIXEL_CROCODILE,
            PIXEL_SWAN, PIXEL_RAVEN, PIXEL_MONKEY, PIXEL_WOMBAT, PIXEL_KIWI);

    /**
     * Where a species comes from, in the order the adopt dialog offers them: the hand-made pixel-art pets (the default)
     * and the pixel-art pets the user imported.
     */
    public enum Group {
        PIXEL("Pixel art"), CUSTOM("Custom");

        public final String label;

        Group(String label) {
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }

    /**
     * @param leg     colour of legs and paws
     * @param ear     ear colour
     * @param accent  stripes / patches / eye masks
     * @param tailTip colour of the tail tip
     */
    public record Palette(String name, Color body, Color belly, Color leg, Color ear, Color outline, Color eye,
                          Color nose, Color accent, Color tailTip) {
    }

    /** Prefix of the ids of custom species, e.g. {@code custom:pebble}. */
    public static final String CUSTOM_PREFIX = "custom:";

    /** The imported species, in the order they are offered; replaced as a whole by {@link #setCustomKinds}. */
    private static volatile List<PetKind> customKinds = List.of();

    private final String id;
    private final String displayName;
    private final Group group;
    private final List<Palette> palettes;
    /** The sprite sheet of a custom species; built-in pixel-art sheets are looked up in {@code PixelArt}. */
    private final PixelSheet customSheet;

    private PetKind(String id, String displayName, Group group, List<Palette> palettes) {
        this(id, displayName, group, palettes, null);
    }

    private PetKind(String id, String displayName, Group group, List<Palette> palettes, PixelSheet customSheet) {
        this.id = id;
        this.displayName = displayName;
        this.group = group;
        this.palettes = palettes;
        this.customSheet = customSheet;
    }

    /** A custom pixel-art species. Register it with {@link #setCustomKinds} to make it adoptable. */
    public static PetKind custom(String id, String displayName, PixelSheet sheet, List<Palette> palettes) {
        if (!id.startsWith(CUSTOM_PREFIX)) throw new IllegalArgumentException("custom ids start with " + CUSTOM_PREFIX + ": " + id);
        if (palettes.isEmpty()) throw new IllegalArgumentException("a pet needs at least one colour: " + id);
        return new PetKind(id, displayName, Group.CUSTOM, List.copyOf(palettes), sheet);
    }

    /** Replaces the imported species. Pets that already exist keep the species object they were created with. */
    public static void setCustomKinds(List<PetKind> kinds) {
        for (PetKind k : kinds) {
            if (k.group != Group.CUSTOM) throw new IllegalArgumentException("not a custom species: " + k.id);
        }
        customKinds = List.copyOf(kinds);
    }

    /** The stable id stored in the settings: the constant name of a built-in species, {@code custom:...} otherwise. */
    public String name() {
        return id;
    }

    public Group group() {
        return group;
    }

    public boolean isCustom() {
        return group == Group.CUSTOM;
    }

    /** The sprite sheet of a custom species, null for built-in species. */
    public PixelSheet customSheet() {
        return customSheet;
    }

    /** All species: the built-in ones, then the imported ones. */
    public static List<PetKind> values() {
        List<PetKind> all = new ArrayList<>(BUILT_IN);
        all.addAll(customKinds);
        return all;
    }

    public static List<PetKind> inGroup(Group g) {
        if (g == Group.CUSTOM) return customKinds;
        List<PetKind> out = new ArrayList<>();
        for (PetKind k : BUILT_IN) if (k.group == g) out.add(k);
        return out;
    }

    public String displayName() {
        return displayName;
    }

    public List<Palette> palettes() {
        return palettes;
    }

    public Palette palette(String name) {
        for (Palette p : palettes) {
            if (p.name().equalsIgnoreCase(name)) return p;
        }
        return palettes.get(0);
    }

    @Override
    public String toString() {
        return displayName;
    }

    /**
     * The species with this id (or, for built-in species, this display name). An unknown id gives the cat; so does a
     * custom species that is not (or no longer) imported, so the pet stays around and turns back into its own species
     * once the file is imported again.
     */
    public static PetKind parse(String s) {
        if (s == null) return PIXEL_CAT;
        for (PetKind k : BUILT_IN) {
            if (k.id.equalsIgnoreCase(s)) return k;
        }
        for (PetKind k : customKinds) {
            if (k.id.equalsIgnoreCase(s)) return k;
        }
        for (PetKind k : BUILT_IN) {
            if (k.displayName.equalsIgnoreCase(s)) return k;
        }
        return PIXEL_CAT;
    }
}
