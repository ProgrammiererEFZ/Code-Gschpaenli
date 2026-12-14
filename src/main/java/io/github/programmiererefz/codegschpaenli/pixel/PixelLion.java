// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;
import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: lion cub. A fluffy cub with a plain sandy coat, a big round head with a tiny tuft of mane (A)
 * sprouting between round ears, a pale muzzle and chin (L), faint baby spots (E) on its legs, oversized paws (G) and a
 * thin tail ending in a dark tuft (T). Its idle is a squeaky "roar" with its eyes squeezed shut, and it sleeps flopped
 * on its back with its paws in the air.
 *
 * <p>Frames are assembled from parts: a body, legs, a tail and a head are drawn over each other, so the head can sit
 * higher or lower and the legs can change without redrawing the whole cub.</p>
 */
final class PixelLion {
    private PixelLion() {}

    private static final int W = 20;
    private static final int H = 16;

    // ---- heads (13 x 10; the top row is the tip of the mane tuft) ----------------------------------------------------

    private static final String[] HEAD = {
            "......OO.....",
            ".OO..OAAO.OO.",
            "OEEOOAAAOOEEO",
            "OEBBBBABBBBEO",
            "OBBBBBBBBBBBO",
            "OBBYKBBBYKBBO",
            "OBBLLNNNLLBBO",
            "OBLLLLOLLLLBO",
            ".OLLLLLLLLLO.",
            "..OOOOOOOOO..",
    };

    private static final String[] HEAD_BLINK = with(HEAD, 5, "OBBOOBBBOOBBO");

    /** Drawing breath for the "roar": mouth just opening. */
    private static final String[] HEAD_ROAR_IN = with(HEAD, 7, "OBLLLLKLLLLBO");

    /** The squeaky "roar": eyes squeezed shut, mouth wide open with tiny fangs and a tongue. */
    private static final String[] HEAD_ROAR = with(with(with(with(HEAD,
            4, "OBBOBBBBBOBBO"),
            5, "OBOBOBBBOBOBO"),
            7, "OBLLLWKWLLLBO"),
            8, ".OLLLKPKLLLO.");

    /** Pouncing: eyes locked on, mouth open. */
    private static final String[] HEAD_POUNCE = with(with(HEAD, 7, "OBLLLWKWLLLBO"), 8, ".OLLLKPKLLLO.");

    /** Falling: wide eyes, small open mouth. */
    private static final String[] HEAD_SCARED = with(with(HEAD, 5, "OBBWKBBBWKBBO"), 7, "OBLLLLKLLLLBO");

    /** Asleep on its back, the head rolled onto its cheek (profile, 10 x 9): closed eye, tongue tip showing. */
    private static final String[] HEAD_SLEEP = {
            ".OO..OO...",
            "OEEOOAAOO.",
            "OBEBBBABBO",
            "OBBBBBBBBO",
            "OBBBOOOBBO",
            "OBBBBBBLLO",
            "OBBBBBLLNO",
            ".OBBBLLPO.",
            "..OOOOOO..",
    };

    // ---- body (rows 0..3 below the back line; the head covers its front) -------------------------------------------

    private static final String[] BODY = {
            "..OOOOOOO...........",
            "..OBBBBBBB..........",
            ".OBBBBBBBBBBLLLLO...",
            ".OBBBBBBBBBLLLLLO...",
    };

    // ---- tails (drawn at the rump; the last row meets the body's second row) ----------------------------------------

    private static final String[] TAIL_UP = {
            ".OO.",
            "OTTO",
            "OTTO",
            "OTO.",
            "OBO.",
            "OBOO",
            "OBO.",
    };

    /** The tuft swished forward over the back. */
    private static final String[] TAIL_SWISH = {
            "..OO.",
            ".OTTO",
            ".OTTO",
            ".OTO.",
            "OBO..",
            "OBOO.",
            "OBO..",
    };

    /** Streaming out behind while bounding. */
    private static final String[] TAIL_BACK = {
            "......",
            "OOO...",
            "OTTO..",
            "OTTO..",
            ".OTO..",
            "..OBO.",
            "...OBO",
            "......",
    };

