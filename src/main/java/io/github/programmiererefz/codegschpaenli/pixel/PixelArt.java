// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.pet.PetKind.Palette;

import java.util.List;

/** Registry of the pixel-art species: sprite sheets and colour palettes. */
public final class PixelArt {

    private PixelArt() {
    }

    /** The sprite sheet of a pixel-art or custom species, or null for cartoon species. */
    public static PixelSheet sheet(PetKind kind) {
        if (kind.customSheet() != null) return kind.customSheet();
        return switch (kind.name()) {
            case "PIXEL_CAT" -> PixelCat.SHEET;
            case "PIXEL_DOG" -> PixelDog.SHEET;
            case "PIXEL_DUCK" -> PixelDuck.SHEET;
            case "PIXEL_FROG" -> PixelFrog.SHEET;
            case "PIXEL_HEDGEHOG" -> PixelHedgehog.SHEET;
            case "PIXEL_PENGUIN" -> PixelPenguin.SHEET;
            case "PIXEL_MOUSE" -> PixelMouse.SHEET;
            case "PIXEL_TURTLE" -> PixelTurtle.SHEET;
            case "PIXEL_OWL" -> PixelOwl.SHEET;
            case "PIXEL_SQUIRREL" -> PixelSquirrel.SHEET;
            case "PIXEL_LADYBUG" -> PixelLadybug.SHEET;
            case "PIXEL_SEAL" -> PixelSeal.SHEET;
            case "PIXEL_CHICKEN" -> PixelChicken.SHEET;
            case "PIXEL_AXOLOTL" -> PixelAxolotl.SHEET;
            case "PIXEL_PARROT" -> PixelParrot.SHEET;
            case "PIXEL_COCKATOO" -> PixelCockatoo.SHEET;
            case "PIXEL_BEE" -> PixelBee.SHEET;
            case "PIXEL_CRAB" -> PixelCrab.SHEET;
            case "PIXEL_SNAIL" -> PixelSnail.SHEET;
            case "PIXEL_BAT" -> PixelBat.SHEET;
            case "PIXEL_OCELOT" -> PixelOcelot.SHEET;
            case "PIXEL_OTTER" -> PixelOtter.SHEET;
            case "PIXEL_FOX" -> PixelFox.SHEET;
            case "PIXEL_BUNNY" -> PixelBunny.SHEET;
            case "PIXEL_RED_PANDA" -> PixelRedPanda.SHEET;
            case "PIXEL_SLOTH" -> PixelSloth.SHEET;
            case "PIXEL_FLAMINGO" -> PixelFlamingo.SHEET;
            case "PIXEL_GOAT" -> PixelGoat.SHEET;
            case "PIXEL_COW" -> PixelCow.SHEET;
            case "PIXEL_PONY" -> PixelPony.SHEET;
            case "PIXEL_FAWN" -> PixelFawn.SHEET;
            case "PIXEL_HIPPO" -> PixelHippo.SHEET;
            case "PIXEL_ELEPHANT" -> PixelElephant.SHEET;
            case "PIXEL_KANGAROO" -> PixelKangaroo.SHEET;
            case "PIXEL_PLATYPUS" -> PixelPlatypus.SHEET;
            case "PIXEL_CHAMELEON" -> PixelChameleon.SHEET;
            case "PIXEL_PUFFIN" -> PixelPuffin.SHEET;
            case "PIXEL_TOUCAN" -> PixelToucan.SHEET;
            case "PIXEL_MEERKAT" -> PixelMeerkat.SHEET;
            case "PIXEL_KOALA" -> PixelKoala.SHEET;
            case "PIXEL_ARMADILLO" -> PixelArmadillo.SHEET;
            case "PIXEL_BEAVER" -> PixelBeaver.SHEET;
            case "PIXEL_POLAR_BEAR" -> PixelPolarBear.SHEET;
            case "PIXEL_OCTOPUS" -> PixelOctopus.SHEET;
            case "PIXEL_CATERPILLAR" -> PixelCaterpillar.SHEET;
            case "PIXEL_ALPACA" -> PixelAlpaca.SHEET;
            case "PIXEL_WOLF" -> PixelWolf.SHEET;
            case "PIXEL_LEMUR" -> PixelLemur.SHEET;
            case "PIXEL_MOLE" -> PixelMole.SHEET;
            case "PIXEL_DRAGON" -> PixelDragon.SHEET;
            case "PIXEL_BADGER" -> PixelBadger.SHEET;
            case "PIXEL_PANDA" -> PixelPanda.SHEET;
            case "PIXEL_RACCOON" -> PixelRaccoon.SHEET;
            case "PIXEL_TIGER" -> PixelTiger.SHEET;
            case "PIXEL_GIRAFFE" -> PixelGiraffe.SHEET;
            case "PIXEL_SKUNK" -> PixelSkunk.SHEET;
            case "PIXEL_PEACOCK" -> PixelPeacock.SHEET;
            case "PIXEL_GECKO" -> PixelGecko.SHEET;
            case "PIXEL_GUINEA_PIG" -> PixelGuineaPig.SHEET;
            case "PIXEL_SNAKE" -> PixelSnake.SHEET;
            case "PIXEL_HAMSTER" -> PixelHamster.SHEET;
            case "PIXEL_LION" -> PixelLion.SHEET;
            case "PIXEL_ZEBRA" -> PixelZebra.SHEET;
            case "PIXEL_RHINO" -> PixelRhino.SHEET;
            case "PIXEL_CROCODILE" -> PixelCrocodile.SHEET;
            case "PIXEL_SWAN" -> PixelSwan.SHEET;
            case "PIXEL_RAVEN" -> PixelRaven.SHEET;
            case "PIXEL_MONKEY" -> PixelMonkey.SHEET;
            case "PIXEL_WOMBAT" -> PixelWombat.SHEET;
            case "PIXEL_KIWI" -> PixelKiwi.SHEET;
            default -> null;
        };
    }

