// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/**
 * Original pixel art: a leggy zebra foal with bold stripes, an upright brush mane, big ears and a dark muzzle. Slots:
 * B coat, A stripe core, L stripe edge (dark for bold stripes, softer for fuzzy foal stripes, coat-coloured for thin
 * stripes), E shaded coat (far legs, inside of the ears), T mane, ear tips and tail tuft, G hooves, Y eye, N muzzle.
 */
final class PixelZebra {
    private PixelZebra() {}

    /** Glues row blocks (head, body, legs) into one frame. */
    private static String[] rows(String[]... parts) {
        List<String> all = new ArrayList<>();
        for (String[] p : parts) all.addAll(List.of(p));
        return all.toArray(new String[0]);
    }

    // ---- heads: rows 0-6 (head, neck and the upright mane) ----

    private static final String[] HEAD = {
            ".............O.OO...",
            "..........O.OTOTTO..",
            "........OOTBOBOEBO..",
            ".......OTTBALBBBBBO.",
            ".......OTBBBALBBYBBO",
            "......OTTBALBALBBNNO",
            ".....OOTBBBALBALBNNO"
    };

    /** The near ear swivels forward. */
    private static final String[] HEAD_EAR = {
            ".............O......",
            "..........O.OTO.OO..",
            "........OOTBOBOETTO.",
            ".......OTTBALBBBBBO.",
            ".......OTBBBALBBYBBO",
            "......OTTBALBALBBNNO",
            ".....OOTBBBALBALBNNO"
    };

    private static final String[] HEAD_BLINK = {
            ".............O.OO...",
            "..........O.OTOTTO..",
            "........OOTBOBOEBO..",
            ".......OTTBALBBBBBO.",
            ".......OTBBBALBOOBBO",
            "......OTTBALBALBBNNO",
            ".....OOTBBBALBALBNNO"
    };

    /** Falling: eye wide, tail flung up behind. */
    private static final String[] HEAD_FALL = {
            ".............O.OO...",
            "..........O.OTOTTO..",
            "........OOTBOBOEBO..",
            ".......OTTBALBBBYBO.",
            ".......OTBBBALBBYBBO",
            "TT....OTTBALBALBBNNO",
            "OTO..OOTBBBALBALBNNO"
    };

    // ---- bodies: rows 7-10 ----

    private static final String[] BODY = {
            "...OOTTBALBBALOOOOO.",
            ".OOBALBBALBBALBBO...",
            "OBOBALBBALBBALBBO...",
            "OAOBALBBALBBALBBO..."
    };

    /** Tail flicked: the tuft swings up and out. */
    private static final String[] BODY_SWISH = {
            "...OOTTBALBBALOOOOO.",
            ".OOBALBBALBBALBBO...",
            "OBOBALBBALBBALBBO...",
            "TAOBALBBALBBALBBO..."
    };

    /** Galloping: tail streams straight back. */
    private static final String[] BODY_RUN = {
            "OO.OOTTBALBBALOOOOO.",
            "TBOBALBBALBBALBBO...",
            "OOOBALBBALBBALBBO...",
            "..OBALBBALBBALBBO..."
    };

    private static final String[] BODY_RUN_2 = {
            "...OOTTBALBBALOOOOO.",
            "OOOBALBBALBBALBBO...",
            "TBOBALBBALBBALBBO...",
            "OOOBALBBALBBALBBO..."
    };

    /** Tail flung up (row 7 carries the tail's base; HEAD_FALL draws its tuft). */
    private static final String[] BODY_UP = {
            "OBOOOTTBALBBALOOOOO.",
            ".OOBALBBALBBALBBO...",
            "..OBALBBALBBALBBO...",
            "..OBALBBALBBALBBO..."
    };

    // ---- legs: rows 11-15 (near legs two pixels wide, far legs one, striped crosswise) ----

    private static final String[] LEGS = {
            "OTOBBOEOOOOOEOBBO...",
            "TTOAAOAO...OAOAAO...",
            ".OOBBOEO...OEOBBO...",
            "..OAAOAO...OAOAAO...",
            "..OGGOGO...OGOGGO..."
    };