    // ---- legs (four rows below the body; the first row also holds the belly) ----------------------------------------

    private static final String[] LEGS_STAND = {
            ".OGEGOLLLLLLOGGGO...",
            ".OEGGOOOOOOOOGEGO...",
            "OGGGGGO.....OGGGGGO.",
            "OOOOOOO.....OOOOOOO.",
    };

    /** Hind paw pushed back, forepaw reaching. */
    private static final String[] LEGS_SPREAD = {
            ".OGEGOLLLLLLOGGGO...",
            "OGGEOOOOOOOOOOGEGO..",
            "OGGGGO.......OGGGGGO",
            "OOOOOO.......OOOOOOO",
    };

    /** Paws gathered under the belly. */
    private static final String[] LEGS_GATHER = {
            ".OGEGOLLLLLLOGGGO...",
            "..OEGGOOOOOOGEGO....",
            ".OGGGGGO...OGGGGGO..",
            ".OOOOOOO...OOOOOOO..",
    };

    /** Passing: straight legs under a raised body (five rows). */
    private static final String[] LEGS_PASS = {
            ".OGEGOLLLLLLOGGGO...",
            ".OEGGOOOOOOOOGEGO...",
            ".OGGGO......OGGGO...",
            "OGGGGGO.....OGGGGGO.",
            "OOOOOOO.....OOOOOOO.",
    };

    /** Bounding, all four paws bunched together. */
    private static final String[] LEGS_BUNCH = {
            ".OGEGOLLLLLLOGGGO...",
            "..OGGEOOOOOOGEGO....",
            "...OGGGGGOGGGGGO....",
            "...OOOOOOOOOOOOO....",
    };

    /** Bounding, fully stretched out. */
    private static final String[] LEGS_STRETCH = {
            ".OGEGOLLLLLLOGGGO...",
            "OGGEOOOOOOOOOOOGEGO.",
            "OGGO...........OGGGO",
            "OOOO...........OOOOO",
    };

    /** A clumsy landing: big forepaws slapped down, hind paws still in the air. */
    private static final String[] LEGS_LAND = {
            ".OGEGOLLLLLLOGGGO...",
            "OGGEOOOOOOOOOGEGO...",
            "OOOO........OGGGGGO.",
            "............OOOOOOO.",
    };

    /** Pounce: hind legs kicked back, big forepaws reaching for the prey. */
    private static final String[] LEGS_POUNCE = {
            ".OGEGOLLLLLLOGGGO...",
            "OGGEOOOOOOOOOGGGGO..",
            "OGGO.........OGEGGO.",
            "OOO...........OGGGGO",
            "..............OOOOOO",
    };

    /** Lifted: legs dangling, the tail hanging down behind the hind leg with its tuft at the bottom. */
    private static final String[] LEGS_HELD = {
            "OBOGEGOLLLLLOGGGO...",
            "OBOGGGOOOOOOOGEGO...",
            "OTOEGGO.....OGGGO...",
            "OTOGGGGO....OGGGGO..",
            ".OOOOOOO....OOOOOO..",
    };

    /** ... one forepaw kicking. */
    private static final String[] LEGS_HELD_KICK = {
            "OBOGEGOLLLLLOGGGO...",
            "OBOGGGOOOOOOOOGEGO..",
            "OTOEGGO......OGGGGO.",
            "OTOGGGGO......OOOOO.",
            ".OOOOOOO............",
    };

    // ---- frame assembly -------------------------------------------------------------------------------------------

    /**
     * A standing-type frame: body with its back line on row {@code by}, legs below it, tail at the rump and the head
     * with its tuft tip on row {@code hy}.
     */
    private static String[] cub(int by, String[] legs, String[] tail, String[] head, int hy) {
        String[] f = blank();
        f = put(f, 0, by, BODY);
        f = put(f, 0, by + 4, legs);
        if (tail != null) f = put(f, 0, by + 1 - (tail.length - 1), tail);
        return put(f, 7, hy, head);
    }

