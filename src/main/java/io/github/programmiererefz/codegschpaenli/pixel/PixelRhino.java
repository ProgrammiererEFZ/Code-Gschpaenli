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
 * Original pixel art: a chunky rhino calf with a small front horn and a stub behind it, folded skin, tufted tube ears
 * and short sturdy legs.
 */
final class PixelRhino {
    private PixelRhino() {}

    // ---- bodies: the top 13 rows (ear tufts to belly), legs are added below ----

    private static final String[] BODY = {
            "....................",
            ".........T..T.......",
            "........OAOOEO....O.",
            ".....OOOOAOOEO.O.ONO",
            "...OOBBBBBBBBBONONNO",
            "..OBBBBBBBBBBBBBBBBO",
            ".OBBABBBBABBABYBBBBO",
            "OOBBBABBABBABBBBBBBO",
            "OOBBBABBABBABBBBBBBO",
            "TOBBBABBABBBABBBBBBO",
            ".OBBABBBBABBBABBOBBO",
            ".OBBBBBBBBBBBBOOOBO.",
            "..OBBBBBBBBBBBO..O..",
    };

    private static final String[] BODY_BLINK = with(BODY, 6, ".OBBABBBBABBAOOBBBBO");

    /** The near ear flicks forward. */
    private static final String[] BODY_EAR_FWD = with(with(BODY, 1, ".........T...T......"), 2,
            "........OAO.OEO...O.");

    /** The far ear turns back. */
    private static final String[] BODY_EAR_BACK = with(with(BODY, 1, "........T...T......."), 2,
            ".......OAO.OEO....O.");

    /** Snort: eyes squeezed, a puff of breath under the lip. */
    private static final String[] BODY_SNORT_A = with(with(BODY_BLINK, 11, ".OBBBBBBBBBBBBOOOBOW"), 12,
            "..OBBBBBBBBBBBO..O..");
    private static final String[] BODY_SNORT_B = with(with(BODY_EAR_BACK, 11, ".OBBBBBBBBBBBBOOOBO."), 12,
            "..OBBBBBBBBBBBO..OWW");

    /** Charging: head lowered a row, ears pinned back, a frown over the eye. */
    private static final String[] BODY_CHARGE = {
            "....................",
            "........T..T........",
            ".......OAOOEO.......",
            ".....OOOOAOOEO......",
            "...OOBBBBBBBBBO...O.",
            "..OBBBBBBBBBBBOO.ONO",
            ".OBBABBBBABBABONONNO",
            "OOBBBABBABBABBBOBBBO",
            "OOBBBABBABBABBYBBBBO",
            "TOBBBABBABBBABBBBBBO",
            ".OBBABBBBABBBABBBBBO",
            ".OBBBBBBBBBBBBBBBBBO",
            "..OBBBBBBBBBBBBBOBBO",
    };

    /** The charging head hangs two rows lower, so its chin reaches into the leg rows. */
    private static final String[] CHARGE_CHIN = {
            "______________OOOBO.",
            "_________________O__",
    };

    /** Startled: ears splayed, eye wide, mouth open. */
    private static final String[] BODY_SURPRISED = with(with(with(with(BODY, 1, "........T....T......"), 2,
            ".......OAO..OEO...O."), 6, ".OBBABBBBABBAWYBBBBO"), 10, ".OBBABBBBABBBABBKBBO");

    // ---- legs: the bottom 3 rows ----

    private static final String[] LEGS_STAND = {
            "..OGGGOOOOGGGO......",
            "..OGGGO..OGGGO......",
            "..OOOOO..OOOOO......",
    };

    private static final String[] LEGS_SPREAD = {
            "..OGGGOOOOGGGO......",
            ".OGGGO....OGGGO.....",
            ".OOOOO....OOOOO.....",
    };

    private static final String[] LEGS_TOGETHER = {
            "..OGGGOOOOGGGO......",
            "...OGGGOOGGGO.......",
            "...OOOOOOOOOO.......",
    };

    private static final String[] LEGS_REACH = {
            "..OGGGOOOOGGGO......",
            ".OGGGO.....OGGGO....",
            "OOOO.........OOOO...",
    };

    private static final String[] LEGS_TUCKED = {
            "..OGGGOOOOGGGO......",
            "...OOOO...OOOO......",
            "....................",
    };

    private static final String[] LEGS_LEAP = {
            "..OGGGOOOOGGGO......",
            ".OGGO......OGGO.....",
            "OGGO........OGGO....",
    };

    private static final String[] LEGS_FLAIL = {
            "..OGGGOOOOGGGO......",
            ".OGGO.......OGGO....",
            ".OOO.........OOO....",
    };

    // ---- frames ----

    private static final String[] STAND_A = join(BODY, LEGS_STAND);
    private static final String[] STAND_BLINK = join(BODY_BLINK, LEGS_STAND);
    private static final String[] STAND_EAR_FWD = join(BODY_EAR_FWD, LEGS_STAND);
    private static final String[] STAND_EAR_BACK = join(BODY_EAR_BACK, LEGS_STAND);
    private static final String[] STAND_SNORT_A = join(BODY_SNORT_A, LEGS_STAND);
    private static final String[] STAND_SNORT_B = join(BODY_SNORT_B, LEGS_STAND);

    private static final String[] WALK_1 = join(BODY, LEGS_SPREAD);
    private static final String[] WALK_2 = join(BODY_EAR_FWD, LEGS_STAND);
    private static final String[] WALK_3 = join(BODY, LEGS_TOGETHER);
    private static final String[] WALK_4 = join(BODY_EAR_BACK, LEGS_STAND);

