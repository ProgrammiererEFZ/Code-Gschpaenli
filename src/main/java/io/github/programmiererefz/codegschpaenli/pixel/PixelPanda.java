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
 * Original pixel art: a chunky giant panda. A round white body with black hind legs and a black band running over the
 * shoulders down into the front legs, a big round white head turned a little towards the viewer with round black ears,
 * slanted black eye patches with small shining eyes and a broad black nose. Standing it chews its way up a bamboo
 * stalk and blinks; it ambles along with a rolling, head-bobbing gait and bounds clumsily when running. It sits up
 * front-on, gnawing a bamboo stalk held across in both paws like a corn cob, sleeps sprawled flat on its belly,
 * tumbles head over heels as a roly-poly ball when falling and throws both arms up when picked up.
 * Palette slots: B the white fur, L the muzzle and brightest fur, A the shading on the white fur, G the black fur
 * (ears, eye patches, legs, shoulder band), Y the eye shine, N the nose, T and E the bamboo (green in every palette).
 */
final class PixelPanda {
    private PixelPanda() {}

    private static final int HEIGHT = 16;
    private static final String EMPTY = "....................";

    // ---- side view: the head (overlaid at column 9) and the torso, legs are added below ----

    private static final String[] HEAD = {
            ".OOO...OOO.",
            "OGGGOOOGGGO",
            "OGGOBBBOGGO",
            ".OBBBBBBBO.",
            "OBBBGGBGGBO",
            "OBBGYGBGYGO",
            "OBBGGBBBGGO",
            ".OBBBNNNBBO",
            "..OBBLNLLO.",
            "...OOOOOO..",
    };

    private static final String[] HEAD_BLINK = with(HEAD, 5, "OBBGGGBGGGO");

    /** Chewing: the mouth opens. */
    private static final String[] HEAD_CHEW = with(HEAD, 8, "..OBBLPLLO.");

    /** Torso from the back (row 0) to the belly; the head covers its right part. */
    private static final String[] TORSO = {
            "...OOOOOOO..........",
            "..OBBBBGGGG.........",
            ".OBBBBBGGGG.........",
            ".OBBBBBGGGGG........",
            "OBBBBBBBGGGGG.......",
            "OABBBBBBGGGGGO......",
            "OGGBBBBBGGGGGGO.....",
            "OGGGABBBBGGGGGO.....",
    };

    // ---- bamboo stalks hanging from the mouth, overlaid with the head (row 0 = the mouth row) ----

    private static final String[] STALK_LONG = {
            ".......T...",
            "........T..",
            ".........E.",
            ".........TT",
            "........T.T",
    };

    private static final String[] STALK_MID = {
            ".......T...",
            "........E..",
            "........TT.",
            ".......T.T.",
    };

    private static final String[] STALK_SHORT = {
            ".......T...",
            ".......TT..",
            "......T.T..",
    };

    private static final String[] STALK_LEAF = {
            ".......TT..",
    };

    // ---- legs: the bottom 3 or 4 rows (a 4th row lifts the body) ----

    private static final String[] LEGS_STAND = {
            ".OGGGOOOOOGGGGO.....",
            ".OGGGGO..OGGGGGO....",
            ".OOOOOO..OOOOOOO....",
    };

    private static final String[] LEGS_SPREAD = {
            "OGGGOOOOOOGGGGGO....",
            "OGGO.......OGGGGO...",
            "OOOO.......OOOOOO...",
    };

    private static final String[] LEGS_PASS = {
            ".OGGGOOOOOGGGGO.....",
            "..OGGGO...OGGGO.....",
            "..OGGGGO..OGGGGO....",
            "..OOOOOO..OOOOOO....",
    };

    private static final String[] LEGS_TOGETHER = {
            ".OOGGGOOOGGGGOO.....",
            "...OGGGGOGGGGO......",
            "...OOOOOOOOOOO......",
    };

    private static final String[] LEGS_KICK = {
            ".OGGGOOOOOGGGGO.....",
            "...OGGGO...OGGGO....",
            "...OGGGGO..OGGGGO...",
            "...OOOOOO..OOOOOO...",
    };