    private static final String[] STAND_0 = cub(8, LEGS_STAND, TAIL_UP, HEAD, 0);
    private static final String[] STAND_SWISH = cub(8, LEGS_STAND, TAIL_SWISH, HEAD, 0);
    private static final String[] STAND_BLINK = cub(8, LEGS_STAND, TAIL_UP, HEAD_BLINK, 0);
    private static final String[] STAND_ROAR_IN = cub(8, LEGS_STAND, TAIL_UP, HEAD_ROAR_IN, 0);
    private static final String[] STAND_ROAR = cub(8, LEGS_STAND, TAIL_SWISH, HEAD_ROAR, 0);

    private static final String[][] STAND = {
            STAND_0, STAND_0, STAND_SWISH, STAND_0, STAND_BLINK, STAND_0, STAND_0, STAND_SWISH, STAND_0, STAND_0,
            STAND_ROAR_IN, STAND_ROAR, STAND_ROAR, STAND_ROAR_IN, STAND_0, STAND_BLINK,
    };

    private static final String[][] WALK = {
            cub(8, LEGS_SPREAD, TAIL_UP, HEAD, 1),
            cub(7, LEGS_PASS, TAIL_SWISH, HEAD, 0),
            cub(8, LEGS_GATHER, TAIL_UP, HEAD, 1),
            cub(7, LEGS_PASS, TAIL_SWISH, HEAD, 0),
    };

    /** Clumsy bounding: gather, leap, a nose-first landing on the big forepaws. */
    private static final String[][] RUN = {
            cub(8, LEGS_BUNCH, TAIL_BACK, HEAD, 0),
            cub(7, LEGS_STRETCH, TAIL_BACK, HEAD, 0),
            cub(8, LEGS_LAND, TAIL_SWISH, HEAD, 1),
            cub(8, LEGS_GATHER, TAIL_BACK, HEAD, 1),
    };

    // ---- sit: upright, forepaws together, the tail hooked up behind with its tuft --------------------------------

    private static final String[] SIT_BODY = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OO............",
            ".....OBB............",
            ".....OBBB...........",
            "....OBBBBB..........",
            ".OO.OBBBBBBLLLLLO...",
            "OTTOOBBBBBBOGGGGO...",
            "OTTOOBBBBBBOGEGGO...",
            "OBOOOBBBEBBOGGGGO...",
            "OBBBBBBBOGGGOGGOGGO.",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    /** The tail lifted a little higher. */
    private static final String[] SIT_BODY_FLICK = with(with(with(with(with(SIT_BODY,
            9, ".OO.OBBBBB.........."),
            10, "OTTOOBBBBBBLLLLLO..."),
            11, "OTTOOBBBBBBOGGGGO..."),
            12, "OBO.OBBBBBBOGEGGO..."),
            13, "OBOOOBBBEBBOGGGGO...");

    private static final String[] SIT_0 = put(SIT_BODY, 7, 0, HEAD);
    private static final String[] SIT_BLINK = put(SIT_BODY, 7, 0, HEAD_BLINK);
    private static final String[] SIT_FLICK = put(SIT_BODY_FLICK, 7, 0, HEAD);

    private static final String[][] SIT = {
            SIT_0, SIT_0, SIT_FLICK, SIT_0, SIT_BLINK, SIT_0, SIT_FLICK, SIT_FLICK, SIT_0, SIT_0,
    };

    // ---- sleep: flopped on its back, paws in the air, the tail curled over its tummy --------------------------------