    private static final String[] RUN_1 = charge(LEGS_REACH);
    private static final String[] RUN_2 = charge(LEGS_TUCKED);
    private static final String[] RUN_3 = charge(LEGS_TOGETHER);
    private static final String[] RUN_4 = charge(LEGS_TUCKED);

    private static final String[] SIT_A = {
            "....................",
            ".........T..T.......",
            "........OAOOEO....O.",
            ".......OOAOOEO.O.ONO",
            "......OBBBBBBBONONNO",
            ".....OBBBBBBBBBBBBBO",
            "....OBBBBABBABYBBBBO",
            "...OBBBBABBABBBBBBBO",
            "...OBBBBABBABBBBBBBO",
            "..OBBBBBABBBABBBBBBO",
            "..OBBBBBBABBBABBOBBO",
            ".OBBBABBBBBBBBOOOBO.",
            ".OBBABBBBBOGGGO..O..",
            "OOBABBBBBBOGGGO.....",
            "TOBOGGGGGOOGGGO.....",
            "OOOOOOOOOOOOOOO.....",
    };

    private static final String[] SIT_BLINK = with(SIT_A, 6, "....OBBBBABBAOOBBBBO");
    private static final String[] SIT_EAR = with(with(SIT_A, 1, ".........T...T......"), 2, "........OAO.OEO...O.");

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".....OOOOOO.........",
            "...OOBBBBBBOOO....O.",
            "..OBBBBBBBTAEOOO.ONO",
            ".OBBBABBBBBBBBBNONNO",
            ".OBBBABBBABBABBBBBBO",
            "OOBBBABBABBABOOBBBBO",
            "TOBBBBABBBABBBBBBOBO",
            ".OBBBBBBBBBBBOOOOBO.",
            "OGGGLLLLLLLLLGGGGOO.",
            "OOOOOOOOOOOOOOOOOO..",
    };

    private static final String[] SLEEP_B = breathe(SLEEP_A, 10);

    private static final String[] JUMP_A = join(BODY_EAR_FWD, LEGS_LEAP);

    private static final String[] FALL_A = join(BODY_SURPRISED, LEGS_FLAIL);
    private static final String[] FALL_B = join(with(BODY_SURPRISED, 1, ".........T..T......."), LEGS_TUCKED);

    private static final String[] HELD_A = join(BODY, LEGS_STAND);
    private static final String[] HELD_B = join(BODY_EAR_BACK, LEGS_TOGETHER);

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_A, STAND_A, STAND_BLINK, STAND_A, STAND_A, STAND_EAR_FWD,
                    STAND_A, STAND_EAR_FWD, STAND_A, STAND_A, STAND_EAR_BACK, STAND_A, STAND_A, STAND_SNORT_A,
                    STAND_SNORT_B, STAND_A, STAND_BLINK, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.2, SIT_A, SIT_A, SIT_A, SIT_BLINK, SIT_A, SIT_EAR)
            .anim(Pose.SLEEP, 0.8, SLEEP_A, SLEEP_A, SLEEP_B, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // body, belly, leg, ear, outline, eye, nose (horn), accent (skin folds), tail tip (tufts)
                new PetKind.Palette("Grey", new Color(0x9C9893), new Color(0xC4BFB7), new Color(0x8A8580),
                        new Color(0xD6A7A2), new Color(0x393532), new Color(0x141210), new Color(0xDCCFB3),
                        new Color(0x7A7570), new Color(0x5F5A55)),
                new PetKind.Palette("Mud brown", new Color(0x8C6B4F), new Color(0xAA8868), new Color(0x6E523C),
                        new Color(0xC9917E), new Color(0x2E2018), new Color(0x120C08), new Color(0xD0BD98),
                        new Color(0x6F5440), new Color(0x4E3A2A)),
                new PetKind.Palette("Slate", new Color(0x7D8A99), new Color(0xA6B2BF), new Color(0x6B7786),
                        new Color(0xC9A2AE), new Color(0x272F38), new Color(0x0F1318), new Color(0xD8CFBB),
                        new Color(0x62707F), new Color(0x46525F)),
                new PetKind.Palette("Pale", new Color(0xCBC5BA), new Color(0xE6E1D8), new Color(0xB6B0A5),
                        new Color(0xE2B3AE), new Color(0x4F4A44), new Color(0x1E1B18), new Color(0xA8967A),
                        new Color(0xACA699), new Color(0x7A7369)));
    }

    // ---- helpers ----

    /** A copy of {@code rows} with one row replaced. */
    private static String[] with(String[] rows, int index, String row) {
        String[] copy = rows.clone();
        copy[index] = row;
        return copy;
    }

    /** Body rows followed by leg rows. */
    private static String[] join(String[] top, String[] bottom) {
        List<String> rows = new ArrayList<>(List.of(top));
        rows.addAll(List.of(bottom));
        return rows.toArray(String[]::new);
    }

    /** A charging frame: the lowered head over the given legs. */
    private static String[] charge(String[] legs) {
        String[] frame = join(BODY_CHARGE, legs);
        frame[13] = overlay(frame[13], CHARGE_CHIN[0]);
        frame[14] = overlay(frame[14], CHARGE_CHIN[1]);
        return frame;
    }

    /** {@code row} with every character of {@code over} that is not '_' painted on top. */
    private static String overlay(String row, String over) {
        StringBuilder b = new StringBuilder(row);
        for (int i = 0; i < over.length(); i++) {
            if (over.charAt(i) != '_') b.setCharAt(i, over.charAt(i));
        }
        return b.toString();
    }

    /** An in-breath: everything above {@code row} moves up one row, that row is doubled. */
    private static String[] breathe(String[] rows, int row) {
        List<String> list = new ArrayList<>(List.of(rows));
        list.remove(0);
        list.add(row - 1, list.get(row - 1));
        return list.toArray(String[]::new);
    }
}
