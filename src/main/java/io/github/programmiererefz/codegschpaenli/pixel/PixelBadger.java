// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: badger. A low, stocky digger with a grizzled back, black legs and belly, strong pale claws and
 * the striped face: a light crown stripe from the snout over the head, a dark band through each eye and light cheeks.
 * Slots: B body fur, L grizzled back and claws, G legs / belly, E cheeks, A face stripes, T crown stripe and ear tips,
 * N nose, Y eye and the dirt it flicks up while digging (an earthy brown in every palette).
 */
final class PixelBadger {
    private PixelBadger() {}

    private static final String[] STAND = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "..OGGGO..OGGGO......",
            "..OGGLO..OGGLLO.....",
    };

    private static final String[] STAND_SNIFF = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTO..",
            "OOBBBBBBBBBBAAAYATO.",
            ".OBBBBBBBBBEEAAAAATO",
            ".OGGGGGGGGGEEEEEAAAN",
            "..OGGGOOOOGGGOOOOOO.",
            "..OGGGO..OGGGO......",
            "..OGGLO..OGGLLO.....",
    };

    private static final String[] STAND_EAR = {
            "....................",
            "....................",
            "....................",
            "............OO......",
            "....OOOOOOOOTAO.....",
            "..OOLLLLLLLOAAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "..OGGGO..OGGGO......",
            "..OGGLO..OGGLLO.....",
    };

    private static final String[] STAND_DIG_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTO..",
            "OOBBBBBBBBBBAAAYATO.",
            ".OBBBBBBBBBEEAAAAATO",
            ".OGGGGGGGGGEEEEEAAAN",
            "..OGGGOOOOGGGOOOOOO.",
            "..OGGGO...OGGGGO....",
            "..OGGLO....OGGLLO...",
    };

    private static final String[] STAND_DIG_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTO..",
            "OOBBBBBBBBBBAAAYATO.",
            ".OBBBBBBBBBEEAAAAATO",
            ".OGGGGGGGGGEEEEEAAAN",
            "Y.OGGGOOOGGGOOOOOOO.",
            ".YOGGGO.OGGGO.......",
            "YYOGGLOOGGLLO.......",
    };

    private static final String[] STAND_DIG_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTO..",
            "OOBBBBBBBBBBAAAYATO.",
            ".OBBBBBBBBBEEAAAAATO",
            "YOGGGGGGGGGEEEEEAAAN",
            "..OGGGOOOOGGGOOOOOO.",
            "Y.OGGGO...OGGGGO....",
            "YYOGGLO....OGGLLO...",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAAATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "..OGGGO..OGGGO......",
            "..OGGLO..OGGLLO.....",
    };

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            ".OGGOOOOOOOGGGOOO...",
            "OGGO........OGGGO...",
            "OGLO.........OGGLLO.",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "...OGGGO.OGGGO......",
            "....OGLO.OGGGO......",
            ".........OGGLLO.....",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OOGGGOOGGGOOOOO...",
            "...OGGGOOGGO........",
            "...OGGLOOGLO........",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "...OGGO...OGGGO.....",
            "...OGGO....OGGLO....",
            "...OGLO.............",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "OOGGOOOOOOOGGGOOOO..",
            "GGO.........OGGGO...",
            "LO...........OGGLLO.",
            "....................",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OOOGGGOGGGOOOOO...",
            "....OGGGGGGO........",
            "....OGLLOLLO........",
    };

    private static final String[] RUN_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGOOOOOOOGGGOOOO.",
            ".OGGO.......OGGGGO..",
            "OGLO.........OGGLLO.",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "...OGGGOOGGGOOOOO...",
            "....OGGGGGGGO.......",
            "....OGLLOGLLO.......",
            "....................",
    };

    private static final String[] SIT = {
            "...........OO.......",
            "........OOOTAOOO....",
            "......OOLLLATTTTO...",
            ".....OLLLBLAATTTTO..",
            "....OLLBLBBAAAYATTO.",
            "...OLBBBBBEEAAAAAAN.",
            "...OLBBBBBEEEEEEOO..",
            "..OLBBBBBGGGOOOO....",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGLO......",
            "..OBBBBBBGGGO.......",
            "LOBBBBBBOGGGGO......",
            ".OOOOOOOOOGGGLLO....",
    };

    private static final String[] SIT_SCRATCH = {
            "...........OO.......",
            "........OOOTAOOO....",
            "......OOLLLATTTTO...",
            ".....OLLLBLAATTTTO..",
            "....OLLBLBBAAAAATTO.",
            "...OLBBBBBEEAAAAAAN.",
            "...OLBBBBBEEEEEEOO..",
            "..OLBBBBBGGGOOOO....",
            "..OBBBBBGGGGGLO.....",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGGO......",
            "..OBBBBBBGGGO.......",
            "LOBBBBBBOGGGGO......",
            ".OOOOOOOOOGGGLLO....",
    };

    private static final String[] SIT_SCRATCH_2 = {
            "...........OO.......",
            "........OOOTAOOO....",
            "......OOLLLATTTTO...",
            ".....OLLLBLAATTTTO..",
            "....OLLBLBBAAAAATTO.",
            "...OLBBBBBEEAAAAAAN.",
            "...OLBBBBBEEEEEEOO..",
            "..OLBBBBBGGGOOOO....",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGGLO.....",
            "..OBBBBBGGGGGO......",
            "..OBBBBBBGGGO.......",
            "LOBBBBBBOGGGGO......",
            ".OOOOOOOOOGGGLLO....",
    };

    private static final String[] SIT_BLINK = {
            "...........OO.......",
            "........OOOTAOOO....",
            "......OOLLLATTTTO...",
            ".....OLLLBLAATTTTO..",
            "....OLLBLBBAAAAATTO.",
            "...OLBBBBBEEAAAAAAN.",
            "...OLBBBBBEEEEEEOO..",
            "..OLBBBBBGGGOOOO....",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGGO......",
            "..OBBBBBGGGGLO......",
            "..OBBBBBBGGGO.......",
            "LOBBBBBBOGGGGO......",
            ".OOOOOOOOOGGGLLO....",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OOOOOO........",
            "....OOLLLLLLOO......",
            "...OLLBLLBLLLLO.....",
            "..OLBBBBBBBBBBLO....",
            ".OLBBBBBBBBBOOOOO...",
            ".OBBBBBBBBBOTATTTO..",
            "OLBBBBBBBBBAAAAAATO.",
            ".OOOOOOOOOOEEEEEAAN.",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OOOOOO........",
            "....OOLLLLLLOO......",
            "...OLLBLLBLLLLO.....",
            "..OLBBBBBBBBBBLO....",
            ".OLBBBBBBBBBBBBO....",
            ".OLBBBBBBBBBOOOOO...",
            ".OBBBBBBBBBOTATTTO..",
            "OLBBBBBBBBBAAAAAATO.",
            ".OOOOOOOOOOEEEEEAAN.",
    };

    private static final String[] JUMP = {
            "....................",
            "............OO......",
            "....OOOOOOOOTAO.....",
            "..OOLLLLLLLOAAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "OGGOOOOOOOGGGOOOO...",
            "GLO.......OGGGGO....",
            "............OGGLLO..",
            "....................",
            "....................",
    };

    private static final String[] FALL_A = {
            "....................",
            "....................",
            "............OO......",
            "....OOOOOOOOTAO.....",
            "..OOLLLLLLLOAAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAWYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            ".OGGOOOOOOOOGGGOO...",
            "OGGO.........OGGGO..",
            "OLO...........OLLO..",
            "....................",
    };

    private static final String[] FALL_B = {
            "....................",
            "....................",
            "............OO......",
            "....OOOOOOOOTAO.....",
            "..OOLLLLLLLOAAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAWYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            ".OGGOOOOOOOOGGGOO...",
            "..OGGO......OGGGO...",
            "..OLLO.......OLLO...",
            "....................",
    };

    private static final String[] HELD_A = {
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "...OGGO...OGGO......",
            "...OGGO...OGGO......",
            "...OLLO...OLLO......",
            "....................",
    };

    private static final String[] HELD_B = {
            "....................",
            "....................",
            "....OOOOOOO.OO......",
            "..OOLLLLLLLOTAOOO...",
            ".OBLLBLLLBLLATTTTO..",
            "LOBBLBBBLBBLAATTTTO.",
            "OOBBBBBBBBBBAAAYATTO",
            ".OBBBBBBBBBEEAAAAAAN",
            ".OGGGGGGGGGEEEEEEOO.",
            "..OGGGOOOOGGGOOOO...",
            "..OGGO.....OGGO.....",
            "..OGGO....OGGO......",
            "..OLLO...OLLO.......",
            "....................",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 3, STAND, STAND, STAND_SNIFF, STAND, STAND_SNIFF, STAND, STAND_EAR, STAND, STAND,
                    STAND_DIG_1, STAND_DIG_2, STAND_DIG_3, STAND_DIG_2, STAND_DIG_1, STAND_DIG_2, STAND, STAND_BLINK,
                    STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 3, SIT, SIT, SIT_SCRATCH, SIT_SCRATCH_2, SIT_SCRATCH, SIT_SCRATCH_2, SIT_SCRATCH, SIT, SIT,
                    SIT_BLINK, SIT)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("European", new Color(0x8C8A88), new Color(0xC2C0BC), new Color(0x2A282C),
                        new Color(0xF4F2EE), new Color(0x18171A), new Color(0x8B5E34), new Color(0x45424A),
                        new Color(0x1E1D21), new Color(0xFFFFFF)),
                new PetKind.Palette("Honey badger", new Color(0x302F34), new Color(0xDEDCD4), new Color(0x1E1D21),
                        new Color(0x2A292E), new Color(0x0E0E10), new Color(0x8B5E34), new Color(0x4A4750),
                        new Color(0x1E1D21), new Color(0xE6E4DC)),
                new PetKind.Palette("American", new Color(0xA38866), new Color(0xD4C3A4), new Color(0x3A2C22),
                        new Color(0xF2EDE4), new Color(0x231912), new Color(0x8B5E34), new Color(0x2E2620),
                        new Color(0x2E241E), new Color(0xFBF8F2)),
                new PetKind.Palette("Ginger", new Color(0xC0844C), new Color(0xE6BC8E), new Color(0x5A3420),
                        new Color(0xFBF1E4), new Color(0x3A2012), new Color(0x8B5E34), new Color(0x3E2416),
                        new Color(0x4E2814), new Color(0xFFF8EE)));
    }
}