    private static final String[] LEGS_EXTEND = {
            "OGGGOOOOOOOGGGGGO...",
            "OGGO.........OGGGGO.",
            "OOO...........OOOOO.",
    };

    private static final String[] LEGS_TUCKED = {
            "OGGGGOOOOOOGGGGO....",
            ".OOOO......OOOO.....",
            EMPTY,
    };

    private static final String[] LEGS_GATHER = {
            ".OOOGGGOOGGGGOO.....",
            "....OGGGOGGGO.......",
            "....OOOOOOOOO.......",
    };

    private static final String[] LEGS_FLY = {
            "OGGGOOOOOOOGGGGGO...",
            "OOO..........OOOO...",
            EMPTY,
            EMPTY,
    };

    private static final String[] LEGS_LEAP = {
            "OGGGOOOOOOOGGGGO....",
            "OGGO........OGGGO...",
            "OGO..........OGGGO..",
            "OO............OOOO..",
    };

    // ---- side frames ----

    private static final String[] STAND = side(HEAD, 0, LEGS_STAND);
    private static final String[] STAND_BLINK = side(HEAD_BLINK, 0, LEGS_STAND);
    private static final String[] STAND_CHEW = side(HEAD_CHEW, 0, LEGS_STAND);
    private static final String[] MUNCH_LONG = stalk(HEAD, STALK_LONG);
    private static final String[] MUNCH_LONG_CHEW = stalk(HEAD_CHEW, STALK_LONG);
    private static final String[] MUNCH_MID = stalk(HEAD, STALK_MID);
    private static final String[] MUNCH_MID_CHEW = stalk(HEAD_CHEW, STALK_MID);
    private static final String[] MUNCH_SHORT = stalk(HEAD_BLINK, STALK_SHORT);
    private static final String[] MUNCH_SHORT_CHEW = stalk(HEAD_CHEW, STALK_SHORT);
    private static final String[] MUNCH_LEAF = stalk(HEAD, STALK_LEAF);

    private static final String[] WALK_1 = side(HEAD, 0, LEGS_SPREAD);
    private static final String[] WALK_2 = side(HEAD, 1, LEGS_PASS);
    private static final String[] WALK_3 = side(HEAD, 0, LEGS_TOGETHER);
    private static final String[] WALK_4 = side(HEAD, 1, LEGS_KICK);

    private static final String[] RUN_1 = side(HEAD, 1, LEGS_EXTEND);
    private static final String[] RUN_2 = side(HEAD, 0, LEGS_TUCKED);
    private static final String[] RUN_3 = side(HEAD, 1, LEGS_GATHER);
    private static final String[] RUN_4 = side(HEAD_BLINK, 0, LEGS_FLY);

    private static final String[] JUMP = side(HEAD, 0, LEGS_LEAP);

    // ---- front view: sitting up, gnawing a bamboo stalk held across in both paws ----

