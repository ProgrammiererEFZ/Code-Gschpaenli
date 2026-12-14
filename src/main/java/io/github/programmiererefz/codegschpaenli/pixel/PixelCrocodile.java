// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: baby crocodile. A hatchling with a long flat snout, a big eye on a bump on top of its head (Y,
 * slit pupil, glint) and a lid (E) that closes slowly, a closed-mouth smile with tiny teeth (W) poking out, a ridged
 * back and tail (A scutes), a light belly and jaw (L), sprawling legs (G) and a long tapering tail with a light tip
 * (T). Standing it blinks, sways its tail and opens a big toothy yawn (mouth inside N); it walks low with the legs
 * sprawled, runs in the "high walk" with the body lifted on straight legs and the tail off the ground, sits flat on
 * its belly gaping in the sun, sleeps flat with its chin down and paddles its little legs with the tail curling up
 * when held.
 */
final class PixelCrocodile {
    private PixelCrocodile() {}

    private static final String[] STAND_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] STAND_HALF = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OEEEO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] STAND_SHUT = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OEEEO..O.",
            ".....OOAOAOBOOOBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] STAND_TAIL1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            ".O.OOAOBBBBBBBBBBBBO",
            "OTOAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "..OOOOGGOGGOOOOOOOO.",
            "....OGGGOGGGO.......",
    };

    private static final String[] STAND_TAIL2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".O.....O.O.OYKWO..O.",
            "OTO..OOAOAOBYKYBOOBO",
            "OAO.OAOBBBBBBBBBBBBO",
            ".OAOOBBBBABOWOOWOOBO",
            "..OBABBLLLLLLLLLLLLO",
            "...OOOGGOGGOOOOOOOO.",
            "....OGGGOGGGO.......",
    };

    private static final String[] GAPE_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO...O.",
            ".......O.O.OYKWOOOBO",
            ".....OOAOAOBYKYBBBBO",
            "...OOAOBBBBBBBBBWNWO",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] GAPE_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OYKWBBBBO",
            ".....OOAOAOBYKYBBW..",
            "...OOAOBBBBBBBBWN...",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] GAPE_SQUINT = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OEEEBBBBO",
            ".....OOAOAOBOOOBBW..",
            "...OOAOBBBBBBBBWN...",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAOOOGGOGGOOOOOOOO.",
            ".OO.OGGGOGGGO.......",
    };

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "OTOOOGGOOOGGOOOOOOO.",
            ".OOGGGO...OGGGO.....",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            ".OOAOBBBBABOWOOWOOBO",
            "OTABABBLLLLLLLLLLLLO",
            ".OOOOOGGOGGOOOOOOOO.",
            "......OOOGGGO.......",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            ".O.OOAOBBBBBBBBBBBBO",
            "OTOAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "..OOOOGGOGGOOOOOOOO.",
            ".....OGGOGGO........",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            ".OOAOBBBBABOWOOWOOBO",
            "OTABABBLLLLLLLLLLLLO",
            ".OOOOOGGOOGGOOOOOOO.",
            "....OGGGO.OO........",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            ".OOAOBBBBABOWOOWOOBO",
            "OTABABBLLLLLLLLLLLLO",
            ".OOOOOGGOGGOOOOOOOO.",
            "...OOGGO.OGGOO......",
            "..OGGGO...OGGGO.....",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "OTOOOOGGOGGOOOOOOOO.",
            ".O...OGGOGGO........",
            "......OOOGGGO.......",
    };

    private static final String[] RUN_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            ".OOAOBBBBABOWOOWOOBO",
            "OTABABBLLLLLLLLLLLLO",
            ".OOOOOGGOGGOOOOOOOO.",
            ".....OGGOGGO........",
            ".....OGGOGGO........",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            ".O.OOAOBBBBBBBBBBBBO",
            "OTOAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "..OOOOGGOGGOOOOOOOO.",
            ".....OGGOOGGO.......",
            "....OGGGO.OO........",
    };

    private static final String[] SIT_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OYKWBBBBO",
            ".....OOAOAOBYKYBBW..",
            "...OOAOBBBBBBBBWN...",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAGGGOOOOGGGOOOOOO.",
    };

    private static final String[] SIT_HALF = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OEEEBBBBO",
            ".....OOAOAOBYKYBBW..",
            "...OOAOBBBBBBBBWN...",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAGGGOOOOGGGOOOOOO.",
    };

    private static final String[] SIT_SHUT = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OEEEBBBBO",
            ".....OOAOAOBOOOBBW..",
            "...OOAOBBBBBBBBWN...",
            "..OAOBBBBABONNWNWN..",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAGGGOOOOGGGOOOOOO.",
    };

    private static final String[] SIT_TAIL = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..................O.",
            "................OOBO",
            "............OOOOBBBO",
            ".......O.O.OEEEBBBBO",
            ".....OOAOAOBYKYBBW..",
            ".O.OOAOBBBBBBBBWN...",
            "OTOAOBBBBABONNWNWN..",
            ".OABABBLLLLLLLLLLLLO",
            "..OGGGOOOOGGGOOOOOO.",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OEEEO..O.",
            ".....OOAOAOBOOOBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAGGGOOOOGGGOOOOOO.",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".......O.O..OOO.....",
            "......OAOAOOEEEO..O.",
            ".....OOBBBBBOOOBOOBO",
            "...OOAOBBBBBBBBBBBBO",
            "..OAOBBBBABOWOOWOOBO",
            ".OOBABBLLLLLLLLLLLLO",
            "OTAGGGOOOOGGGOOOOOO.",
    };

    private static final String[] JUMP_A = {
            "....................",
            "....................",
            "....................",
            "............OOO.....",
            ".......O.O.OYKWO..O.",
            ".....OOAOAOBYKYBOOBO",
            ".O.OOAOBBBBBBBBBBBBO",
            "OTOAOBBBBABOWOOWOOBO",
            ".OABABBLLLLLLLLLLLLO",
            "..OOOGGOOOGGOOOOOOO.",
            "..OGGGO...OGGGO.....",
            "...OOO.....OOO......",
            "....................",
            "....................",
    };

    private static final String[] FALL_A = {
            "....................",
            "....................",
            "....................",
            "............OOO...O.",
            ".......O.O.OYKWOOOBO",
            ".....OOAOAOBYKYBBBBO",
            ".O.OOAOBBBBBBBBBWNWO",
            "OTOAOBBBBABONNWNWN..",
            ".OABABBLLLLLLLLLLLLO",
            "..OOOGGOOOGGOOOOOOO.",
            "..OGGGO...OGGGO.....",
            "...OOO.....OOO......",
            "....................",
            "....................",
    };

    private static final String[] FALL_B = {
            "....................",
            "....................",
            "....................",
            "............OOO...O.",
            ".......O.O.OYKWOOOBO",
            ".....OOAOAOBYKYBBBBO",
            "...OOAOBBBBBBBBBWNWO",
            "..OAOBBBBABONNWNWN..",
            ".OABABBLLLLLLLLLLLLO",
            "OTOOOOGGOGGOOOOOOOO.",
            ".O...OGGOGGO........",
            "......OO.OO.........",
            "....................",
            "....................",
    };

    private static final String[] HELD_A = {
            "....................",
            "....................",
            "....................",
            ".OO.........OOO...O.",
            "OTAO...O.O.OYKWOOOBO",
            "OAOAOOOAOAOBYKYBBBBO",
            ".OAOOAOBBBBBBBBBWNWO",
            "..OAOBBBBABONNWNWN..",
            "..OBABBLLLLLLLLLLLLO",
            "...OOGGOOOGGOOOOOOO.",
            "...OGGO...OGGO......",
            "....OO.....OO.......",
            "....................",
            "....................",
    };

    private static final String[] HELD_B = {
            "....................",
            "....................",
            "....................",
            "..O.........OOO...O.",
            ".OTO...O.O.OYKWOOOBO",
            "OTAO.OOAOAOBYKYBBBBO",
            "OAOOOAOBBBBBBBBBWNWO",
            ".OAAOBBBBABONNWNWN..",
            "..OOABBLLLLLLLLLLLLO",
            "....OOGGOGGOOOOOOOO.",
            ".....OGGOGGO........",
            "......OO.OO.........",
            "....................",
            "....................",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 3, STAND_A, STAND_A, STAND_A, STAND_HALF, STAND_SHUT, STAND_SHUT, STAND_HALF, STAND_A,
                    STAND_A, STAND_TAIL1, STAND_TAIL2, STAND_TAIL1, STAND_A, STAND_A, GAPE_1, GAPE_2, GAPE_2,
                    GAPE_SQUINT, GAPE_2, GAPE_1, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2, SIT_A, SIT_A, SIT_A, SIT_HALF, SIT_SHUT, SIT_SHUT, SIT_SHUT, SIT_HALF, SIT_A, SIT_TAIL,
                    SIT_A)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Olive", new Color(0x7E9A3C), new Color(0xEDE6A8), new Color(0x5C7628),
                        new Color(0x93AE4E), new Color(0x24300F), new Color(0xF0C83A), new Color(0xF4B4A4),
                        new Color(0x55702A), new Color(0xB8C870)),
                new PetKind.Palette("Swamp brown", new Color(0x8C7A4C), new Color(0xEADCB0), new Color(0x7B6A42),
                        new Color(0xA08C5C), new Color(0x2E2414), new Color(0xE0B040), new Color(0xF2B6A2),
                        new Color(0x5E5030), new Color(0xB8A474)),
                new PetKind.Palette("Pale albino", new Color(0xF3ECDC), new Color(0xFFFCF2), new Color(0xE9DFC8),
                        new Color(0xF6DCD4), new Color(0x8E7066), new Color(0xD8506A), new Color(0xF6AEB8),
                        new Color(0xE2CDA4), new Color(0xF4DCA6)),
                new PetKind.Palette("Dark Nile", new Color(0x5A6A3A), new Color(0xF2D35A), new Color(0x4A5830),
                        new Color(0x76874C), new Color(0x14190B), new Color(0xD4E048), new Color(0xF2C49A),
                        new Color(0x3A4626), new Color(0xE0C04A)));
    }
}
