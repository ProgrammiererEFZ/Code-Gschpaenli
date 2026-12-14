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
 * Original pixel art: wombat. A low, barrel-shaped burrower with a rounded rump and almost no tail, a big blocky head
 * held low, a broad flat nose, small eyes, short rounded ears and stubby legs with pale digging claws. Standing it
 * twitches its nose, flicks an ear, blinks and now and then turns round to show off its famously tough rump with a
 * little wiggle. It waddles, sprints like a determined bulldozer (head down, ears flat), plops onto its rump facing
 * the viewer, sleeps on its back with its legs in the air and paddles all four paws when picked up.
 * Palette slots: B fur, L lighter fur (back highlight, muzzle, belly), A darker fur (rump and shading), G legs and
 * paws, E inner ear, T claws, N nose, Y eye; P blushes its cheeks in the front view.
 */
final class PixelWombat {
    private PixelWombat() {}

    // ---- side view: back, head and face (rows 0-10); the belly line and legs (rows 11-13) are added below ----

    private static final String[] TOP = {
            "....................",
            "....................",
            "......OOOO..........",
            "....OOLLLLOO........",
            "...OBLLLLLLBO.OO....",
            "..OBBBBLLBBBBOEBOO..",
            ".OABBBBBBBBBBBBBBBO.",
            "OABBBBBBBBBABBBYBBBO",
            "OABBBBBBBBBABBBBNNNO",
            "OAABBBBBBBBABBBLNNNO",
            ".OAABBBBBBAABLLLLOO.",
    };

    private static final String[] TOP_BLINK = with(TOP, 7, "OABBBBBBBBBABBBABBBO");

    /** The nose twitches up while it sniffs. */
    private static final String[] TOP_SNIFF = with(with(TOP, 7, "OABBBBBBBBBABBBYBNNO"), 9,
            "OAABBBBBBBBABBBLLNNO");

    /** The ear pricks up. */
    private static final String[] TOP_EAR = with(with(TOP, 3, "....OOLLLLOO..OO...."), 4,
            "...OBLLLLLLBOOEBO...");

    /** Sprinting: ear laid flat, a determined brow over the eye. */
    private static final String[] TOP_RUN = with(with(with(TOP, 4, "...OBLLLLLLBOOO....."), 5,
            "..OBBBBLLBBBBOEOOO.."), 6, ".OABBBBBBBBBBBBAABO.");

    /** Falling: ear up, eye wide, mouth open. */
    private static final String[] TOP_FALL = with(with(TOP_EAR, 7, "OABBBBBBBBBABBWYBBBO"), 10,
            ".OAABBBBBBAABLLLLPO.");

    // ---- legs: rows 11-13 (the belly line, then near hind and front leg with claws) ----

    private static final String[] LEGS = {
            "..OGGGOOOOOGGGGOO...",
            "..OGGGO...OGGGGO....",
            "..OGGTO...OGGGTTO...",
    };

    private static final String[] STAND = join(TOP, LEGS);
    private static final String[] STAND_BLINK = join(TOP_BLINK, LEGS);
    private static final String[] STAND_SNIFF = join(TOP_SNIFF, LEGS);
    private static final String[] STAND_EAR = join(TOP_EAR, LEGS);

    // ---- bum-first: turned round, showing the rump with its tail nub ----

    private static final String[] REAR = {
            "....................",
            "....................",
            "....................",
            "......OOOOOOOO......",
            "....OOLLLLLLLLOO....",
            "...OBLLLLLLLLLLBO...",
            "..OBBBBBBBBBBBBBBO..",
            "..OBBBBBBOOBBBBBBO..",
            ".OABBBBBBLLBBBBBBAO.",
            ".OAABBBBBABBBBBBAAO.",
            ".OAAABBBBABBBBBAAAO.",
            "..OAAABBBABBBBAAAO..",
            "..OGGOOOOOOOOOOGGO..",
            ".OGGTO........OTGGO.",
    };

    /** The rump wiggles to one side, the feet stay put. */
    private static final String[] REAR_WIGGLE = shiftRight(REAR, 3, 9);

    // ---- walk: a waddle, the body bobs up on the passing frames ----

    private static final String[] WALK_1 = join(TOP, new String[] {
            ".OGGGOOOOOOOGGGGOO..",
            ".OGGGO......OGGGGO..",
            "OGGTO........OGGTTO.",
    });