    private static final String[] LEGS_SWISH = {
            "TTOBBOEOOOOOEOBBO...",
            "OOOAAOAO...OAOAAO...",
            "..OBBOEO...OEOBBO...",
            "..OAAOAO...OAOAAO...",
            "..OGGOGO...OGOGGO..."
    };

    /** Walking: near legs spread (hind back, front reaching). */
    private static final String[] LEGS_WALK_1 = {
            "OTOBBOEOOOOOEOBBO...",
            "TTOAAOAO...OAOAAO...",
            ".OBBOOEO...OEOOBBO..",
            ".OAAOOAO...OAOOAAO..",
            ".OGGOOGO...OGOOGGO.."
    };

    /** Walking: near legs drawn together, far legs spread. */
    private static final String[] LEGS_WALK_3 = {
            "OTOBBOEOOOOOEOBBO...",
            "TTOAAOAO...OAOAAO...",
            ".OEOBBO.....OBBOEO..",
            ".OAOAAO.....OAAOAO..",
            ".OGOGGO.....OGGOGO.."
    };

    /** Gallop, stretched out: hind legs flung back, front legs reaching. */
    private static final String[] LEGS_RUN_1 = {
            "..OBBOEOOOOOEOBBO...",
            ".OAAOAO.....OAOAAO..",
            "OBBOEO.......OEOBBO.",
            "GGOGO.........OGOGGO",
            "...................."
    };

    /** Gallop, gathered: all four hooves bunched under the belly. */
    private static final String[] LEGS_RUN_2 = {
            "..OBBOEOOOOOEOBBO...",
            "...OAAOAO.OAOAAO....",
            "....OBBOEOEOBBO.....",
            "....OGGO...OGGO.....",
            "...................."
    };

    /** Gallop, landing on the front legs while the hind legs swing under. */
    private static final String[] LEGS_RUN_3 = {
            "..OBBOEOOOOOEOBBO...",
            "...OAAOAO..OAOAAO...",
            "....OBBOEO.OEOBBO...",
            ".....OGGOGOOAOAAO...",
            "...........OGOGGO..."
    };

    /** Gallop, pushing off the hind legs, front hooves tucked up. */
    private static final String[] LEGS_RUN_4 = {
            "..OBBOEOOOOOEOBBO...",
            ".OAAOAO....OAOOAAO..",
            "OBBOEO......OEOGGO..",
            "OAAOAO.......OGO....",
            "OGGOGO.............."
    };

    /** A little buck: hind legs kicked out behind, front legs planted. */
    private static final String[] LEGS_BUCK = {
            "..OBBOEOOOOOEOBBO...",
            "OAAOAO.....OAOAAO...",
            "GGOGO......OEOBBO...",
            "...........OAOAAO...",
            "...........OGOGGO..."
    };

    private static final String[] STAND_1 = rows(HEAD, BODY, LEGS);
    private static final String[] STAND_2 = rows(HEAD_EAR, BODY, LEGS);
    private static final String[] STAND_3 = rows(HEAD, BODY_SWISH, LEGS_SWISH);
    private static final String[] STAND_4 = rows(HEAD_BLINK, BODY, LEGS);

    private static final String[] WALK_1 = rows(HEAD, BODY, LEGS_WALK_1);
    private static final String[] WALK_2 = rows(HEAD_EAR, BODY, LEGS);
    private static final String[] WALK_3 = rows(HEAD, BODY_SWISH, LEGS_WALK_3);
    private static final String[] WALK_4 = rows(HEAD_EAR, BODY_SWISH, LEGS_SWISH);

    private static final String[] RUN_1 = rows(HEAD, BODY_RUN, LEGS_RUN_1);
    private static final String[] RUN_2 = rows(HEAD_EAR, BODY_RUN_2, LEGS_RUN_2);
    private static final String[] RUN_3 = rows(HEAD, BODY_RUN, LEGS_RUN_3);
    private static final String[] RUN_4 = rows(HEAD_EAR, BODY_RUN_2, LEGS_RUN_4);

