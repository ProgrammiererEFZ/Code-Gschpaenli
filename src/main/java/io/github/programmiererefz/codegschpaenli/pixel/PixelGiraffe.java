// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Original pixel art: a giraffe calf. The neck reaches diagonally up and forward so the head fits the frame; two small
 * ossicones with dark tufts (T), big sideways ears (E), a lashed eye, a light muzzle (L), a short dark mane (T), a
 * patch lattice (A patches between B lines), long thin legs (G) on dark hooves (K) and a tail with a dark tuft (T).
 */
final class PixelGiraffe {
    private PixelGiraffe() {}

    /** Glues row blocks (head with neck, body, legs) into one frame. */
    private static String[] rows(String[]... parts) {
        List<String> all = new ArrayList<>();
        for (String[] p : parts) all.addAll(List.of(p));
        return all.toArray(new String[0]);
    }

    /** The head pulled back a pixel on a more upright neck: the top {@code n} rows shift one column left. */
    private static String[] swayed(String[] head, int n) {
        String[] out = head.clone();
        for (int i = 0; i < n; i++) out[i] = head[i].substring(1) + ".";
        return out;
    }

    /** The head and neck dipped one row: the neck pumps down (the lowest neck row drops out). */
    private static String[] lowered(String[] head) {
        String[] out = new String[head.length];
        out[0] = BLANK[0];
        System.arraycopy(head, 0, out, 1, head.length - 1);
        return out;
    }

    private static final String[] BLANK = {"...................."};

    // ---- head with neck: rows 0-7 ----

