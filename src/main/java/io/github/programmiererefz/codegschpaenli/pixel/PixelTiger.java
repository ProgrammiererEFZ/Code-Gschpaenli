// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;
import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: tiger cub. A chubby cub with an oversized round head, fluffy white cheek ruffs, white brows,
 * muzzle and chin (L), bold dark stripes (A) on the forehead, cheeks, flanks and tail, round dark ears with a white spot
 * on the back, big paws (G) and a ringed tail with a dark tip (T). Its signature idle is a tiny "rawr".
 *
 * <p>Frames are assembled from parts: a body, legs, a tail and a head are drawn over each other, so the head can sit
 * higher or lower and the legs can change without redrawing the whole cub.</p>
 */
final class PixelTiger {
    private PixelTiger() {}

    private static final int W = 20;
    private static final int H = 16;

    // ---- heads (13 x 9) --------------------------------------------------------------------------------------------

    private static final String[] HEAD = {
            "..OOO...OOO..",
            ".OALAOOOALAO.",
            ".OAABBABBAAO.",
            ".OBLLBABLLBO.",
            ".OBYKBBBYKBO.",
            ".OABLLNLLBAO.",
            "OLALLLOLLLALO",
            ".OLLLLLLLLLO.",
            "..OOOOOOOOO..",
    };

    private static final String[] HEAD_BLINK = with(HEAD, 4, ".OBOOBBBOOBO.");

    /** Drawing breath for the "rawr": mouth just opening. */
    private static final String[] HEAD_ROAR_IN = with(HEAD, 6, "OLALLLKLLLALO");

    /** The tiny "rawr": mouth wide open, little fangs and tongue. */
    private static final String[] HEAD_ROAR = with(with(HEAD, 6, "OLALLWKWLLALO"), 7, ".OLLLKPKLLLO.");

    /** Pouncing: eyes locked on, mouth open. */
    private static final String[] HEAD_POUNCE = HEAD_ROAR;

    /** Falling: wide eyes, small open mouth. */
    private static final String[] HEAD_SCARED = with(with(HEAD, 4, ".OBWKBBBWKBO."), 6, "OLALLLKLLLALO");

    private static final String[] HEAD_SLEEP = HEAD_BLINK;

    // ---- body (rows 0..3 below the back line; the head covers its front) -------------------------------------------

    private static final String[] BODY = {
            "..OOOOOOO...........",
            "..OBAABAAB..........",
            ".OBBABBABBABLLLLO...",
            ".OBABBABBABLLLLLO...",
    };

    // ---- tails (drawn at the rump; the last row meets the body's second row) ----------------------------------------

    private static final String[] TAIL_UP = {
            ".OO.",
            "OTTO",
            "OTO.",
            "OAO.",
            "OBO.",
            "OAOO",
            "OBO.",
    };

    private static final String[] TAIL_FLICK = {
            "..OO.",
            ".OTTO",
            ".OTO.",
            "OAO..",
            "OBO..",
            "OAOO.",
            "OBO..",
    };

    /** Streaming out behind while bounding. */
    private static final String[] TAIL_BACK = {
            "......",
            "......",
            "OO....",
            "OTO...",
            "OTO...",
            ".OAO..",
            "..OBO.",
            "......",
    };

    // ---- legs (four rows below the body; the first row also holds the belly) ----------------------------------------

    private static final String[] LEGS_STAND = {
            ".OAAGOLLLLLLOGGGO...",
            ".OGGGOOOOOOOOGGGO...",
            ".OGGGGO.....OGGGGO..",
            ".OOOOOO.....OOOOOO..",
    };

    /** Hind paw pushed back, forepaw reaching. */
    private static final String[] LEGS_SPREAD = {
            ".OAAGOLLLLLLOGGGO...",
            "OGGGOOOOOOOOOOGGGO..",
            "OGGGGO.......OGGGGO.",
            "OOOOOO.......OOOOOO.",
    };

