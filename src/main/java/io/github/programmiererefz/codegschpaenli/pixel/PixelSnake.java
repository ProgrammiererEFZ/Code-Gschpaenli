// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: snake. A friendly little snake with a round head a size bigger than its body, a big glossy eye,
 * a blush and a forked tongue (N) that flicks out. The body is a two-pixel tube: a patterned back (B with A saddles)
 * over a light belly (L), tapering to a pointed tail. It slithers in a vertical S-wave that travels down the body,
 * coils up with its head raised, sits in a neat spiral, sleeps curled with its chin on the coil, leaps in an S,
 * goes stiff and wide-eyed when it falls and drapes over the cursor when held. Palette slots: B back, A saddles,
 * L belly and chin, E head, T head shine, Y eye, N tongue; G is unused.
 */
final class PixelSnake {
    private PixelSnake() {}

    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "...OOO.....OOOOO....",
            "..OAABO...OETEEEO...",
            ".OBLLLBOOOEEEEYWEO..",
            ".OLOOOLBAAEEEEYYEO..",
            "OBO...OLLLLLLPLLO...",
            ".O.....OOOOOOOOO....",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..OO.......OOOOO....",
            ".OBBO...O.OETEEEO...",
            "OBLLAOOOAOEEEEYWEO..",
            ".OOOLBBBLAEEEEYYEO..",
            "....OLLLOLLLLPLLO...",
            ".....OOO.OOOOOOO....",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "...........OOOOO....",
            ".OO...OOO.OETEEEO...",
            "OBBOOOBBAOEEEEYWEO..",
            ".OLAABLLLAEEEEYYEO.N",
            "..OLLLOOOLLLLPLLONN.",
            "...OOO...OOOOOOO...N",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".....OO....OOOOO....",
            "....OBBOO.OETEEEO...",
            "..OOALLBAOEEEEYWEO..",
            ".OBBLOOLLAEEEEYYEO..",
            "OBLLO..OOLLLLPLLO...",
            ".OOO.....OOOOOOO....",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "...OO...............",
            "..OBAO.....OOOOO....",
            ".OBLLBO...OETEEEO...",
            ".OLOOLBOOOEEEEYWEO..",
            "OBO..OLBAAEEEEYYEO..",
            ".O....OLLLLLLPLLO...",
            ".......OOOOOOOOO....",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..O.................",
            ".OBO.......OOOOO....",
            "OBLBO..OO.OETEEEO...",
            ".OOLAOOBAOEEEEYWEO..",
            "...OLBBLLAEEEEYYEO.N",
            "....OLLOOLLLLPLLONN.",
            ".....OO..OOOOOOO...N",
            "....................",
    };

    private static final String[] RUN_3 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OO...OOOOO....",
            ".OO..OBBO.OETEEEO...",
            "OBBOOALLAOEEEEYWEO..",
            ".OLBALOOLAEEEEYYEO..",
            "..OLLO..OLLLLPLLO...",
            "...OO....OOOOOOO....",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".....OO.............",
            "....OABO...OOOOO....",
            "...OALLBO.OETEEEO...",
            "..OBLOOLAOEEEEYWEO..",
            ".OBLO..OLAEEEEYYEO.N",
            "OBLO....OLLLLPLLONN.",
            ".OO......OOOOOOO...N",
            "....................",
    };

    private static final String[] STAND_A = {
            "....................",
            "..........OOOOO.....",
            ".........OETEEEO....",
            "........OEEEEYWEO...",
            "........OEEEEYYEO...",
            "........OLLLPLLO....",
            "........OBBOOOO.....",
            "..OOOOOOABLO........",
            ".OBBABBAALO.........",
            "OLBLLLLLLO..........",
            "OLBBOOOOOOOOOOOO....",
            ".OLABBBBAABBBAABO...",
            "..OLLLLLLLLLLLLLO...",
            "...OOOOOOOOOOOOO....",
    };

    private static final String[] STAND_TONGUE = {
            "....................",
            "..........OOOOO.....",
            ".........OETEEEO....",
            "........OEEEEYWEO...",
            "........OEEEEYYEO.N.",
            "........OLLLPLLONN..",
            "........OBBOOOO...N.",
            "..OOOOOOABLO........",
            ".OBBABBAALO.........",
            "OLBLLLLLLO..........",
            "OLBBOOOOOOOOOOOO....",
            ".OLABBBBAABBBAABO...",
            "..OLLLLLLLLLLLLLO...",
            "...OOOOOOOOOOOOO....",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "..........OOOOO.....",
            ".........OETEEEO....",
            "........OEEEEEEEO...",
            "........OEEEEOOEO...",
            "........OLLLPLLO....",
            "........OBBOOOO.....",
            "..OOOOOOABLO........",
            ".OBBABBAALO.........",
            "OLBLLLLLLO..........",
            "OLBBOOOOOOOOOOOO....",
            ".OLABBBBAABBBAABO...",
            "..OLLLLLLLLLLLLLO...",
            "...OOOOOOOOOOOOO....",
    };

    private static final String[] SIT_A = {
            "....................",
            "....................",
            ".........OOOOO......",
            "........OETEEEO.....",
            ".......OEEEEYWEO....",
            ".......OEEEEYYEO....",
            ".......OLLLPLLO.....",
            "....OO.OBLOOOOO.....",
            "...OBBOBBBBABBLO....",
            "..OLLLLOLLLLLLO.....",
            "..OAAOOOOOOOOO.O....",
            "..OLLBBBBBABOOOAO...",
            "...OOLLLLBAABBLLO...",
            ".....OOOOOOOOOOO....",
    };

    private static final String[] SIT_TONGUE = {
            "....................",
            "....................",
            ".........OOOOO......",
            "........OETEEEO.....",
            ".......OEEEEYWEO....",
            ".......OEEEEYYEO.N..",
            ".......OLLLPLLONN...",
            "....OO.OBLOOOOO..N..",
            "...OBBOBBBBABBLO....",
            "..OLLLLOLLLLLLO.....",
            "..OAAOOOOOOOOO.O....",
            "..OLLBBBBBABOOOAO...",
            "...OOLLLLBAABBLLO...",
            ".....OOOOOOOOOOO....",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "....................",
            ".........OOOOO......",
            "........OETEEEO.....",
            ".......OEEEEEEEO....",
            ".......OEEEEOOEO....",
            ".......OLLLPLLO.....",
            "....OO.OBLOOOOO.....",
            "...OBBOBBBBABBLO....",
            "..OLLLLOLLLLLLO.....",
            "..OAAOOOOOOOOO.O....",
            "..OLLBBBBBABOOOAO...",
            "...OOLLLLBAABBLLO...",
            ".....OOOOOOOOOOO....",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OOOOO.....",
            ".........OETEEEO....",
            "........OEEEEEEEO...",
            "....OOOOOEEEOOEEO...",
            "...OABBBOLLLPLLO....",
            "..OALOLLLOBBBOO.....",
            "..OBBBOOOOOOOOOO....",
            "..OLLBAABBBBBAABO...",
            "...OOOLLLLLLLLOO....",
            "......OOOOOOOO......",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..........OOOOO.....",
            ".........OETEEEO....",
            "....OOOOOEEEEEEEO...",
            "...OABBBOEEEOOEEO...",
            "..OALOLLOLLLPLLO....",
            "..OBBBOOOOOOOOOO....",
            "..OLLBAABBBBBAABO...",
            "...OOOLLLLLLLLOO....",
            "......OOOOOOOO......",
    };

    private static final String[] JUMP_A = {
            "....................",
            "............OOOOO...",
            "...........OETEEEO..",
            "..........OEEEEYWEO.",
            "..........OEEEEYYEO.",
            "...OOOO...OLLLPLLONN",
            "..OAAABO...OBLOOO...",
            ".OBBLLBBO..OBLO.....",
            "OBBLOOLBO.OABO......",
            "OALO..OLAOOALO......",
            "OAO...OLABBBLO......",
            "OBO....OLLLLO.......",
            ".O......OOOO........",
            "....................",
    };

    private static final String[] FALL_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "...........OOOOO....",
            "..O.......OETEEEO...",
            ".OBOOOOOOOEEEWWWEO..",
            "OBLAABBBAAEEEWYWEO..",
            ".OOLLLLLLLLLLLLLK...",
            "...OOOOOOOOOOOOO....",
            "....................",
            "....................",
            "....................",
            "....................",
    };

    private static final String[] FALL_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "...........OOOOO....",
            "..........OETEEEO...",
            "...OOOOOOOEEEWWWEO..",
            "..OAABBBAAEEEWYWEO..",
            ".OBLLLLLLLLLLLLLK...",
            "OBLOOOOOOOOOOOOO....",
            ".OO.................",
            "....................",
            "....................",
            "....................",
    };

    private static final String[] HELD_A = {
            "....................",
            ".......OOO..........",
            "......OBBAOO........",
            ".....OBBLLAAO.......",
            "....OALOOOLBO.......",
            "...OBLO..OLBO.......",
            "...OBLO..OLBO.......",
            "...OBLO...OAAOOOOO..",
            "..OAAO....OAOETEEEO.",
            "..OALO.....OEEEEYWEO",
            "..OBLO....OLEEEEYYEO",
            "..OBLO.....OLLLPLLO.",
            "..OBLO......OOOOOO..",
            "...OO...............",
    };

    private static final String[] HELD_B = {
            "....................",
            ".......OOO..........",
            ".....OOBBBO.........",
            "....OAABLLAO........",
            "...OBALOOOLBO.......",
            "...OBLO..OLBO.......",
            "..OBBO....OBBO......",
            "..OALO....OLAOOOOO..",
            "..OALO....OLOETEEEO.",
            "..OAO......OEEEEYWEO",
            ".OBLO......OEEEEYYEO",
            ".OBLO......OLLLPLLO.",
            ".OALO.......OOOOOO..",
            "..OO................",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_A, STAND_TONGUE, STAND_A, STAND_A, STAND_BLINK)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.2, SIT_A, SIT_A, SIT_TONGUE, SIT_A, SIT_BLINK)
            .anim(Pose.SLEEP, 0.8, SLEEP_A, SLEEP_A, SLEEP_B, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        // Palette(name, body=B back, belly=L belly/chin, leg=G unused, ear=E head, outline=O, eye=Y,
        //         nose=N tongue, accent=A saddles, tailTip=T head shine)
        return List.of(
                new PetKind.Palette("Corn", new Color(0xEC8A3C), new Color(0xF8E6C2), new Color(0x8A2A1E),
                        new Color(0xF09A4C), new Color(0x4A1C10), new Color(0x2A1208), new Color(0xF06A8A),
                        new Color(0xC8362A), new Color(0xFFC98A)),
                new PetKind.Palette("Ball python", new Color(0xC8A060), new Color(0xEFE4C8), new Color(0x3A2616),
                        new Color(0x8C6238), new Color(0x24170D), new Color(0x1A120A), new Color(0xE8708A),
                        new Color(0x5A3A22), new Color(0x9A7048)),
                new PetKind.Palette("Green tree", new Color(0x4CB84A), new Color(0xE6F08A), new Color(0x2A6A2C),
                        new Color(0x58C454), new Color(0x143A1C), new Color(0x15201A), new Color(0xF06A80),
                        new Color(0xC9E86A), new Color(0xA6E87E)),
                new PetKind.Palette("Lavender", new Color(0xD2B8EC), new Color(0xFAF2FB), new Color(0x8A6AA8),
                        new Color(0xDAC4F0), new Color(0x5E4478), new Color(0xC2304C), new Color(0xF27A9C),
                        new Color(0xF2B6A6), new Color(0xF4ECFC)));
    }
}