    private static final String[] HEAD = {
            "..............T.T...",
            ".............OBOBO..",
            "..........OOOBBBOBO.",
            ".........OEEOABYBBBO",
            "..........OOBBBBLLLN",
            "..........OTBAOOOOO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    /** Chewing: the lower lip drops. */
    private static final String[] HEAD_CHEW = {
            "..............T.T...",
            ".............OBOBO..",
            "..........OOOBBBOBO.",
            ".........OEEOABYBBBO",
            "..........OOBBBBLLLN",
            "..........OTBAOOOLO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    /** Ear flick: the ear swivels up. */
    private static final String[] HEAD_FLICK = {
            "..............T.T...",
            "..........OO.OBOBO..",
            ".........OEEOBBBOBO.",
            "..........OOOABYBBBO",
            "...........OBBBBLLLN",
            "..........OTBAOOOOO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    private static final String[] HEAD_BLINK = {
            "..............T.T...",
            ".............OBOBO..",
            "..........OOOBBBOBO.",
            ".........OEEOABOBBBO",
            "..........OOBBBBLLLN",
            "..........OTBAOOOOO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    /** Startled (falling): eye wide, mouth open, ear up. */
    private static final String[] HEAD_FALL = {
            "..............T.T...",
            "..........OO.OBOBO..",
            ".........OEEOBBWOBO.",
            "..........OOOAWYBBBO",
            "...........OBBBBLLLN",
            "..........OTBAOOOKO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    /** Held: ear drooping, heavy-lidded look. */
    private static final String[] HEAD_HELD = {
            "..............T.T...",
            ".............OBOBO..",
            "............OBBOOBO.",
            ".........OOOOABYBBBO",
            "........OEEOBBBBLLLN",
            ".........OOTBAOOOOO.",
            ".........OTABO......",
            "........OTBAAO......"
    };

    // ---- body: rows 8-10 (back line with the neck base, patch lattice) ----

    /** Tail hanging from the rump. */
    private static final String[] BODY = {
            "..OOOOOOTBBBBO......",
            ".OBAABAABBAABLO.....",
            "OOAABAABAABBLLO....."
    };

    /** Tail streaming out behind (run, jump, fall). */
    private static final String[] BODY_OUT = {
            "TOOOOOOOTBBBBO......",
            ".OBAABAABBAABLO.....",
            ".OAABAABAABBLLO....."
    };

    // ---- legs: rows 11-15 (G legs, K hooves; the hanging tail tuft at the left) ----

    private static final String[] LEGS = {
            "O.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "..OKOOKO.OKOOKO....."
    };

    /** Tail swish: the tuft flicks up. */
    private static final String[] LEGS_SWISH = {
            "T.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "..OKOOKO.OKOOKO....."
    };

    /** Pacing: both near legs reach forward, both far legs back. */
    private static final String[] LEGS_PACE_A = {
            "O.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "TOGO..OGOGO..OGO....",
            ".OGO..OGOGO..OGO....",
            ".OKO..OKOKO..OKO...."
    };

    /** Passing: both near hooves lifted. */
    private static final String[] LEGS_PASS_NEAR = {
            "O.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "..OGOOKO.OGOOKO.....",
            "..OKO....OKO........"
    };

    /** Pacing: both near legs swing back. */
    private static final String[] LEGS_PACE_B = {
            "O.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "T.OGOGO..OGOGO......",
            "..OGOGO..OGOGO......",
            "..OKOKO..OKOKO......"
    };

    /** Passing: both far hooves lifted. */
    private static final String[] LEGS_PASS_FAR = {
            "O.OGOOGOOOGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "T.OGOOGO.OGOOGO.....",
            "..OKOOGO.OKOOGO.....",
            ".....OKO....OKO....."
    };

    /** Gallop, extended: hind legs far back, front legs far forward. */
    private static final String[] LEGS_REACH = {
            "..OGOOGOOOGOOGO.....",
            ".OGOOGO...OGOOGO....",
            "OGOOGO.....OGOOGO...",
            "OGOOGO.....OGOOGO...",
            "OKOOKO.....OKOOKO..."
    };

    /** Gallop, gathered: all four legs bunched under the belly. */
    private static final String[] LEGS_GATHER = {
            "..OGOOGOOOGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "...OGOOGOGOOGO......",
            "...OGOOGOGOOGO......",
            "...OKOOKOKOOKO......"
    };

    /** Gallop: front legs land, hind legs swing through. */
    private static final String[] LEGS_LAND = {
            "..OGOOGOOOGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "...OGOOGOOGOOGO.....",
            "....OGOOGOGOOGO.....",
            "....OKOOKOKOOKO....."
    };

    /** Gallop: hind legs land, front legs push off behind. */
    private static final String[] LEGS_PUSH = {
            "..OGOOGOOOGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "..OGOOGOOGOOGO......",
            "..OGOOGOGOOGO.......",
            "..OKOOKOKOOKO......."
    };

    /** Leap: hind legs stretched back, front legs folded. */
    private static final String[] LEGS_LEAP = {
            "..OGOOGOOOGOOGO.....",
            ".OGOOGO...OGOOGO....",
            "OGOOGO...OKOOKO.....",
            "OGOOGO..............",
            "OKOOKO.............."
    };

    /** Flailing: legs splayed every which way. */
    private static final String[] LEGS_SPLAY = {
            "..OGOOGOOOGOOGO.....",
            ".OGO.OGO.OGO.OGO....",
            "OGO...OGOGO...OGO...",
            "OKO...OKOKO...OKO...",
            "...................."
    };

    /** Flailing: knees knocking together. */
    private static final String[] LEGS_KNOCK = {
            "..OGOOGOOOGOOGO.....",
            "..OGOOGO.OGOOGO.....",
            "...OGOGO..OGOGO.....",
            "...OKOKO..OKOKO.....",
            "...................."
    };

    // ---- lying with the legs folded under: rows 11-15 ----

    private static final String[] LYING = {
            "..OOOOOOTBBBBO......",
            ".OBAABAABBAABLO.....",
            "OOAABAABAABBLLO.....",
            "TOBBBLLLLLLLLOGGKO..",
            ".OOOOOOOOOOOOOOOOO.."
    };

    private static final String[] STAND_1 = rows(HEAD, BODY, LEGS);
    private static final String[] STAND_CHEW = rows(HEAD_CHEW, BODY, LEGS);
    private static final String[] STAND_FLICK = rows(HEAD_FLICK, BODY, LEGS);
    private static final String[] STAND_BLINK = rows(HEAD_BLINK, BODY, LEGS);
    private static final String[] STAND_SWISH = rows(HEAD, BODY, LEGS_SWISH);
    private static final String[] STAND_SWAY = rows(swayed(HEAD, 6), BODY, LEGS);

    /** Wobbly pacing walk: the near legs move together, then the far legs; the head bobs back on the passing steps. */
    private static final String[] WALK_1 = rows(HEAD, BODY, LEGS_PACE_A);
    private static final String[] WALK_2 = rows(swayed(HEAD, 6), BODY, LEGS_PASS_NEAR);
    private static final String[] WALK_3 = rows(HEAD, BODY, LEGS_PACE_B);
    private static final String[] WALK_4 = rows(swayed(HEAD, 6), BODY, LEGS_PASS_FAR);

    /** Gangly gallop; the neck pumps down as the legs reach and up as they gather. */
    private static final String[] RUN_1 = rows(lowered(HEAD_FLICK), BODY_OUT, LEGS_REACH);
    private static final String[] RUN_2 = rows(HEAD_FLICK, BODY_OUT, LEGS_GATHER);
    private static final String[] RUN_3 = rows(HEAD_FLICK, BODY_OUT, LEGS_LAND);
    private static final String[] RUN_4 = rows(lowered(HEAD_FLICK), BODY_OUT, LEGS_PUSH);

    /** Lying down with the legs folded, the neck drawn back upright. */
    private static final String[] SIT_1 = rows(BLANK, BLANK, BLANK, swayed(HEAD, 6), LYING);
    private static final String[] SIT_2 = rows(BLANK, BLANK, BLANK, swayed(HEAD_CHEW, 6), LYING);
    private static final String[] SIT_3 = rows(BLANK, BLANK, BLANK, swayed(HEAD_BLINK, 6), LYING);
    private static final String[] SIT_4 = rows(BLANK, BLANK, BLANK, swayed(HEAD_FLICK, 6), LYING);

    /** Asleep the way giraffes do it: the neck looped back, the head resting on the rump, ear laid back, eye shut. */
    private static final String[] SLEEP_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..T.T..OOOO.........",
            ".OBOBOOBBABO........",
            "OBBBBOEEOOBBO.......",
            "NLBOOBBO.OBBO.......",
            "OLLLBBBO.OBABO......",
            "OOOOOOOOTBBBBO......",
            ".OBAABAABBAABLO.....",
            "OOAABAABAABBLLO.....",
            "TOBBBLLLLLLLLOGGKO..",
            ".OOOOOOOOOOOOOOOOO.."
    };

    /** Breathing in: the back rises a pixel. */
    private static final String[] SLEEP_2 = rows(Arrays.copyOfRange(SLEEP_1, 1, 13), Arrays.copyOfRange(SLEEP_1, 12, 16));

    private static final String[] JUMP_1 = rows(HEAD_FLICK, BODY_OUT, LEGS_LEAP);

    private static final String[] FALL_1 = rows(HEAD_FALL, BODY_OUT, LEGS_SPLAY);
    private static final String[] FALL_2 = rows(HEAD_FALL, BODY_OUT, LEGS_KNOCK);

    private static final String[] HELD_1 = rows(HEAD_HELD, BODY, LEGS);
    private static final String[] HELD_2 = rows(HEAD_HELD, BODY, LEGS_PACE_A);

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 3,
                    STAND_1, STAND_CHEW, STAND_1, STAND_CHEW, STAND_1, STAND_FLICK, STAND_1, STAND_BLINK,
                    STAND_SWISH, STAND_CHEW, STAND_SWAY, STAND_SWAY, STAND_1, STAND_CHEW, STAND_1, STAND_BLINK)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2, SIT_1, SIT_2, SIT_1, SIT_2, SIT_1, SIT_3, SIT_1, SIT_4)
            .anim(Pose.SLEEP, 1.2, SLEEP_1, SLEEP_2)
            .anim(Pose.JUMP, 1, JUMP_1)
            .anim(Pose.FALL, 6, FALL_1, FALL_2)
            .anim(Pose.HELD, 4, HELD_1, HELD_2)
            .build();

    // Palette(name, body B (lines between patches), belly L, leg G, ear E, outline O, eye Y, nose N, accent A (patches),
    // tailTip T (ossicone tufts, mane, tail tuft))
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Classic", new Color(0xE8C08A), new Color(0xF8EBD3), new Color(0xEFD3A8), new Color(0xF2C9A8), new Color(0x5A3418), new Color(0x1E120A), new Color(0x6B4428), new Color(0xB06A2E), new Color(0x4A2A14)),
                new PetKind.Palette("Reticulated", new Color(0xFFF6E8), new Color(0xFFFAF2), new Color(0xF6EAD6), new Color(0xF4CDB4), new Color(0x4E2410), new Color(0x1A0C06), new Color(0x5E3220), new Color(0xB4471C), new Color(0x2E1408)),
                new PetKind.Palette("Masai", new Color(0xD9B07C), new Color(0xF0DEC0), new Color(0xDDBE92), new Color(0xE8C29E), new Color(0x3A200E), new Color(0x140A04), new Color(0x4A2C18), new Color(0x5C3018), new Color(0x22120A)),
                new PetKind.Palette("Pale", new Color(0xFBF5EA), new Color(0xFFFFFF), new Color(0xF3ECE0), new Color(0xF4C4C0), new Color(0xA08C76), new Color(0x3A2E2A), new Color(0xD8A39C), new Color(0xEEDFC6), new Color(0xC9B79C))
        );
    }
}