    public static List<Palette> catPalettes() {
        return PixelCat.palettes();
    }

    public static List<Palette> dogPalettes() {
        return PixelDog.palettes();
    }

    public static List<Palette> duckPalettes() {
        return PixelDuck.palettes();
    }

    public static List<Palette> frogPalettes() {
        return PixelFrog.palettes();
    }

    public static List<Palette> hedgehogPalettes() {
        return PixelHedgehog.palettes();
    }

    public static List<Palette> penguinPalettes() {
        return PixelPenguin.palettes();
    }

    public static List<Palette> mousePalettes() {
        return PixelMouse.palettes();
    }

    public static List<Palette> turtlePalettes() {
        return PixelTurtle.palettes();
    }

    public static List<Palette> owlPalettes() {
        return PixelOwl.palettes();
    }

    public static List<Palette> squirrelPalettes() {
        return PixelSquirrel.palettes();
    }

    public static List<Palette> ladybugPalettes() {
        return PixelLadybug.palettes();
    }

    public static List<Palette> sealPalettes() {
        return PixelSeal.palettes();
    }

    public static List<Palette> chickenPalettes() {
        return PixelChicken.palettes();
    }

    public static List<Palette> axolotlPalettes() {
        return PixelAxolotl.palettes();
    }

    public static List<Palette> parrotPalettes() {
        return PixelParrot.palettes();
    }

    public static List<Palette> cockatooPalettes() {
        return PixelCockatoo.palettes();
    }

    public static List<Palette> beePalettes() {
        return PixelBee.palettes();
    }

    public static List<Palette> crabPalettes() {
        return PixelCrab.palettes();
    }

    public static List<Palette> snailPalettes() {
        return PixelSnail.palettes();
    }

    public static List<Palette> batPalettes() {
        return PixelBat.palettes();
    }

    public static List<Palette> ocelotPalettes() {
        return PixelOcelot.palettes();
    }

    public static List<Palette> otterPalettes() {
        return PixelOtter.palettes();
    }

    public static List<Palette> foxPalettes() {
        return PixelFox.palettes();
    }

    public static List<Palette> bunnyPalettes() {
        return PixelBunny.palettes();
    }

    public static List<Palette> redPandaPalettes() {
        return PixelRedPanda.palettes();
    }