    /** Paws gathered under the belly. */
    private static final String[] LEGS_GATHER = {
            ".OAAGOLLLLLLOGGGO...",
            "..OGGGOOOOOOGGGO....",
            "..OGGGGO...OGGGGO...",
            "..OOOOOO...OOOOOO...",
    };

    /** Passing: straight legs under a raised body (five rows). */
    private static final String[] LEGS_PASS = {
            ".OAAGOLLLLLLOGGGO...",
            ".OGGGOOOOOOOOGGGO...",
            ".OGGGO......OGGGO...",
            ".OGGGGO.....OGGGGO..",
            ".OOOOOO.....OOOOOO..",
    };

    /** Bounding, all four paws bunched together. */
    private static final String[] LEGS_BUNCH = {
            ".OAAGOLLLLLLOGGGO...",
            "..OGGGOOOOOOGGGO....",
            "...OGGGGOOGGGGO.....",
            "...OOOOOOOOOOOO.....",
    };

    /** Bounding, fully stretched out. */
    private static final String[] LEGS_STRETCH = {
            ".OAAGOLLLLLLOGGGO...",
            "OGGGOOOOOOOOOOOGGGO.",
            "OGGO...........OGGGO",
            "OOOO...........OOOOO",
    };

    /** Pounce: hind legs kicked back, big forepaws reaching for the prey. */
    private static final String[] LEGS_POUNCE = {
            ".OAAGOLLLLLLOGGGO...",
            "OGGGOOOOOOOOOGGGGO..",
            "OGGO.........OGGGGO.",
            "OOO...........OGGGGO",
            "..............OOOOOO",
    };

    /** Lifted: legs dangling, the tail hanging down behind the hind leg. */
    private static final String[] LEGS_HELD = {
            "OAOGGGOLLLLLOGGGO...",
            "OBOGGGOOOOOOOGGGO...",
            "OAOGGGO.....OGGGO...",
            "OTOGGGGO....OGGGGO..",
            ".OOOOOOO....OOOOOO..",
    };

    /** ... one forepaw kicking. */
    private static final String[] LEGS_HELD_KICK = {
            "OAOGGGOLLLLLOGGGO...",
            "OBOGGGOOOOOOOOGGGO..",
            "OAOGGGO......OGGGGO.",
            "OTOGGGGO......OOOOO.",
            ".OOOOOOO............",
    };

    // ---- frame assembly -------------------------------------------------------------------------------------------

    /**
     * A standing-type frame: body with its back line on row {@code by}, legs below it, tail at the rump and the head
     * resting on the chest.
     */
    private static String[] cub(int by, String[] legs, String[] tail, String[] head) {
        String[] f = blank();
        f = put(f, 0, by, BODY);
        f = put(f, 0, by + 4, legs);
        if (tail != null) f = put(f, 0, by + 1 - (tail.length - 1), tail);
        return put(f, 7, by - 7, head);
    }

    private static final String[] STAND_0 = cub(8, LEGS_STAND, TAIL_UP, HEAD);
    private static final String[] STAND_FLICK = cub(8, LEGS_STAND, TAIL_FLICK, HEAD);
    private static final String[] STAND_BLINK = cub(8, LEGS_STAND, TAIL_UP, HEAD_BLINK);
    private static final String[] STAND_ROAR_IN = cub(8, LEGS_STAND, TAIL_UP, HEAD_ROAR_IN);
    private static final String[] STAND_ROAR = cub(8, LEGS_STAND, TAIL_FLICK, HEAD_ROAR);

    private static final String[][] STAND = {
            STAND_0, STAND_0, STAND_FLICK, STAND_0, STAND_BLINK, STAND_0, STAND_0, STAND_FLICK, STAND_0, STAND_0,
            STAND_ROAR_IN, STAND_ROAR, STAND_ROAR, STAND_ROAR_IN, STAND_0, STAND_BLINK,
    };