    private static final String[] WALK_PASS = join(from(TOP, 1), new String[] {
            "..OGGGOOOOOGGGGOO...",
            "..OGGGO...OGGGGO....",
            "..OGGGO...OGGGGO....",
            "..OGGTO...OGGGTTO...",
    });

    private static final String[] WALK_3 = join(TOP, new String[] {
            "..OOGGGOOOOGGGGOO...",
            "...OGGGO.OGGGO......",
            "....OGGTOOGGTO......",
    });

    // ---- run: a bulldozer sprint, long reach in the air, legs gathered on the ground ----

    private static final String[] RUN_1 = join(from(TOP_RUN, 1), new String[] {
            ".OGGGOOOOOOOGGGGOO..",
            "OGGO........OGGGGO..",
            "TO............OGTTO.",
            "....................",
    });

    private static final String[] RUN_2 = join(TOP_RUN, new String[] {
            "..OOGGGOOGGGGOOOO...",
            "....OGGGOGGGO.......",
            "....OGGTOGGTTO......",
    });

    private static final String[] RUN_3 = join(from(TOP_RUN, 1), new String[] {
            ".OGGGOOOOOOOGGGGOO..",
            "OGGGO.......OGGGO...",
            "OTO..........OGTTO..",
            "....................",
    });

    private static final String[] RUN_4 = join(TOP_RUN, new String[] {
            "..OGGGOOOGGGGOOOO...",
            "...OGGGO.OGGGO......",
            "...OGGTO.OGGTTO.....",
    });

    // ---- sit: plopped on its rump, facing the viewer ----

    private static final String[] FACE = {
            ".....OO......OO.....",
            "....OEBOOOOOOBEO....",
            "...OEBBBBLLBBBBEO...",
            "...OBBBBBBBBBBBBO...",
            "..OBBBYBBBBBBYBBBO..",
            "..OBBBBLNNNNLBBBBO..",
            "..OBPBLNONNONLBPBO..",
            "..OBBBLLLLLLLLBBBO..",
            "...OOBLLLLLLLLBOO...",
    };

    private static final String[] FACE_BLINK = with(FACE, 4, "..OBBBABBBBBBABBBO..");

    /** One ear turns away. */
    private static final String[] FACE_EAR = with(with(FACE, 1, "....OEBOOOOOOBBO...."), 2,
            "...OEBBBBLLBBBBBO...");

    private static final String[] SIT_BODY = {
            ".OABBOBBBBBBBBOBBAO.",
            ".OABGGOLLLLLLOGGBAO.",
            "OAABTTLLLLLLLLTTBAAO",
            "OGTGOOOOOOOOOOOOGTGO",
    };

    /** The head's lower edge with the shoulders showing beside it. */
    private static final String SIT_CHIN = "..OOOBLLLLLLLLBOOO..";

    private static final String[] SIT = sit(FACE);
    private static final String[] SIT_BLINK = sit(FACE_BLINK);
    private static final String[] SIT_EAR = sit(FACE_EAR);