    public static List<Palette> slothPalettes() {
        return PixelSloth.palettes();
    }

    public static List<Palette> flamingoPalettes() {
        return PixelFlamingo.palettes();
    }

    public static List<Palette> goatPalettes() {
        return PixelGoat.palettes();
    }

    public static List<Palette> cowPalettes() {
        return PixelCow.palettes();
    }

    public static List<Palette> ponyPalettes() {
        return PixelPony.palettes();
    }

    public static List<Palette> fawnPalettes() {
        return PixelFawn.palettes();
    }

    public static List<Palette> hippoPalettes() {
        return PixelHippo.palettes();
    }

    public static List<Palette> elephantPalettes() {
        return PixelElephant.palettes();
    }

    public static List<Palette> kangarooPalettes() {
        return PixelKangaroo.palettes();
    }

    public static List<Palette> platypusPalettes() {
        return PixelPlatypus.palettes();
    }

    public static List<Palette> chameleonPalettes() {
        return PixelChameleon.palettes();
    }

    public static List<Palette> puffinPalettes() {
        return PixelPuffin.palettes();
    }

    public static List<Palette> toucanPalettes() {
        return PixelToucan.palettes();
    }

    public static List<Palette> meerkatPalettes() {
        return PixelMeerkat.palettes();
    }

    public static List<Palette> koalaPalettes() {
        return PixelKoala.palettes();
    }

    public static List<Palette> armadilloPalettes() {
        return PixelArmadillo.palettes();
    }

    public static List<Palette> beaverPalettes() {
        return PixelBeaver.palettes();
    }

    public static List<Palette> polarBearPalettes() {
        return PixelPolarBear.palettes();
    }

    public static List<Palette> octopusPalettes() {
        return PixelOctopus.palettes();
    }

    public static List<Palette> caterpillarPalettes() {
        return PixelCaterpillar.palettes();
    }

    public static List<Palette> alpacaPalettes() {
        return PixelAlpaca.palettes();
    }

    public static List<Palette> wolfPalettes() {
        return PixelWolf.palettes();
    }

    public static List<Palette> lemurPalettes() {
        return PixelLemur.palettes();
    }

    public static List<Palette> molePalettes() {
        return PixelMole.palettes();
    }

    public static List<Palette> dragonPalettes() {
        return PixelDragon.palettes();
    }

    public static List<Palette> badgerPalettes() {
        return PixelBadger.palettes();
    }

    public static List<Palette> pandaPalettes() {
        return PixelPanda.palettes();
    }

    public static List<Palette> raccoonPalettes() {
        return PixelRaccoon.palettes();
    }

    public static List<Palette> tigerPalettes() {
        return PixelTiger.palettes();
    }

    public static List<Palette> giraffePalettes() {
        return PixelGiraffe.palettes();
    }

    public static List<Palette> skunkPalettes() {
        return PixelSkunk.palettes();
    }

    public static List<Palette> peacockPalettes() {
        return PixelPeacock.palettes();
    }

    public static List<Palette> geckoPalettes() {
        return PixelGecko.palettes();
    }

    public static List<Palette> guineaPigPalettes() {
        return PixelGuineaPig.palettes();
    }

    public static List<Palette> snakePalettes() {
        return PixelSnake.palettes();
    }

    public static List<Palette> hamsterPalettes() {
        return PixelHamster.palettes();
    }

    public static List<Palette> lionPalettes() {
        return PixelLion.palettes();
    }

    public static List<Palette> zebraPalettes() {
        return PixelZebra.palettes();
    }

    public static List<Palette> rhinoPalettes() {
        return PixelRhino.palettes();
    }

    public static List<Palette> crocodilePalettes() {
        return PixelCrocodile.palettes();
    }

    public static List<Palette> swanPalettes() {
        return PixelSwan.palettes();
    }

    public static List<Palette> ravenPalettes() {
        return PixelRaven.palettes();
    }

    public static List<Palette> monkeyPalettes() {
        return PixelMonkey.palettes();
    }

    public static List<Palette> wombatPalettes() {
        return PixelWombat.palettes();
    }

    public static List<Palette> kiwiPalettes() {
        return PixelKiwi.palettes();
    }
}