    private static final String[][] WALK = {
            cub(8, LEGS_SPREAD, TAIL_UP, HEAD),
            cub(7, LEGS_PASS, TAIL_FLICK, HEAD),
            cub(8, LEGS_GATHER, TAIL_UP, HEAD),
            cub(7, LEGS_PASS, TAIL_FLICK, HEAD),
    };

    private static final String[][] RUN = {
            cub(8, LEGS_BUNCH, TAIL_BACK, HEAD),
            cub(7, LEGS_STRETCH, TAIL_BACK, HEAD),
            cub(8, LEGS_STRETCH, TAIL_BACK, HEAD),
            cub(7, LEGS_BUNCH, TAIL_BACK, HEAD),
    };

    // ---- sit: upright, the tail curled round in front of the paws --------------------------------------------------

    private static final String[] SIT_BODY = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OB............",
            ".....OBAB...........",
            "....OBBBALLLLLLO....",
            "...OBABBBBLLLLLO....",
            "..OBBBABBBOGGGO.....",
            "..OBABBABBOGGGO.....",
            "..OBBABOGGOGGGGOOO..",
            "..OBBBAOBABBABBATTO.",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_BODY_FLICK = with(with(with(with(SIT_BODY,
            12, "..OBABBABBOGGGO.OO.."),
            13, "..OBBABOGGOGGGGOTTO."),
            14, "..OBBBAOBABBABBABO.."),
            15, "..OOOOOOOOOOOOOOOO..");

    private static final String[] SIT_0 = put(SIT_BODY, 7, 0, HEAD);
    private static final String[] SIT_BLINK = put(SIT_BODY, 7, 0, HEAD_BLINK);
    private static final String[] SIT_FLICK = put(SIT_BODY_FLICK, 7, 0, HEAD);

    private static final String[][] SIT = {
            SIT_0, SIT_0, SIT_FLICK, SIT_0, SIT_BLINK, SIT_0, SIT_FLICK, SIT_FLICK, SIT_0, SIT_0,
    };

    // ---- sleep: flopped on the belly, chin on the forepaws, tail tucked along the side --------------------------------