    private static final String[] SIT = {
            ".....OOO...OOO......",
            "....OGGGOOOGGGO.....",
            "....OGGOBBBOGGO.....",
            ".....OBBBBBBBO......",
            "....OBBGGBGGBBO.....",
            "....OBGYGBGYGBO.....",
            "....OBGGBBBGGBO.....",
            ".....OBBNNNBBO....TT",
            "..OGGGOBLNLBOGGGOTT.",
            ".OTTGGGTTETTTGGGTTTO",
            "..OGGGBBBBBBBBGGGO..",
            "..OGGBBBBBBBBBBGGO..",
            "..OGBBBBBBBBBBBBGO..",
            ".OGGGOBBBBBBBBOGGGO.",
            "OGGAGGOBBBBBBOGGAGGO",
            ".OOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_BLINK = with(SIT, 5, "....OBGGGBGGGBO.....");

    /** A bite: the stalk slides one pixel along, a leaf bit in the mouth. */
    private static final String[] SIT_GNAW_A = with(with(with(SIT, 7, ".....OBBNNNBBO...TT."), 8,
            "..OGGGOBLTLBOGGGOT.."), 9, "OTTTGGGTETTTTGGGTTO.");

    private static final String[] SIT_GNAW_B = with(SIT, 8, "..OGGGOBLPLBOGGGOTT.");

    // ---- sleeping sprawled flat on its belly, chin on the ground, eyes shut ----

    private static final String[] SLEEP_BODY = {
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            EMPTY,
            "...OOOOOOO..........",
            "..OBBBBGGGG.........",
            ".OBBBBBGGGG.........",
            "OABBBBBGGGG.........",
            "OGGABBBGGGGG........",
            "GGGOAABGGGGGG.......",
            "OOOOOOOOOOOOO.......",
    };

    private static final String[] SLEEP_A = over(SLEEP_BODY, HEAD_BLINK, 9, 6);

    private static final String[] SLEEP_B = breathe(SLEEP_A, 12);

    // ---- falling: curled into a roly-poly ball, tumbling head over heels ----

    private static final String[] BALL = {
            "...OOOOOO...",
            "..OBBBBBBOO.",
            ".OBBBBBBBGGO",
            "OBBBBBBBBGGO",
            "OBBBBBBOBBBO",
            "OABBBBOBBGYO",
            "OABBBBOBBGGO",
            "OGGABBOBBNBO",
            "OGGGBBBOOOO.",
            ".OGGGGGGGGO.",
            "..OGGGGGGO..",
            "...OOOOOO...",
    };

    private static final String[] FALL_1 = over(blank(), BALL, 4, 4);
    private static final String[] FALL_2 = over(blank(), rotate(BALL), 4, 4);
    private static final String[] FALL_3 = over(blank(), rotate(rotate(BALL)), 4, 4);
    private static final String[] FALL_4 = over(blank(), rotate(rotate(rotate(BALL))), 4, 4);

    // ---- picked up: front view, both arms thrown up, legs dangling ----

    private static final String[] HELD_A = {
            ".....OOO...OOO......",
            "....OGGGOOOGGGO.....",
            "....OGGOBBBOGGO.....",
            ".....OBBBBBBBO......",
            ".OO.OBBGGBGGBBO.OO..",
            "OGGOOBGYGBGYGBOOGGO.",
            "OGGOOBGGBBBGGBOOGGO.",
            "OGGO.OBBNNNBBO.OGGO.",
            ".OGGGGOBLNLBOGGGGO..",
            "..OGGGOOOOOOOGGGO...",
            "...OGGBBBBBBBGGO....",
            "...OBBBBBBBBBBBO....",
            "...OABBBBBBBBBAO....",
            "....OGGOOOOOGGO.....",
            "....OGGO...OGGO.....",
            "....OOOO...OOOO.....",
    };

    private static final String[] HELD_B = with(with(with(with(HELD_A, 5, "OGGOOBGGGBGGGBOOGGO."), 13,
            "...OGGGOOOOOGGGO...."), 14, "..OGGO.......OGGO..."), 15, "..OOO.........OOO...");

    static final PixelSheet SHEET = PixelSheet.builder(20, HEIGHT)
            .anim(Pose.STAND, 2.5, STAND, STAND, STAND_BLINK, STAND, MUNCH_LONG, MUNCH_LONG_CHEW, MUNCH_LONG,
                    MUNCH_MID_CHEW, MUNCH_MID, MUNCH_SHORT_CHEW, MUNCH_SHORT, MUNCH_LEAF, STAND_CHEW, STAND,
                    STAND_CHEW, STAND, STAND, STAND_BLINK, STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.5, SIT, SIT_GNAW_A, SIT_GNAW_B, SIT, SIT_GNAW_A, SIT_GNAW_B, SIT, SIT_BLINK, SIT,
                    SIT)
            .anim(Pose.SLEEP, 0.7, SLEEP_A, SLEEP_A, SLEEP_B, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP)
            .anim(Pose.FALL, 8, FALL_1, FALL_2, FALL_3, FALL_4)
            .anim(Pose.HELD, 3, HELD_A, HELD_B)
            .build();

    private static final Color BAMBOO = new Color(0x8CC461);
    private static final Color BAMBOO_NODE = new Color(0x4F8A3C);

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, white fur, muzzle, black fur, bamboo node, outline, eye shine, nose, fur shading, bamboo
                new PetKind.Palette("Classic", new Color(0xF4F2EC), new Color(0xFFFFFF), new Color(0x37353D),
                        BAMBOO_NODE, new Color(0x111114), new Color(0xFFFFFF), new Color(0x141417),
                        new Color(0xD2CEC6), BAMBOO),
                new PetKind.Palette("Qinling", new Color(0xEFE6DA), new Color(0xFBF6EE), new Color(0x6E4B37),
                        BAMBOO_NODE, new Color(0x2B1C14), new Color(0xFFF8EE), new Color(0x3A2519),
                        new Color(0xD3C3AF), BAMBOO),
                new PetKind.Palette("Sleepy cream", new Color(0xF8EDD3), new Color(0xFFF8E8), new Color(0x8C7E72),
                        BAMBOO_NODE, new Color(0x54473D), new Color(0xFFFFFF), new Color(0x54473D),
                        new Color(0xE5D3B0), BAMBOO),
                new PetKind.Palette("Albino", new Color(0xFFFCF7), new Color(0xFFFFFF), new Color(0xD9C9BA),
                        BAMBOO_NODE, new Color(0x7A6C63), new Color(0xD9475A), new Color(0xD9A3A8),
                        new Color(0xE6DDD3), BAMBOO));
    }

    // ---- helpers ----

    /** A side frame: torso and legs, with the head overlaid (dropped {@code headDrop} rows for a bob). */
    private static String[] side(String[] head, int headDrop, String[] legs) {
        String[] frame = stack(TORSO, legs);
        int back = HEIGHT - legs.length - TORSO.length;
        return over(frame, head, 9, back - 4 + headDrop);
    }

    /** A standing frame with a bamboo stalk hanging from the mouth. */
    private static String[] stalk(String[] head, String[] stalk) {
        return over(side(head, 0, LEGS_STAND), stalk, 9, HEIGHT - LEGS_STAND.length - TORSO.length - 4 + 8);
    }

    /** A copy of {@code rows} with one row replaced. */
    private static String[] with(String[] rows, int index, String row) {
        String[] copy = rows.clone();
        copy[index] = row;
        return copy;
    }

    /** Body rows followed by leg rows, padded with empty rows on top to the sheet height. */
    private static String[] stack(String[] top, String[] bottom) {
        List<String> rows = new ArrayList<>(List.of(top));
        rows.addAll(List.of(bottom));
        while (rows.size() < HEIGHT) rows.add(0, EMPTY);
        return rows.toArray(String[]::new);
    }

    /** A copy of {@code base} with the non-transparent pixels of {@code part} drawn on top at (x, y). */
    private static String[] over(String[] base, String[] part, int x, int y) {
        String[] out = base.clone();
        for (int j = 0; j < part.length; j++) {
            int row = y + j;
            if (row < 0 || row >= out.length) continue;
            char[] chars = out[row].toCharArray();
            for (int i = 0; i < part[j].length(); i++) {
                char c = part[j].charAt(i);
                if (c != '.' && x + i >= 0 && x + i < chars.length) chars[x + i] = c;
            }
            out[row] = new String(chars);
        }
        return out;
    }

    private static String[] blank() {
        String[] rows = new String[HEIGHT];
        Arrays.fill(rows, EMPTY);
        return rows;
    }

    /** The square {@code rows} turned a quarter clockwise: a forward roll for a pet facing right. */
    private static String[] rotate(String[] rows) {
        int n = rows.length;
        String[] out = new String[n];
        for (int y = 0; y < n; y++) {
            StringBuilder sb = new StringBuilder();
            for (int x = 0; x < n; x++) sb.append(rows[n - 1 - x].charAt(y));
            out[y] = sb.toString();
        }
        return out;
    }

    /** An in-breath: everything above {@code row} moves up one row, that row is doubled. */
    private static String[] breathe(String[] rows, int row) {
        List<String> list = new ArrayList<>(List.of(rows));
        list.remove(0);
        list.add(row - 1, list.get(row - 1));
        return list.toArray(String[]::new);
    }
}
