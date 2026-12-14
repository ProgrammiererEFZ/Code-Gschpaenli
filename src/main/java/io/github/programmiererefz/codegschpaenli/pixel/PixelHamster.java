// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: hamster. A round golden ball with a one-pixel stub tail, a small round ear ({@code E} inside),
 * beady eyes and pink paws ({@code G}); {@code L} colours the chin, belly and the lower half of the cheek pouches,
 * which puff up seed by seed while it stands, and {@code A} the stripe along its back. {@code T} is the shell of the
 * sunflower seed it stuffs and nibbles, striped with the fixed white.
 */
final class PixelHamster {
    private PixelHamster() {}

    private static final String[] STAND_A = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_TWITCH = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBN..",
            ".OBABBBBBBBBBBLLLO..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBBBBO..",
            ".OBABBBBBBBBBOOBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_SEED = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLNTW",
            ".OBABBBBBBBBBLLLLOT.",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_PUFF1 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBOOBLLLO..",
            "OBBABBBBBBOBBLLLLO..",
            ".OBBBBBBBBOLLLLLO...",
            "..OOOOOOOOOOOOOO....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_SEED1 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLNTW",
            ".OBABBBBBBBOOBLLLOT.",
            "OBBABBBBBBOBBLLLLO..",
            ".OBBBBBBBBOLLLLLO...",
            "..OOOOOOOOOOOOOO....",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_PUFF2 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBOOOLLLN..",
            ".OBABBBBBBOBBBBLLLO.",
            "OBBABBBBBOBBBBLLLLO.",
            ".OBBBBBBBOLLLLLLLO..",
            "..OOOOOOOOOOOOOOO...",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_SEED2 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBOOOLLLNTW",
            ".OBABBBBBBOBBBBLLLT.",
            "OBBABBBBBOBBBBLLLLO.",
            ".OBBBBBBBOLLLLLLLO..",
            "..OOOOOOOOOOOOOOO...",
            "...OGGO...OGGO......",
    };

    private static final String[] STAND_PUFF3 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBOOOOBLLLN..",
            ".OBABBBBOBBBBBBLLLO.",
            "OBBABBBOBBBBBBLLLLO.",
            ".OBBBBBOBBBBLLLLLLO.",
            "..OOOOOOLLLLLLLLLO..",
            "...OGGO.OOOOOOOOO...",
    };

    private static final String[] STAND_PUFF3_TWITCH = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBN..",
            ".OBABBBBBOOOOBLLLO..",
            ".OBABBBBOBBBBBBLLLO.",
            "OBBABBBOBBBBBBLLLLO.",
            ".OBBBBBOBBBBLLLLLLO.",
            "..OOOOOOLLLLLLLLLO..",
            "...OGGO.OOOOOOOOO...",
    };

    private static final String[] STAND_PUFF3_BLINK = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBBBBO..",
            ".OBABBBBBBBBBOOBBO..",
            ".OBABBBBBOOOOBLLLN..",
            ".OBABBBBOBBBBBBLLLO.",
            "OBBABBBOBBBBBBLLLLO.",
            ".OBBBBBOBBBBLLLLLLO.",
            "..OOOOOOLLLLLLLLLO..",
            "...OGGO.OOOOOOOOO...",
    };

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "..OGGO.....OGGO.....",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "....OGO...OGO.......",
            "....OGGO..OGGO......",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "....OGGO.OGGO.......",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGO.....OGO......",
            "...OGGO.....OGGO....",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBWYBO..",
            ".OBABBBBBBBBBBYYBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            ".....OGGOOGGO.......",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBWYBO..",
            ".OBABBBBBBBBBBYYBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "..OGO........OGO....",
            ".OGGO.........OGGO..",
    };

    private static final String[] RUN_3 = {
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBWYBO..",
            ".OBABBBBBBBBBBYYBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            ".OGO..........OGO...",
            "OGGO............OGGO",
            "....................",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBWYBO..",
            ".OBABBBBBBBBBBYYBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "....OGO..OGO........",
            "...OGGO.OGGO........",
    };

    private static final String[] SIT_A = {
            "....................",
            "...........OO.......",
            "........OOOEEOO.....",
            ".......OBBOEEOBO....",
            "......OBAAAOOBBBO...",
            "......OBABBBBWYBBO..",
            ".....OBABBBBBYYBBO..",
            ".....OBABBBBBBLLLN..",
            "....OBABBBBBBLLLLOT.",
            "...OBABBBBBBLLLLGGW.",
            "...OBABBBBBBLLLLLGT.",
            "..OBABBBBBBBLLLLLO..",
            "..OBABBBBBBBLLLLLO..",
            ".OBBABBBBBBBBLLLLO..",
            "..OBBBBBBBBBBLLLO...",
            "...OOOOOOOOOOGGGO...",
    };

    private static final String[] SIT_NIBBLE = {
            "....................",
            "...........OO.......",
            "........OOOEEOO.....",
            ".......OBBOEEOBO....",
            "......OBAAAOOBBBO...",
            "......OBABBBBWYBBO..",
            ".....OBABBBBBYYBBO..",
            ".....OBABBBBBBLLLNT.",
            "....OBABBBBBBLLLGGW.",
            "...OBABBBBBBLLLLLGT.",
            "...OBABBBBBBLLLLLO..",
            "..OBABBBBBBBLLLLLO..",
            "..OBABBBBBBBLLLLLO..",
            ".OBBABBBBBBBBLLLLO..",
            "..OBBBBBBBBBBLLLO...",
            "...OOOOOOOOOOGGGO...",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "...........OO.......",
            "........OOOEEOO.....",
            ".......OBBOEEOBO....",
            "......OBAAAOOBBBO...",
            "......OBABBBBBBBBO..",
            ".....OBABBBBBOOBBO..",
            ".....OBABBBBBBLLLN..",
            "....OBABBBBBBLLLLOT.",
            "...OBABBBBBBLLLLGGW.",
            "...OBABBBBBBLLLLLGT.",
            "..OBABBBBBBBLLLLLO..",
            "..OBABBBBBBBLLLLLO..",
            ".OBBABBBBBBBBLLLLO..",
            "..OBBBBBBBBBBLLLO...",
            "...OOOOOOOOOOGGGO...",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBOOBBO..",
            "..OBABBBBBBBBBBLLO..",
            ".OBBABBBBBBBBBLGNO..",
            "..OBBBBBBBBBBBLLO...",
            "...OOOOOOOOOOOOO....",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBOOBBO..",
            "..OBABBBBBBBBBBLLO..",
            ".OBBABBBBBBBBBLGNO..",
            "..OBBBBBBBBBBBLLO...",
            "...OOOOOOOOOOOOO....",
    };

    private static final String[] JUMP_A = {
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "..OGO.......OGO.....",
            ".OGGO........OGGO...",
            "....................",
            "....................",
    };

    private static final String[] JUMP_B = {
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGO....OGO.......",
            "...OGGO...OGGO......",
            "....................",
    };

    private static final String[] FALL_A = {
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWWBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "..OGO.........OGO...",
            ".OGO...........OGO..",
            "....................",
    };

    private static final String[] FALL_B = {
            "....................",
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWWBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGO.......OGO....",
            "..OGO.........OGO...",
            "....................",
    };

    private static final String[] HELD_A = {
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGO....OGO.......",
            "...OGO....OGO.......",
            "...OGGO...OGGO......",
            "....................",
    };

    private static final String[] HELD_B = {
            ".........OO.........",
            "......OOOEEOOO......",
            "....OOBBOEEOBBOO....",
            "...OBAAAAOOBBBBBO...",
            "..OBABBBBBBBBBBBBO..",
            "..OBABBBBBBBBWYBBO..",
            ".OBABBBBBBBBBYYBBO..",
            ".OBABBBBBBBBBBLLLN..",
            ".OBABBBBBBBBBLLLLO..",
            "OBBABBBBBBBBLLLLO...",
            ".OBBBBBBBLLLLLLO....",
            "..OOOOOOOOOOOOO.....",
            "...OGO....OGO.......",
            "..OGO......OGO......",
            ".OGGO.......OGGO....",
            "....................",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_TWITCH, STAND_A, STAND_SEED, STAND_PUFF1, STAND_SEED1, STAND_PUFF2,
                    STAND_SEED2, STAND_PUFF3, STAND_PUFF3, STAND_PUFF3_TWITCH, STAND_PUFF3, STAND_PUFF3_BLINK,
                    STAND_PUFF3, STAND_PUFF2, STAND_PUFF1, STAND_A, STAND_A, STAND_BLINK, STAND_A, STAND_TWITCH,
                    STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2.5, SIT_A, SIT_A, SIT_NIBBLE, SIT_A, SIT_NIBBLE, SIT_A, SIT_A, SIT_BLINK)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 5, JUMP_A, JUMP_B)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body, belly (chin, cheek pouches, belly), leg (paws), ear (inner ear), outline, eye, nose,
                // accent (back stripe), tail tip (sunflower seed shell)
                new PetKind.Palette("Golden", new Color(0xE2A157), new Color(0xFBF2E2), new Color(0xF4B2B0),
                        new Color(0xC98377), new Color(0x4A2B15), new Color(0x150C07), new Color(0xE5848F),
                        new Color(0xC98540), new Color(0x57514C)),
                new PetKind.Palette("Winter white", new Color(0xB2ACA6), new Color(0xFBF9F5), new Color(0xF3B9BD),
                        new Color(0xCFA6A8), new Color(0x3C3838), new Color(0x121112), new Color(0xE58E99),
                        new Color(0x55504D), new Color(0x57514C)),
                new PetKind.Palette("Black bear", new Color(0x45403F), new Color(0x625B58), new Color(0xE6A3A8),
                        new Color(0xA77E80), new Color(0x110E0E), new Color(0x0A0808), new Color(0xD98590),
                        new Color(0x332E2E), new Color(0x8A847E)),
                new PetKind.Palette("Cream", new Color(0xF0D6A8), new Color(0xFDF7EC), new Color(0xF4B8B8),
                        new Color(0xDDA49A), new Color(0x7A5634), new Color(0x7A1626), new Color(0xE58E99),
                        new Color(0xE2C08A), new Color(0x57514C)));
    }
}