    // ---- sleep: on its back, legs in the air ----

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            ".OO..........OO.....",
            ".OTGO.......OGTO....",
            "..OGGO.....OGGO.....",
            "...OGGOOOOOGGO......",
            "..OLLLLLLLLLLLO.....",
            ".OLLLLLLLLLLLLLOOOO.",
            ".OLLLLLLLLLLLLALLNNO",
            "OBLLLLLLLLLLLABBNNNO",
            "OBBBBBBBBBBBBABOOBO.",
            "OAABBBBBBBBBBABEBO..",
            ".OOOOOOOOOOOOOOOOO..",
    };

    /** An in-breath: the belly rises and lifts the legs, the head stays down. */
    private static final String[] SLEEP_B = with(with(with(with(with(with(SLEEP_A, 2, ".OO..........OO....."), 3,
            ".OTGO.......OGTO...."), 4, "..OGGO.....OGGO....."), 5, "...OGGOOOOOGGO......"), 6,
            "..OLLLLLLLLLLLO....."), 7, "..OLLLLLLLLLLLLO....");

    // ---- jump, fall and held ----

    private static final String[] JUMP = join(from(TOP_EAR, 2), new String[] {
            ".OGGGOOOOOOOGGGGOO..",
            "OGGO.........OGGGGO.",
            "OTO...........OGTTO.",
            "....................",
            "....................",
    });

    private static final String[] FALL_A = join(from(TOP_FALL, 1), new String[] {
            ".OAGGOOOOOOOGGGOO...",
            "OGGO.........OGGO...",
            "OTO...........OTTO..",
            "....................",
    });

    private static final String[] FALL_B = join(from(TOP_FALL, 1), new String[] {
            ".OAGGOOOOOOOGGGOO...",
            "..OGGO......OGGGO...",
            "...OTO.......OTTO...",
            "....................",
    });

    private static final String[] HELD_A = join(with(FACE, 8, "TO.OOBLLLLLLLLBOO.OT"), new String[] {
            "OGGOBAAAAAAAAAABOGGO",
            ".OGGBLLLLLLLLLLBGGO.",
            "..OABLLLLLLLLLLBAO..",
            "..OGGGOOOOOOOOGGGO..",
            "..OTTO........OTTO..",
    });

    private static final String[] HELD_B = join(FACE, new String[] {
            ".OGOBAAAAAAAAAABOGO.",
            "OGGOBLLLLLLLLLLBOGGO",
            "OTOABLLLLLLLLLLBAOTO",
            "...OGGGOOOOOOGGGO...",
            "...OTTO......OTTO...",
    });

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 3, STAND, STAND, STAND_SNIFF, STAND, STAND_SNIFF, STAND, STAND, STAND_EAR, STAND,
                    STAND, STAND_BLINK, STAND, STAND, REAR, REAR, REAR_WIGGLE, REAR, REAR_WIGGLE, REAR, STAND,
                    STAND, STAND_BLINK, STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_PASS, WALK_3, WALK_PASS)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2, SIT, SIT, SIT, SIT_BLINK, SIT, SIT, SIT_EAR, SIT, SIT_EAR, SIT, SIT, SIT_BLINK)
            .anim(Pose.SLEEP, 0.8, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, fur, lighter fur, legs + paws, inner ear, outline, eye, nose, darker fur, claws
                new PetKind.Palette("Common", new Color(0x8A7B6C), new Color(0xB3A592), new Color(0x4E443C),
                        new Color(0xB08A80), new Color(0x1E1814), new Color(0x16110E), new Color(0x3E3634),
                        new Color(0x63564A), new Color(0xD8CFC0)),
                new PetKind.Palette("Sandy", new Color(0xC2A27A), new Color(0xE2CDAA), new Color(0x6E5A44),
                        new Color(0xD0A090), new Color(0x2A1E14), new Color(0x1E150D), new Color(0x6A5448),
                        new Color(0x957756), new Color(0xEDE4D2)),
                new PetKind.Palette("Dark charcoal", new Color(0x5E5A58), new Color(0x807A75), new Color(0x2E2B2A),
                        new Color(0x8E7470), new Color(0x121112), new Color(0x0C0B0B), new Color(0x2A2728),
                        new Color(0x46423F), new Color(0xCFC6BA)),
                new PetKind.Palette("Ginger", new Color(0xB07A4A), new Color(0xD3A273), new Color(0x5A3A22),
                        new Color(0xC98C78), new Color(0x2A170C), new Color(0x1C0F08), new Color(0x3C2820),
                        new Color(0x85552F), new Color(0xEEDCC4)));
    }

    // ---- helpers ----

    /** A copy of {@code rows} with one row replaced. */
    private static String[] with(String[] rows, int index, String row) {
        String[] copy = rows.clone();
        copy[index] = row;
        return copy;
    }

    /** The rows from {@code start} on. */
    private static String[] from(String[] rows, int start) {
        return Arrays.copyOfRange(rows, start, rows.length);
    }

    /** The given row blocks one below the other. */
    private static String[] join(String[]... parts) {
        List<String> rows = new ArrayList<>();
        for (String[] p : parts) rows.addAll(List.of(p));
        return rows.toArray(String[]::new);
    }

    /** A copy with rows {@code first} to {@code last} moved one pixel to the right. */
    private static String[] shiftRight(String[] rows, int first, int last) {
        String[] copy = rows.clone();
        for (int i = first; i <= last; i++) copy[i] = "." + rows[i].substring(0, rows[i].length() - 1);
        return copy;
    }

    /** Sitting: a blank row, the face with the shoulders beside its chin, then the plopped body. */
    private static String[] sit(String[] face) {
        return join(new String[] {"...................."}, with(face, 8, SIT_CHIN), SIT_BODY);
    }
}