    private static final String[] SLEEP_BODY = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".OOO................",
            "OGGGO...............",
            "OGGGO..OOO..........",
            ".OEGO.OGGGO.........",
            ".OGGO.OGGGO.........",
            ".OGGOOOGEOOO........",
            "OBBBTTLLLLLO........",
            "OLLLLLLLLLLLO.......",
            "OBLLLLLLLLLBO.......",
            "OBBBBBBBBBBBBO......",
            "OOOOOOOOOOOOOO......",
    };

    /** Breathing in: the round belly rises a pixel, lifting the paws with it. */
    private static final String[] SLEEP_BODY_IN = {
            "....................",
            "....................",
            "....................",
            "....................",
            ".OOO................",
            "OGGGO...............",
            "OGGGO..OOO..........",
            ".OEGO.OGGGO.........",
            ".OGGO.OGGGO.........",
            ".OGGOOOGEOOO........",
            "OBBBTTLLLLLO........",
            "OLLLLLLLLLLLO.......",
            "OLLLLLLLLLLLO.......",
            "OBLLLLLLLLLBO.......",
            "OBBBBBBBBBBBBO......",
            "OOOOOOOOOOOOOO......",
    };

    /** A dreaming kick: the hind paw stretches up. */
    private static final String[] SLEEP_BODY_TWITCH = with(with(with(with(SLEEP_BODY,
            4, ".OOO................"),
            5, "OGGGO..............."),
            6, "OGGGO..............."),
            7, ".OEGO..OOO..........");

    private static final String[] SLEEP_0 = put(SLEEP_BODY, 10, 7, HEAD_SLEEP);
    private static final String[] SLEEP_IN = put(SLEEP_BODY_IN, 10, 7, HEAD_SLEEP);
    private static final String[] SLEEP_TWITCH = put(SLEEP_BODY_TWITCH, 10, 7, HEAD_SLEEP);

    private static final String[][] SLEEP = {
            SLEEP_0, SLEEP_IN, SLEEP_IN, SLEEP_0, SLEEP_0, SLEEP_TWITCH, SLEEP_0, SLEEP_TWITCH, SLEEP_0, SLEEP_IN,
            SLEEP_IN, SLEEP_0,
    };

    // ---- air ---------------------------------------------------------------------------------------------------------

    private static final String[][] JUMP = {
            cub(7, LEGS_POUNCE, TAIL_UP, HEAD_POUNCE, 0),
    };

    private static final String[][] FALL = {
            cub(7, LEGS_SPREAD, TAIL_UP, HEAD_SCARED, 0),
            cub(7, LEGS_STRETCH, TAIL_SWISH, HEAD_SCARED, 0),
    };

    private static final String[][] HELD = {
            cub(7, LEGS_HELD, null, HEAD, 0),
            cub(7, LEGS_HELD_KICK, null, HEAD, 0),
            cub(7, LEGS_HELD, null, HEAD_BLINK, 0),
            cub(7, LEGS_HELD_KICK, null, HEAD, 0),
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

    // slots: B coat, L muzzle/chin/belly, G legs and paws, E inner ears and faint leg spots, O outline, Y eye, N nose,
    // A mane tuft, T tail tuft
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Tawny", new Color(0xD9A860), new Color(0xF8EACB), new Color(0xDEB06C), new Color(0xBE8A4A),
                        new Color(0x55321A), new Color(0x9C5C16), new Color(0xC97A6C), new Color(0xA2622A), new Color(0x3E2414)),
                new PetKind.Palette("White", new Color(0xF0E8D8), new Color(0xFFFFFF), new Color(0xF4EEE2), new Color(0xDCCDB2),
                        new Color(0x7A6E5E), new Color(0x5A9AD6), new Color(0xE8A0A0), new Color(0xD2BC92), new Color(0x9A8262)),
                new PetKind.Palette("Golden", new Color(0xEDC26A), new Color(0xFFF4D8), new Color(0xF0C878), new Color(0xD3A050),
                        new Color(0x7A4E1A), new Color(0x8E5A1A), new Color(0xD98A78), new Color(0xC98A34), new Color(0x6E3E18)),
                new PetKind.Palette("Barbary", new Color(0xB8864E), new Color(0xE8D2AA), new Color(0xBE8E56), new Color(0x9A6A38),
                        new Color(0x3A2210), new Color(0xE0A83A), new Color(0x9E5A4A), new Color(0x5A3418), new Color(0x2A1A10))
        );
    }
}