    /** Lying down, legs folded under, a striped hind leg and a front hoof showing, tail tuft on the ground. */
    private static final String[] SIT_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            ".............O.OO...",
            "..........O.OTOTTO..",
            "........OOTBOBOEBO..",
            ".......OTTBALBBBBBO.",
            ".......OTBBBALBBYBBO",
            "......OTTBALBALBBNNO",
            ".....OOTBBBALBALBNNO",
            "..OOOTTBALBBALOOOOO.",
            ".OBBALBBALBBALBBO...",
            "OBBBALBBALBBALBBO...",
            "OABAGOBBBBBOABAGO...",
            "TTOOOOOOOOOOOOOOO..."
    };

    private static final String[] SIT_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            ".............O......",
            "..........O.OTO.OO..",
            "........OOTBOBOETTO.",
            ".......OTTBALBBBBBO.",
            ".......OTBBBALBOOBBO",
            "......OTTBALBALBBNNO",
            ".....OOTBBBALBALBNNO",
            "..OOOTTBALBBALOOOOO.",
            ".OBBALBBALBBALBBO...",
            "OBBBALBBALBBALBBO...",
            "OABAGOBBBBBOABAGO...",
            "TTOOOOOOOOOOOOOOO..."
    };

    /** Lying down with the head lowered to rest on the ground, eyes shut. */
    private static final String[] SLEEP_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".............O.OO...",
            "..........O.OTOTTO..",
            "........OOTBOBOEBO..",
            "..OOOOOOTTBALBBBBBO.",
            ".OBBALBOTBBBALBOOBBO",
            "OBBBALOTTBALBALBBNNO",
            "OABAGOOTBBBALBALBNNO",
            "TTOOOOOOOOOOOOOOOOO."
    };

    /** Breathing in: the back rises. */
    private static final String[] SLEEP_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".............O.OO...",
            "..........O.OTOTTO..",
            "...OOOO.OOTBOBOEBO..",
            "..OBALBOTTBALBBBBBO.",
            ".OBBALBOTBBBALBOOBBO",
            "OBBBALOTTBALBALBBNNO",
            "OABAGOOTBBBALBALBNNO",
            "TTOOOOOOOOOOOOOOOOO."
    };

    private static final String[] JUMP_1 = rows(HEAD_EAR, BODY_RUN, LEGS_BUCK);

    private static final String[] FALL_1 = rows(HEAD_FALL, BODY_UP, LEGS_RUN_1);
    private static final String[] FALL_2 = rows(HEAD_FALL, BODY_UP, LEGS_WALK_1);

    private static final String[] HELD_1 = rows(HEAD_EAR, BODY, LEGS);
    private static final String[] HELD_2 = rows(HEAD_BLINK, BODY_SWISH, LEGS_WALK_3);

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_1, STAND_2, STAND_1, STAND_3, STAND_1, STAND_1, STAND_4, STAND_1)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2, SIT_1, SIT_1, SIT_1, SIT_2)
            .anim(Pose.SLEEP, 1.2, SLEEP_1, SLEEP_2)
            .anim(Pose.JUMP, 1, JUMP_1)
            .anim(Pose.FALL, 6, FALL_1, FALL_2)
            .anim(Pose.HELD, 4, HELD_1, HELD_2)
            .build();

    // Palette(name, body B, belly L, leg G, ear E, outline O, eye Y, nose N, accent A, tailTip T)
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Classic", c(0xF4F3EE), c(0x3B3941), c(0x2A2629), c(0xC9C6CE), c(0x111114), c(0x0B090C), c(0x221F25), c(0x302E36), c(0x27252C)),
                new PetKind.Palette("Brown foal", c(0xF2E8D6), c(0x8E6A4C), c(0x3A2B20), c(0xD5C4AA), c(0x3A2618), c(0x1E130C), c(0x4C3526), c(0x6A462D), c(0x4E3423)),
                new PetKind.Palette("Golden", c(0xFFF5DC), c(0xDDB065), c(0x9C6E3E), c(0xEAD7AE), c(0x7C5322), c(0x4A2A14), c(0xC48A5E), c(0xC98E3A), c(0xB07A34)),
                new PetKind.Palette("Grevy's", c(0xF7F6F2), c(0xF7F6F2), c(0x2A2629), c(0xCFCDD3), c(0x111114), c(0x0B090C), c(0x6B4A36), c(0x302E36), c(0x27252C))
        );
    }

    private static Color c(int rgb) {
        return new Color(rgb);
    }
}
