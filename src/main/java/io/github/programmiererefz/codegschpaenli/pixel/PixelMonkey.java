// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: capuchin monkey. A small dark-brown monkey with a dark cap (E), a pale cream face, throat and
 * shoulders (L), bare skin on the muzzle and ears (A), darker limbs (G) and a long prehensile tail that it carries
 * rolled up into a tight coil. It stands up on its hind legs holding a tiny banana (T, yellow in every palette),
 * looks around and scratches its head, walks and bounds on all fours, sits facing you to eat the banana, sleeps
 * curled up with its tail wrapped over its back and, when picked up, hangs upside down by its tail.
 */
final class PixelMonkey {
    private PixelMonkey() {}

    // ---- standing up on its hind legs, holding the banana in front ----

    private static final String[] STAND_A = {
            "............OOOO....",
            "...........OEEEEOO..",
            "..........OEEEEEEEO.",
            "...OOOO...OEELLYKLO.",
            "..OGGGGO..OLALLYKAN.",
            "..OGOOGO..OBLLLLLAO.",
            "..OGGOGO.OBBLLLLOO..",
            "...OOOGO.OBBLLLLO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    private static final String[] STAND_BLINK = {
            "............OOOO....",
            "...........OEEEEOO..",
            "..........OEEEEEEEO.",
            "...OOOO...OEELLLLLO.",
            "..OGGGGO..OLALLOOAN.",
            "..OGOOGO..OBLLLLLAO.",
            "..OGGOGO.OBBLLLLOO..",
            "...OOOGO.OBBLLLLO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    /** Turns its face to the viewer: cap with a little peak, both eyes, muzzle. */
    private static final String[] STAND_LOOK = {
            "............OOOOO...",
            "...........OEEEEEO..",
            "..........OEEEEEEEO.",
            "...OOOO...OLYLELYLO.",
            "..OGGGGO..OLKLALKLO.",
            "..OGOOGO..OALANALAO.",
            "..OGGOGO.OBOLLLLLO..",
            "...OOOGO.OBBOOOOO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    private static final String[] STAND_LOOK_BLINK = {
            "............OOOOO...",
            "...........OEEEEEO..",
            "..........OEEEEEEEO.",
            "...OOOO...OLOLELOLO.",
            "..OGGGGO..OLLLALLLO.",
            "..OGOOGO..OALANALAO.",
            "..OGGOGO.OBOLLLLLO..",
            "...OOOGO.OBBOOOOO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    /** The free arm reaches up behind its head and scratches the cap. */
    private static final String[] STAND_SCRATCH_A = {
            "..........OOOOOO....",
            ".........OGGEEEEOO..",
            "........OGOEEEEEEEO.",
            "...OOOOOGOOEELLYKLO.",
            "..OGGGGOGOOLALLYKAN.",
            "..OGOOGOOGOBLLLLLAO.",
            "..OGGOGOOGBBLLLLOO..",
            "...OOOGO.OBBLLLLO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    private static final String[] STAND_SCRATCH_B = {
            "...........OOOOO....",
            ".........OOGGEEEOO..",
            "........OGGOEEEEEEO.",
            "...OOOOOGOOEELLLLLO.",
            "..OGGGGOGOOLALLOOAN.",
            "..OGOOGOOGOBLLLLLAO.",
            "..OGGOGOOGBBLLLLOO..",
            "...OOOGO.OBBLLLLO...",
            ".....OGO.OBBLGGLO.O.",
            "......OGOOBBBLGGOOTO",
            ".......OGBBBBBBGGTTO",
            "........OBBBBBBOOOO.",
            "........OGGGGGGO....",
            "........OGGOOGGO....",
            ".......OGGO.OGGO....",
            ".......OOOO.OOOOO...",
    };

    // ---- on all fours: tail rolled up into a coil above the rump ----

    private static final String[] TOP = {
            "....................",
            ".OOOO.......OOOO....",
            "OGGGGO.....OEEEEOO..",
            "OGOOGO....OEEEEEEEO.",
            "OGGOGO....OEELLYKLO.",
            ".OOOGO....OLALLYKAN.",
            "....OGOOOOOBLLLLLAO.",
            ".....OGBBBBLLLLLOO..",
            ".....OBBBBBLLLLLO...",
            ".....OBBBBBBLLLLO...",
            ".....OGGBBBBBLGGO...",
    };

    /** The coil bobs up a pixel. */
    private static final String[] TOP_BOB = {
            ".OOOO...............",
            "OGGGGO......OOOO....",
            "OGOOGO.....OEEEEOO..",
            "OGGOGO....OEEEEEEEO.",
            ".OOOGO....OEELLYKLO.",
            "....OGO...OLALLYKAN.",
            ".....OGOOOOBLLLLLAO.",
            ".....OGBBBBLLLLLOO..",
            ".....OBBBBBLLLLLO...",
            ".....OBBBBBBLLLLO...",
            ".....OGGBBBBBLGGO...",
    };

    /** Running: the tail streams out behind with only its tip hooked. */
    private static final String[] TOP_RUN = {
            "....................",
            "............OOOO....",
            "...........OEEEEOO..",
            "..........OEEEEEEEO.",
            "..........OEELLYKLO.",
            "..........OLALLYKAN.",
            ".OOO...OOOOBLLLLLAO.",
            "OGGGOOOBBBBLLLLLOO..",
            "OGOGGGGBBBBLLLLLO...",
            "OGOOOOOBBBBBLLLLO...",
            ".O....OGGBBBBLGGO...",
    };

    private static final String[] LOW_SPREAD = {
            ".....OGGOOOOOOGGO...",
            "....OGGO......OGGO..",
            "....OGO........OGO..",
            "...OGGO........OGGO.",
            "...OOOO........OOOO.",
    };

    private static final String[] LOW_PASS = {
            ".....OGGOOOOOOGGO...",
            ".....OGGO....OGGO...",
            ".....OGO.....OGO....",
            ".....OGGO...OGGO....",
            ".....OOOO...OOOO....",
    };

    private static final String[] LOW_GATHER = {
            ".....OGGOOOOOOGGO...",
            "......OGGO..OGGO....",
            ".......OGO..OGO.....",
            ".......OGGOOGGO.....",
            ".......OOOOOOOO.....",
    };

    private static final String[] LOW_STRETCH = {
            ".....OGGOOOOOOOGGO..",
            "...OGGO.........OGGO",
            "..OGGO...........OOO",
            "..OOO...............",
            "....................",
    };

    private static String[] stack(String[] top, String[] low) {
        String[] f = new String[top.length + low.length];
        System.arraycopy(top, 0, f, 0, top.length);
        System.arraycopy(low, 0, f, top.length, low.length);
        return f;
    }

    /** The whole frame one pixel higher: off the ground. */
    private static String[] lift(String[] f) {
        String[] out = new String[f.length];
        System.arraycopy(f, 1, out, 0, f.length - 1);
        out[f.length - 1] = ".".repeat(f[0].length());
        return out;
    }

    private static final String[] WALK_1 = stack(TOP, LOW_SPREAD);
    private static final String[] WALK_2 = stack(TOP_BOB, LOW_PASS);
    private static final String[] WALK_3 = stack(TOP, LOW_GATHER);
    private static final String[] WALK_4 = stack(TOP_BOB, LOW_PASS);

    private static final String[] RUN_1 = lift(stack(TOP_RUN, LOW_STRETCH));
    private static final String[] RUN_2 = stack(TOP_RUN, LOW_SPREAD);
    private static final String[] RUN_3 = stack(TOP_RUN, LOW_GATHER);
    private static final String[] RUN_4 = lift(stack(TOP_RUN, LOW_PASS));

    // ---- sitting, facing the viewer, eating the banana ----

    private static final String[] SIT_A = {
            ".......OOOOOO.......",
            "......OEEEEEEO......",
            ".....OEEEEEEEEO.....",
            ".....OLLEEEELLO.....",
            "....OALLYLLYLLAO....",
            "....OALLKAAKLLAO....",
            ".....OLLLNNLLLO.....",
            "......OOLLLLOO......",
            ".....OLLLOOLLLO.....",
            "....OLLGOWWOGLLO....",
            "....OLGGTWWTGGLO..OO",
            "....OBGGTTTTGGBO.OGO",
            "....OBBGOOOOGBBO.OGO",
            "...OGGBBBBBBBBGGOOGO",
            "..OGGGOBBBBBBOGGGGGO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    /** Takes a bite: banana up at the mouth, eyes shut with delight. */
    private static final String[] SIT_BITE = {
            ".......OOOOOO.......",
            "......OEEEEEEO......",
            ".....OEEEEEEEEO.....",
            ".....OLLEEEELLO.....",
            "....OALLOLLOLLAO....",
            "....OALLLAALLLAO....",
            ".....OLLOWWOLLO.....",
            "......OGTWWTGO......",
            ".....OLGGTTGGLO.....",
            "....OLLGOTTOGLLO....",
            "....OLLLOOOOLLLO..OO",
            "....OBBBBBBBBBBO.OGO",
            "....OBBBBBBBBBBO.OGO",
            "...OGGBBBBBBBBGGOOGO",
            "..OGGGOBBBBBBOGGGGGO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    /** Chewing with full cheeks, the banana a little shorter. */
    private static final String[] SIT_CHEW = {
            ".......OOOOOO.......",
            "......OEEEEEEO......",
            ".....OEEEEEEEEO.....",
            ".....OLLEEEELLO.....",
            "....OALLYLLYLLAO....",
            "...OLALLKAAKLLALO...",
            "....OLLLLNNLLLLO....",
            "......OOLLLLOO......",
            ".....OLLLLLLLLO.....",
            "....OLLGOOOOGLLO....",
            "....OLGGTWWTGGLO..OO",
            "....OBGGTTTTGGBO.OGO",
            "....OBBGOOOOGBBO.OGO",
            "...OGGBBBBBBBBGGOOGO",
            "..OGGGOBBBBBBOGGGGGO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_BLINK = {
            ".......OOOOOO.......",
            "......OEEEEEEO......",
            ".....OEEEEEEEEO.....",
            ".....OLLEEEELLO.....",
            "....OALLLLLLLLAO....",
            "....OALLOAAOLLAO....",
            ".....OLLLNNLLLO.....",
            "......OOLLLLOO......",
            ".....OLLLOOLLLO.....",
            "....OLLGOWWOGLLO....",
            "....OLGGTWWTGGLO..OO",
            "....OBGGTTTTGGBO.OGO",
            "....OBBGOOOOGBBO.OGO",
            "...OGGBBBBBBBBGGOOGO",
            "..OGGGOBBBBBBOGGGGGO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    // ---- asleep: curled up, the tail laid over its back with the coil on top ----

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".......OOOOO........",
            ".....OOBBBBBOO......",
            "....OBBBBBBBBBOOO...",
            ".OOOBBBBBBBBBOEEEO..",
            "OGGGOBBBBBBBOEEEEO..",
            "OGOGOBBBBBBOEELOOLO.",
            "OGOOOBBBBBBOLALLLAN.",
            "OGGGGGOGGGOGGOLLOO..",
            ".OOOOOOOOOOOOOOOOO..",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".......OOOOO........",
            ".....OOBBBBBOO......",
            "....OBBBBBBBBBO.....",
            "....OBBBBBBBBBOOO...",
            ".OOOBBBBBBBBBOEEEO..",
            "OGGGOBBBBBBBOEEEEO..",
            "OGOGOBBBBBBOEELOOLO.",
            "OGOOOBBBBBBOLALLLAN.",
            "OGGGGGOGGGOGGOLLOO..",
            ".OOOOOOOOOOOOOOOOO..",
    };

    // ---- airborne ----

    /** A leap with both arms flung up. */
    private static final String[] JUMP_A = {
            "........OO.......OO.",
            ".......OGGO.....OGGO",
            "........OGGOOOOOGGO.",
            ".........OGOEEEEOO..",
            "..........OEEEEEEEO.",
            "..........OEELLYKLO.",
            "..........OLALLYKAN.",
            ".......OOOOBLLLLLAO.",
            "......OBBBBBLLLLOO..",
            ".OOO.OBBBBBBLLLLO...",
            "OGGGOOBBBBBBBLLO....",
            "OGOGGGBBBBBBOOO.....",
            "OGOOOOGGOOGGO.......",
            ".O...OGGO.OGGO......",
            "......OOO..OOO......",
            "....................",
    };

    /** Falling: arms and legs flailing, eyes wide, mouth open. */
    private static final String[] FALL_A = {
            "OO.....OOOOOO.....OO",
            "OGO...OEEEEEEO...OGO",
            ".OGO.OEEEEEEEEO.OGO.",
            "..OGOOLLEEEELLOOGO..",
            "...OOALWKLLKWLAOO...",
            "....OALLLAALLLAO....",
            ".....OLLLKKLLLO.....",
            "......OOLLLLOO......",
            ".....OLLLLLLLLO.....",
            "....OBLLLLLLLLBO....",
            "....OBBBBBBBBBBO..OO",
            "....OBBBBBBBBBBO.OGO",
            "...OGGOBBBBBBOGGOOGO",
            "..OGGO.OOOOOO.OGGGO.",
            ".OGGO..........OGGO.",
            ".OOO............OOO.",
    };

    private static final String[] FALL_B = {
            ".......OOOOOO.......",
            "......OEEEEEEO......",
            ".....OEEEEEEEEO.....",
            ".....OLLEEEELLO.....",
            "....OALWKLLKWLAO....",
            "....OALLLAALLLAO....",
            "OO...OLLLKKLLLO...OO",
            "OGOO..OOLLLLOO..OOGO",
            ".OGGOOLLLLLLLLOOGGO.",
            "..OOGGLLLLLLLLGGOO..",
            "....OBBBBBBBBBBO..OO",
            "....OBBBBBBBBBBO.OGO",
            "...OGGOBBBBBBOGGOOGO",
            "...OGGOOOOOOOOGGGO..",
            "..OGGO.......OGGO...",
            "..OOO.........OOO...",
    };

    /** Held up: it hangs upside down by its tail, arm dangling. */
    private static final String[] HELD_A = {
            "........OOOO........",
            ".......OGGGGO.......",
            ".......OGOOGO.......",
            ".......OGGOGO..OO...",
            "........OOOGO.OGGO..",
            "..........OGOOGGO...",
            ".......OBBBBBGGO....",
            ".......OBBBBBBGO....",
            ".......OBBBBBBO.....",
            ".......OGBBBLLO.....",
            "......OGOBLLLLLAO...",
            "......OGOLALLYKAN...",
            "......OGOEELLYKLO...",
            ".....OGGOEEEEEEEO...",
            ".....OGGOOEEEEOO....",
            "......OO..OOOO......",
    };

    private static final String[] HELD_B = {
            "........OOOO........",
            ".......OGGGGO.......",
            ".......OGOOGO.......",
            ".......OGGOGO..OO...",
            "........OOOGO.OGGO..",
            "..........OGOOGGO...",
            ".......OBBBBBGGO....",
            ".......OBBBBBBGO....",
            ".......OBBBBBBO.....",
            ".......OGBBBLLO.....",
            "......OGOBLLLLLAO...",
            "......OGOLALLOOAN...",
            ".....OGOOEELLLLLO...",
            "....OGGOOEEEEEEEO...",
            "....OGGO.OEEEEOO....",
            ".....OO...OOOO......",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_A, STAND_BLINK, STAND_A, STAND_LOOK, STAND_LOOK, STAND_LOOK_BLINK,
                    STAND_LOOK, STAND_A, STAND_SCRATCH_A, STAND_SCRATCH_B, STAND_SCRATCH_A, STAND_SCRATCH_B, STAND_A,
                    STAND_BLINK)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2, SIT_A, SIT_A, SIT_BITE, SIT_CHEW, SIT_A, SIT_CHEW, SIT_A, SIT_BLINK, SIT_A)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 3, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        // the banana (tail slot T) stays the same yellow in every palette
        Color banana = new Color(0xF5D23A);
        return List.of(
                // name, body, light (face, throat, shoulders), limbs + tail, cap, outline, eye, nose,
                // accent (bare skin of muzzle and ears), banana
                new PetKind.Palette("Tufted", new Color(0x7A5236), new Color(0xE2C9A0), new Color(0x553723),
                        new Color(0x2E1E14), new Color(0x1A110B), new Color(0x9A5A24), new Color(0x2A1A10),
                        new Color(0xC99A7A), banana),
                new PetKind.Palette("White-faced", new Color(0x4C4442), new Color(0xF4EEE2), new Color(0x3C3534),
                        new Color(0x1C1818), new Color(0x0E0C0C), new Color(0x5A3418), new Color(0x2A1E1E),
                        new Color(0xE8A7A0), banana),
                new PetKind.Palette("Golden-bellied", new Color(0x8C5A2C), new Color(0xF0C66A), new Color(0x5E3A1C),
                        new Color(0x2A1A0E), new Color(0x1E1208), new Color(0x7A4214), new Color(0x2E1C0E),
                        new Color(0xD8A27C), banana),
                new PetKind.Palette("Black-capped", new Color(0xA67C52), new Color(0xEAD8B8), new Color(0x7A5634),
                        new Color(0x141010), new Color(0x261A10), new Color(0x5E3416), new Color(0x2A1C12),
                        new Color(0xCFA286), banana));
    }
}
