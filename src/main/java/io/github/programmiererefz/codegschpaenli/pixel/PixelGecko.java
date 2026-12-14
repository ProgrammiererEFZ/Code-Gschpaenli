// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: gecko, after a leopard gecko. A chunky spotted body (A spots), a big blunt head with a heavy
 * lid (E) over a round eye (Y, slit pupil, glint), a wide smile (N), toes with round pads and a fat carrot-shaped tail
 * with light bands (T). It blinks slowly, licks its own eye with a tiny pink tongue and waves its tail; walking, the
 * legs move in diagonal pairs and the tail swings in an S, which also makes the rotated climb look like it is gripping
 * the wall.
 */
final class PixelGecko {
    private PixelGecko() {}

    private static final String[] STAND_A = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "...OOBBABBBABBYKYBAO",
            "..OBTBBBBBABBNEEEBBO",
            ".OOATABBABBBABNNNNNO",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] STAND_HALF = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBEEEBBO",
            "...OOBBABBBABBYKYBAO",
            "..OBTBBBBBABBNEEEBBO",
            ".OOATABBABBBABNNNNNO",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] STAND_SHUT = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBBBBBBO",
            "...OOBBABBBABBOOOBAO",
            "..OBTBBBBBABBNEEEBBO",
            ".OOATABBABBBABNNNNNO",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] STAND_TAIL1 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "....OBBABBBABBYKYBAO",
            ".O.OTBBBBBABBNEEEBBO",
            "OAOBTABBABBBABNNNNNO",
            "OBTATBBBBBBBBLLLLLO.",
            ".OTBOOGGOOOOGGOOOO..",
            "..OOOGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] STAND_TAIL2 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".O...OOBBABBBBYKWBBO",
            "OAOOOBBABBBABBYKYBAO",
            "OBTBTBBBBBABBNEEEBBO",
            ".OTATABBABBBABNNNNNO",
            "..OBTBBBBBBBBLLLLLO.",
            "...OOOGGOOOOGGOOOO..",
            "....OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] LICK_1 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBEEEBBO",
            "...OOBBABBBABBYKYBAO",
            "..OBTBBBBBABBNEEEBPO",
            ".OOATABBABBBABNNNNPP",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] LICK_2 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEPBBO",
            ".....OOBBABBBBBBPPBO",
            "...OOBBABBBABBOOOPPO",
            "..OBTBBBBBABBNEEEBPO",
            ".OOATABBABBBABNNNNNO",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....GOGOG...",
    };

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            ".O..OBBABBBABBYKYBAO",
            "OAOOOBBBBBABBNEEEBBO",
            "OBTBTABBABBBABNNNNNO",
            ".OTATBBBBBBBBLLLLLO.",
            "..OBTOGGOOOOGGOOOO..",
            "..OGGGO......OGGGO..",
            ".GOGOG........GOGOG.",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "...OOBBABBBABBYKYBAO",
            "..OBTBBBBBABBNEEEBBO",
            ".OOATABBABBBABNNNNNO",
            "OATBTBBBBBBBBLLLLLO.",
            "OBTOOOGGOOOOGGOOOO..",
            ".OO.OGGGO..OGGGO....",
            "...GOGOG....OGGO....",
            "............GOGOG...",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            "....OOOBBABBBBYKWBBO",
            "...OTBBABBBABBYKYBAO",
            "..OBTBBBBBABBNEEEBBO",
            "..OATABBABBBABNNNNNO",
            ".OTBOBBBBBBBBLLLLLO.",
            "OATO.OGGOOOOGGOOOO..",
            "OBO..OGGGO.OGGGO....",
            ".O..GOGOG.GOGOG.....",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "...OOBBABBBABBYKYBAO",
            ".OOBTBBBBBABBNEEEBBO",
            "OATATABBABBBABNNNNNO",
            "OBTBTBBBBBBBBLLLLLO.",
            ".OOOOOGGOOOOGGOOOO..",
            "....OGGGO..OGGGO....",
            "....OGGO....GOGOG...",
            "...GOGOG............",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".O...OOBBABBBBYKWBBO",
            "OAOOOBBABBBABBYKYBAO",
            "OBTBTBBBBBABBNEEEBBO",
            ".OTATABBABBBABNNNNNO",
            "..OBTBBBBBBBBLLLLLO.",
            "...OOOGGOOOOGGOOOO..",
            "..OGGGO......OGGGO..",
            "GOGOG..........GOGOG",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "...OOBBABBBABBYKYBAO",
            ".OOBTBBBBBABBNEEEBBO",
            "OATATABBABBBABNNNNNO",
            "OBTBTBBBBBBBBLLLLLO.",
            ".OOOOOGGOOOOGGOOOO..",
            "....OGGGO...OGGGO...",
            "...GOGOG.....GOGOG..",
            "....................",
    };

    private static final String[] RUN_3 = {
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "....OBBABBBABBYKYBAO",
            "...OTBBBBBABBNEEEBBO",
            "..OBTABBABBBABNNNNNO",
            ".OOATBBBBBBBBLLLLLO.",
            "OATBOOGGOOOOGGOOOO..",
            "OBTO.OGGGO.OGGGO....",
            ".OO.GOGOG.GOGOG.....",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBYKWBBO",
            "...OOBBABBBABBYKYBAO",
            ".OOBTBBBBBABBNEEEBBO",
            "OATATABBABBBABNNNNNO",
            "OBTBTBBBBBBBBLLLLLO.",
            ".OOOOOGGOOOOGGOOOO..",
            "...OGGGO...OGGGO....",
            "..GOGOG.....GOGOG...",
            "....................",
    };

    private static final String[] SIT_A = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBEEEBBO",
            "...........OOBYKWBBO",
            "..........OBBBYKYBAO",
            ".........OBABNEEEBBO",
            "........OABBBBNNNNNO",
            ".......OBBABALLLLLO.",
            ".....OOBBBBBBOOOOO..",
            ".O.OOBBABBBOGG......",
            "OAOBTBOOOBOOGGO.....",
            "OBTATOGGGO.OGGO.....",
            ".OTBTOGGGGOOGGO.....",
            "..OOOOOGOGOGOGOG....",
    };

    private static final String[] SIT_HALF = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBEEEBBO",
            "...........OOBEEEBBO",
            "..........OBBBYKYBAO",
            ".........OBABNEEEBBO",
            "........OABBBBNNNNNO",
            ".......OBBABALLLLLO.",
            ".....OOBBBBBBOOOOO..",
            ".O.OOBBABBBOGG......",
            "OAOBTBOOOBOOGGO.....",
            "OBTATOGGGO.OGGO.....",
            ".OTBTOGGGGOOGGO.....",
            "..OOOOOGOGOGOGOG....",
    };

    private static final String[] SIT_SHUT = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBEEEBBO",
            "...........OOBBBBBBO",
            "..........OBBBOOOBAO",
            ".........OBABNEEEBBO",
            "........OABBBBNNNNNO",
            ".......OBBABALLLLLO.",
            ".....OOBBBBBBOOOOO..",
            ".O.OOBBABBBOGG......",
            "OAOBTBOOOBOOGGO.....",
            "OBTATOGGGO.OGGO.....",
            ".OTBTOGGGGOOGGO.....",
            "..OOOOOGOGOGOGOG....",
    };

    private static final String[] SIT_UP = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBEEEBBO",
            "...........OOBYKWBBO",
            "..........OBBBYYYBAO",
            ".........OBABNEEEBBO",
            "........OABBBBNNNNNO",
            ".......OBBABALLLLLO.",
            ".O...OOBBBBBBOOOOO..",
            "OAOOOBBABBBOGG......",
            "OBTBTBOOOBOOGGO.....",
            ".OTATOGGGO.OGGO.....",
            "..OBTOGGGGOOGGO.....",
            "...OOOOGOGOGOGOG....",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBEEEBBO",
            ".....OOBBABBBBBBBBBO",
            "...OOBBABBBABBOOOBAO",
            ".OOBTBBBBBABBNEEEBBO",
            "OATATABBABBBABNNNNNO",
            "OBTBTBBBBBBBBLLLLLO.",
            ".OOGOGOGOOGOGOGOOO..",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..............OOOO..",
            "........OOOO.OBABBO.",
            ".......OBBBBOBEEEBBO",
            ".....OOBBABBBBBBBBBO",
            "...OOBBABBBABBOOOBAO",
            ".OOBTBBBBBABBNEEEBBO",
            "OATATABBABBBABNNNNNO",
            "OBTBTBBBBBBBBLLLLLO.",
            ".OOGOGOGOOGOGOGOOO..",
    };

    private static final String[] JUMP_A = {
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBBBBBBO",
            ".O.O.OOBBABBBBYKWBBO",
            "OAOBOBBABBBABBYKYBAO",
            "OBTATBBBBBABBNEEEBBO",
            ".OTBTABBABBBABNNNNNO",
            "..OOTBBBBBBBBLLLLLO.",
            "....OOGGOOOOGGOOOO..",
            "...OGGGO....OGGGO...",
            "..OGGO........OGGO..",
            "GOGOG..........GOGOG",
            "....................",
    };

    private static final String[] FALL_A = {
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".O.....OOOOOOBBBBBBO",
            "OAOOOOOBBABBBBYKWBBO",
            "OBTBTBBABBBABBYKYBAO",
            ".OTATBBBBBABBNEEEBBO",
            "..OBTABBABBBANNNNNOO",
            "...OOBBBBBBBBLPPPOO.",
            ".....OGGOOOOGGOOOO..",
            "...OGGGO....OGGGO...",
            "...OGGO......OGGO...",
            ".GOGOG........GOGOG.",
            "....................",
    };

    private static final String[] FALL_B = {
            "....................",
            "..............OOOO..",
            ".............OBABBO.",
            ".......OOOOOOBBBBBBO",
            ".OOO.OOBBABBBBYKWBBO",
            "OATBOBBABBBABBYKYBAO",
            "OBTATBBBBBABBNEEEBBO",
            ".OOBTABBABBBANNNNNOO",
            "...OTBBBBBBBBLPPPOO.",
            "....OOGGOOOOGGOOOO..",
            "..OGGGO......OGGGO..",
            "GOGOG..........GOGOG",
            "....................",
            "....................",
    };

    private static final String[] HELD_A = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBBBBBBO",
            ".........OOOBBYKWBBO",
            ".......OOABBBBYKYBAO",
            ".....OOBBBBABNEEEBBO",
            "....OBBABBABABNNNNNO",
            "...OTBBBBBBBBLLLLLO.",
            "...OTABBABBBGGOOOO..",
            "..OBTBBBBOOOGGGO....",
            ".OOAOOGGO..OGGO.....",
            "OATBOGGGO..OGGO.....",
            "OBTOOGGO...OGGO.....",
            ".OGOGOGOGGOGOGOG....",
    };

    private static final String[] HELD_B = {
            "..............OOOO..",
            ".............OBABBO.",
            "............OBBBBBBO",
            ".........OOOBBYKWBBO",
            ".......OOABBBBYKYBAO",
            ".....OOBBBBABNEEEBBO",
            "....OBBABBABABNNNNNO",
            "...OTBBBBBBBBLLLLLO.",
            "...OTABBABBBGGOOOO..",
            ".OOBTBBBBOOGGGO.....",
            "OAOAOOGGO..OGGO.....",
            "OBTBOOGGGOOGGO......",
            ".OTO.OGGO.OGGO......",
            "..OGOGOGGOGOGOG.....",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 3, STAND_A, STAND_A, STAND_A, STAND_A, STAND_HALF, STAND_SHUT, STAND_SHUT, STAND_HALF,
                    STAND_A, STAND_A, STAND_TAIL1, STAND_A, STAND_TAIL2, STAND_A, STAND_A, STAND_A, LICK_1, LICK_2,
                    LICK_2, LICK_1, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2.5, SIT_A, SIT_A, SIT_A, SIT_HALF, SIT_SHUT, SIT_HALF, SIT_A, SIT_A, SIT_UP, SIT_UP, SIT_A)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Leopard", new Color(0xF4C850), new Color(0xFFF1C9), new Color(0xEDBA46),
                        new Color(0xE3AA3A), new Color(0x3B2A1A), new Color(0x9A968E), new Color(0x5A3A24),
                        new Color(0x4A3020), new Color(0xEDE0C8)),
                new PetKind.Palette("Tangerine", new Color(0xF58A2A), new Color(0xFFE7C8), new Color(0xF07F24),
                        new Color(0xD96B1E), new Color(0x4A2410), new Color(0x3A3A3A), new Color(0x6A2E12),
                        new Color(0xB4501A), new Color(0xFFD2A0)),
                new PetKind.Palette("Albino", new Color(0xF6D7B8), new Color(0xFFF4EC), new Color(0xF2CBA9),
                        new Color(0xEBB79A), new Color(0x8A4A3C), new Color(0xC8505E), new Color(0xA0505A),
                        new Color(0xD79A6E), new Color(0xFCE9DC)),
                new PetKind.Palette("Blizzard", new Color(0xE8E9EC), new Color(0xFFFFFF), new Color(0xDADCE0),
                        new Color(0xC8CBD2), new Color(0x4A4E58), new Color(0x2E3440), new Color(0x6A6E78),
                        new Color(0xB8BCC4), new Color(0xF4F5F7)));
    }
}