    private static final String[] SLEEP_BODY = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "...OOOOO............",
            "..OBABBA............",
            ".OBABBAB............",
            "OBBABBABB...........",
            "OOOOOOOBB.........OO",
            "OBABATTOGGGGOGGGGGGO",
            "OOOOOOOOOOOOOOOOOOOO",
    };

    /** Breathing in: the back rises a pixel. */
    private static final String[] SLEEP_BODY_IN = with(with(with(with(SLEEP_BODY,
            8, "...OOOOO............"),
            9, "..OBABBA............"),
            10, ".OBABBAB............"),
            11, "OBBABBABB...........");

    /** A dreaming twitch: the forepaw curls in. */
    private static final String[] SLEEP_BODY_TWITCH = with(with(SLEEP_BODY,
            13, "OOOOOOOBB.........O."),
            14, "OBABATTOGGGGOGGGGGO.");

    private static final String[] SLEEP_0 = put(SLEEP_BODY, 7, 5, HEAD_SLEEP);
    private static final String[] SLEEP_IN = put(SLEEP_BODY_IN, 7, 5, HEAD_SLEEP);
    private static final String[] SLEEP_TWITCH = put(SLEEP_BODY_TWITCH, 7, 5, HEAD_SLEEP);

    private static final String[][] SLEEP = {
            SLEEP_0, SLEEP_IN, SLEEP_IN, SLEEP_0, SLEEP_0, SLEEP_TWITCH, SLEEP_0, SLEEP_TWITCH, SLEEP_0, SLEEP_IN,
            SLEEP_IN, SLEEP_0,
    };

    // ---- air ---------------------------------------------------------------------------------------------------------

    private static final String[][] JUMP = {
            cub(7, LEGS_POUNCE, TAIL_UP, HEAD_POUNCE),
    };

    private static final String[][] FALL = {
            cub(7, LEGS_SPREAD, TAIL_UP, HEAD_SCARED),
            cub(7, LEGS_STRETCH, TAIL_FLICK, HEAD_SCARED),
    };

    private static final String[][] HELD = {
            cub(7, LEGS_HELD, null, HEAD),
            cub(7, LEGS_HELD_KICK, null, HEAD),
            cub(7, LEGS_HELD, null, HEAD_BLINK),
            cub(7, LEGS_HELD_KICK, null, HEAD),
    };

    static final PixelSheet SHEET = PixelSheet.builder(W, H)
            .anim(Pose.STAND, 2.5, STAND)
            .anim(Pose.WALK, 0, WALK)
            .anim(Pose.RUN, 0, RUN)
            .anim(Pose.SIT, 2.0, SIT)
            .anim(Pose.SLEEP, 1.2, SLEEP)
            .anim(Pose.JUMP, 1.0, JUMP)
            .anim(Pose.FALL, 6.0, FALL)
            .anim(Pose.HELD, 4.0, HELD)
            .build();

    // ---- helpers -----------------------------------------------------------------------------------------------------

    private static String[] blank() {
        String[] f = new String[H];
        java.util.Arrays.fill(f, ".".repeat(W));
        return f;
    }

    /** A copy of {@code f} with row {@code y} replaced. */
    private static String[] with(String[] f, int y, String row) {
        String[] c = f.clone();
        c[y] = row;
        return c;
    }

    /** A copy of {@code f} with the opaque pixels of {@code sprite} drawn over it at ({@code dx}, {@code dy}). */
    private static String[] put(String[] f, int dx, int dy, String[] sprite) {
        char[][] rows = new char[f.length][];
        for (int y = 0; y < f.length; y++) rows[y] = f[y].toCharArray();
        for (int y = 0; y < sprite.length; y++) {
            int ty = dy + y;
            if (ty < 0 || ty >= rows.length) continue;
            for (int x = 0; x < sprite[y].length(); x++) {
                int tx = dx + x;
                char c = sprite[y].charAt(x);
                if (c != '.' && tx >= 0 && tx < rows[ty].length) rows[ty][tx] = c;
            }
        }
        String[] out = new String[rows.length];
        for (int y = 0; y < rows.length; y++) out[y] = new String(rows[y]);
        return out;
    }

    // slots: B coat, L cheeks/brows/chin/belly, G legs and paws, E (unused), O outline, Y eye, N nose, A stripes,
    // T tail tip
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Bengal", new Color(0xE8862C), new Color(0xFFF7EC), new Color(0xEE9440), new Color(0xF2B2A4),
                        new Color(0x3A1D0E), new Color(0xD9DE4E), new Color(0xD98278), new Color(0x231610), new Color(0x1A110C)),
                new PetKind.Palette("White", new Color(0xEAE4D8), new Color(0xFFFFFF), new Color(0xF0EBE1), new Color(0xF2B8BC),
                        new Color(0x6B635B), new Color(0x5AA8E6), new Color(0xE9A0A8), new Color(0x5A4C44), new Color(0x3A322E)),
                new PetKind.Palette("Golden", new Color(0xF0C26E), new Color(0xFFF9EC), new Color(0xF4CB80), new Color(0xF2B8A4),
                        new Color(0x7A4A1E), new Color(0x9CC44A), new Color(0xE0907E), new Color(0xC47A34), new Color(0xA25E26)),
                new PetKind.Palette("Siberian", new Color(0xF0A562), new Color(0xFFFBF4), new Color(0xF4B274), new Color(0xF2B8A8),
                        new Color(0x4A2C18), new Color(0xE6C040), new Color(0xD98A80), new Color(0x3A2A22), new Color(0x2A1E18))
        );
    }
}
