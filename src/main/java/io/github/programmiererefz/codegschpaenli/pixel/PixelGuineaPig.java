// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: guinea pig. A tailless loaf with a patchy coat: {@code B} is the base coat, {@code A} the head
 * patch and {@code T} the rump patch, {@code L} the muzzle blaze; {@code E} colours the petal ears and the feet and
 * {@code G} the hay stalk it chews while standing.
 */
final class PixelGuineaPig {
    private PixelGuineaPig() {}

    private static final String[] STAND_A = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_TWITCH = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_HAY5 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO...G",
            "...OEEO......OEEO..G",
    };

    private static final String[] STAND_CHEW5 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO...G",
            "...OEEO......OEEO..G",
    };

    private static final String[] STAND_HAY4 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO...G",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_CHEW4 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO...G",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_HAY3 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_CHEW3 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO..G",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_HAY2 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_CHEW2 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO.G",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_HAY1 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALOG",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAAAALLO",
            ".OTTTTTTBBBBAAOOALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEEO......OEEO...",
    };

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "..OEEO.......OEEO...",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            "..........OO........",
            ".........OEEOOOOO...",
            "......OOOOEEOAAAAO..",
            "....OOAATBOOAAAAAAO.",
            "...OTAAATBBBAAYWALLO",
            "..OTTTTTTBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            "OTTTTTTBBBBBBAAAO...",
            ".OTTTTTBBOOOOOOO....",
            "..OOOOOOO....OEO....",
            "....OEEO.....OEEO...",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "....OEEO..OEEO......",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            "....................",
            "......OOO.OO........",
            "....OOAATOEEOOOOO...",
            "...OTAAATOEEOAAAAO..",
            "..OTTTTTTBOOAAAAAAO.",
            ".OTTTTTTBBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            ".OTTTTTBBBBBBAAALO..",
            "..OOOOOOOBBBBAAAO...",
            "....OEO..OOOOOOO....",
            "....OEEO...OEEO.....",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
    };

    private static final String[] RUN_2 = {
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEO.......OEO....",
            "..OEO.........OEO...",
            ".OEEO...............",
    };

    private static final String[] RUN_3 = {
            "......OOO.OO........",
            "....OOAATOEEOOOOO...",
            "...OTAAATOEEOAAAAO..",
            "..OTTTTTTBOOAAAAAAO.",
            ".OTTTTTTBBBBAAOOALLO",
            ".OTTTTTTBBBBAAAAALLO",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            ".OTTTTTBBBBBBAAALO..",
            "..OOOOOOOBBBBAAAO...",
            "OEEO.....OOOOOOO....",
            "............OEO.....",
            "....................",
            "....................",
            "....................",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "....OEO......OEO....",
            "............OEEO....",
    };

    private static final String[] SIT_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOEEOO....",
    };

    private static final String[] SIT_TWITCH = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLN",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLO",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOEEOO....",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAAAALLO",
            ".OTTTTTTBBBBAAOOALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOEEOO....",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "..OTTTTTTBBBAAOOALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAOOALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
    };

    private static final String[] JUMP_A = {
            "......OOO.OO........",
            "....OOAATOEEOOOOO...",
            "...OTAAATOEEOAAAAO..",
            "..OTTTTTTBOOAAAAAAO.",
            ".OTTTTTTBBBBAAOOALLO",
            ".OTTTTTTBBBBAAAAALLO",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            ".OTTTTTBBBBBBAAALO..",
            "..OOOOOOOBBBBAAAO...",
            "OEEO.....OOOOOOO....",
            "............OEO.....",
            "....................",
            "....................",
            "....................",
    };

    private static final String[] JUMP_B = {
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAOOALLO",
            ".OTTTTTTBBBBAAAAALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "..OEO........OEO....",
            ".OEEO.........OEEO..",
            "....................",
            "....................",
    };

    private static final String[] FALL_A = {
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAWWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "...OEO.......OEO....",
            "..OEO.........OEO...",
            "....................",
            "....................",
    };

    private static final String[] FALL_B = {
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAWWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "....OEO.....OEO.....",
            "...OEO.......OEO....",
            "....................",
            "....................",
    };

    private static final String[] HELD_A = {
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "....OTO.....OBO.....",
            "....OEO.....OEO.....",
            "....OEEO....OEEO....",
            "....................",
    };

    private static final String[] HELD_B = {
            "..........OO........",
            "......OOOOEEOOOOO...",
            "....OOAATOEEOAAAAO..",
            "...OTAAATBOOAAAAAAO.",
            "..OTTTTTTBBBAAYWALLO",
            ".OTTTTTTBBBBAAYYALLO",
            ".OTTTTTTBBBBAAAAALLN",
            "OTTTTTTTBBBBAAAAALLN",
            "OTTTTTTBBBBBBAAAALO.",
            "OTTTTTTBBBBBBAAALO..",
            ".OTTTTTBBBBBBAAAO...",
            "..OOOOOOOOOOOOOO....",
            "....OTO.....OBO.....",
            "...OEO.......OEO....",
            "..OEEO........OEEO..",
            "....................",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_TWITCH, STAND_A, STAND_HAY5, STAND_CHEW5, STAND_HAY4, STAND_CHEW4,
                    STAND_HAY3, STAND_CHEW3, STAND_HAY2, STAND_CHEW2, STAND_HAY1, STAND_A, STAND_A, STAND_BLINK,
                    STAND_A, STAND_TWITCH, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2.5, SIT_A, SIT_A, SIT_TWITCH, SIT_A, SIT_TWITCH, SIT_A, SIT_A, SIT_BLINK)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 5, JUMP_A, JUMP_B)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body (base coat), belly (muzzle blaze), leg (hay stalk), ear (ears, feet), outline, eye,
                // nose, accent (head patch), tail tip (rump patch)
                new PetKind.Palette("Tricolour", new Color(0xF7F2E8), new Color(0xFFFFFF), new Color(0xE8CC62),
                        new Color(0xD49A8C), new Color(0x2A1D17), new Color(0x150E0B), new Color(0xA8695E),
                        new Color(0xE0883A), new Color(0x403835)),
                new PetKind.Palette("Cream", new Color(0xEFD8A8), new Color(0xFCF5E6), new Color(0xE8CC62),
                        new Color(0xDBA092), new Color(0x7A5833), new Color(0x2A1410), new Color(0xC9837A),
                        new Color(0xDDB271), new Color(0xFCF5E6)),
                new PetKind.Palette("Agouti", new Color(0x8E6B45), new Color(0xD1B48C), new Color(0xE8CC62),
                        new Color(0x6E5040), new Color(0x2C1E12), new Color(0x120C08), new Color(0x4A3226),
                        new Color(0x76583A), new Color(0x7E5F3E)),
                new PetKind.Palette("Himalayan", new Color(0xF5F3EE), new Color(0x4E3D37), new Color(0xE8CC62),
                        new Color(0x4A3A34), new Color(0x8C8680), new Color(0xB8283E), new Color(0x2A201C),
                        new Color(0xF5F3EE), new Color(0xF5F3EE)));
    }
}
