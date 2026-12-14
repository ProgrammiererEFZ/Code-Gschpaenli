// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: raven. A big glossy corvid with a heavy curved bill, shaggy throat feathers and a long
 * wedge-shaped tail. Blinks, cocks its head and caws (bill open, throat puffed) when idle, swaggers with a tail flick
 * when walking, bounds along in two-footed hops when running, fluffs up when sitting and sleeps with its head tucked
 * in. Jumping spreads its wings to show the fingered primaries, falling flaps, and when picked up it clutches a
 * gold coin in its bill.
 *
 * <p>Palette slots: B head and throat, L breast, belly and back, E wings and tail, A sheen highlights, N bill,
 * G legs, Y eye glint, T the gold coin it holds when picked up. The outline is a mid-tone so the dark bird reads on
 * dark backgrounds as well as on light ones.</p>
 */
final class PixelRaven {
    private PixelRaven() {}

    private static final String[] STAND = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO.........G..G....",
            "...........GGG.GGG..",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBOBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO.........G..G....",
            "...........GGG.GGG..",
    };

    private static final String[] STAND_TILT = {
            "....................",
            "..........OOOO......",
            ".........OBAABOO....",
            ".........OBBBBYBOO..",
            ".........OBBBBBBNNO.",
            ".........OBBBBBBNNNO",
            "........OBBBBBBONNNO",
            "......OOOBBBBBBBONNO",
            "....OOAAALLBBBBBOOO.",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO.........G..G....",
            "...........GGG.GGG..",
    };

    private static final String[] STAND_TILT_BLINK = {
            "....................",
            "..........OOOO......",
            ".........OBAABOO....",
            ".........OBBBBOBOO..",
            ".........OBBBBBBNNO.",
            ".........OBBBBBBNNNO",
            "........OBBBBBBONNNO",
            "......OOOBBBBBBBONNO",
            "....OOAAALLBBBBBOOO.",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO.........G..G....",
            "...........GGG.GGG..",
    };

    private static final String[] STAND_CAW = {
            "...........OOOO.....",
            "..........OBAABOOO..",
            ".........OBBBYBNNNO.",
            ".........OBBBBBNNNNO",
            ".........OBBBBBOPPO.",
            ".........OBBBBBNNNO.",
            "........OBBBBBBOOO..",
            "......OOOBBBBBBBBBBO",
            "....OOAAALLBBBBBBOO.",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO.........G..G....",
            "...........GGG.GGG..",
    };

    private static final String[] WALK_1 = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO........G....G...",
            "..........GGG...GGG.",
    };

    private static final String[] WALK_2 = {
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO........GG.....",
            ".OO..........G.GG...",
            ".............G......",
            "............GGG.....",
    };

    private static final String[] WALK_3 = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            "OOAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            ".OOO........G..G....",
            ".OO........G....G...",
            "..........GGG...GGG.",
    };

    private static final String[] WALK_4 = {
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            "OOAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            ".OOO.........GG.....",
            ".............G.GG...",
            ".............G......",
            "............GGG.....",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO........GGG.GGG..",
    };

    private static final String[] RUN_2 = {
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO.......G..G....",
            ".OO........G..G.....",
            "..........GG.GG.....",
            "....................",
    };

    private static final String[] RUN_3 = {
            "...........OOOO.....",
            "..........OBAABOO...",
            "..OO.....OBBBYBNNO..",
            ".OEEOO...OBBBBBNNNO.",
            ".OEEEAOO.OBBBBBNNNNO",
            "..OEEEAAOBBBBBBOOOO.",
            "...OOEEEAABBBBBBBBO.",
            ".....OOEEELBBBBBOO..",
            "...OOLLLLLLLBLLLLO..",
            "..OELLLLLLLLLLLLLO..",
            ".OEEELLLLLLLLLLLO...",
            "OEEEEEOOOOOOOOOO....",
            "OEEOO........GG.....",
            ".OO.........GGG.....",
            "....................",
            "....................",
    };

    private static final String[] RUN_4 = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBOO..",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO........G..G...",
            ".OO..........G..G...",
            "............GGG.GGG.",
    };

    private static final String[] SIT_A = {
            "....................",
            "....................",
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBBBO.",
            "...OAAEEEEEEBBLLLLO.",
            "..OAEEEEEEEELLLLLLO.",
            ".OAEEEEOOOOLLLLLLO..",
            "OEEEEEO..OOOOOOOO...",
            "OEOO......GGG.GGG...",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "....................",
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBOBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOAAALLBBBBBBBO.",
            "...OAAEEEEEEBBLLLLO.",
            "..OAEEEEEEEELLLLLLO.",
            ".OAEEEEOOOOLLLLLLO..",
            "OEEEEEO..OOOOOOOO...",
            "OEOO......GGG.GGG...",
    };

    private static final String[] SIT_FLUFF = {
            "....................",
            "....................",
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            ".....OOOOBBBBBBBBBBO",
            "...OOAAAALLBBBBBBBO.",
            "..OAAEEEEEEEBBLLLLLO",
            ".OAEEEEEEEEELLLLLLLO",
            "OAEEEEEOOOOLLLLLLLO.",
            "OEEEEEO.OOOOOOOOOO..",
            "OEOO......GGG.GGG...",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOOO....",
            "..........OOBAABO...",
            "........OOBBBBBBBO..",
            "......OOAANBBBOOBBO.",
            "....OOAAEEONBBBBBBO.",
            "...OAEEEEEEOBBBBLLO.",
            "..OAEEEEEEEELLLLLLO.",
            ".OEEEEEOOOOLLLLLLO..",
            "OEEEOOO..OOOOOOOO...",
            "OOO.......GGG.GGG...",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............OOOO....",
            "..........OOBAABO...",
            "........OOBBBBBBBO..",
            "......OOAANBBBOOBBO.",
            "....OOAAEEONBBBBBBO.",
            "...OAEEEEEEOBBBBLLO.",
            "..OAEEEEEEEELLLLLLO.",
            ".OEEEEEOOOOLLLLLLO..",
            ".OEEEEEOOOOLLLLLLO..",
            "OEEEOOO..OOOOOOOO...",
            "OOO.......GGG.GGG...",
    };

    private static final String[] JUMP_A = {
            "O.O.O.O.............",
            "OEOEOEOO...OOOO.....",
            ".OEEEEEAO.OBAABOO...",
            "..OEEEEEAOBBBYBNNO..",
            "...OEEEEAOBBBBBNNNO.",
            "....OEEEAOBBBBBNNNNO",
            ".....OEEABBBBBBOOOO.",
            "......OEALBBBBBBBBO.",
            "...OOLLLLLLBBBBBOO..",
            "..OLLLLLLLLLBLLLLO..",
            ".OELLLLLLLLLLLLLLO..",
            "OEEELLLLLLLLLLLLO...",
            "OEEEEEOOOOOOOOOO....",
            "OEEOO......G..G.....",
            ".OO.......G..G......",
            "..........GG.GG.....",
    };

    private static final String[] FALL_B = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOOO.",
            "......OOOBBBBBBBBBO.",
            "....OOLLLLLBBBBBOO..",
            "...OLLLLLOALBLLLLO..",
            "..OELLLOEEALLLLLLO..",
            ".OEEELOEEEALLLLLO...",
            "OEEEEOEEEEAOOOOO....",
            "OEEOOEEEEAO.G..G....",
            ".OO.OEEEEO..G..G....",
            "....OEOEO..GG.GG....",
    };

    private static final String[] HELD_A = {
            "....................",
            "...........OOOO.....",
            "..........OBAABOO...",
            ".........OBBBYBNNO..",
            ".........OBBBBBNNNO.",
            ".........OBBBBBNNNNO",
            "........OBBBBBBOOTTO",
            "......OOOBBBBBBBOTWO",
            "....OOAAALLBBBBBOOO.",
            "...OAAEEEEEEBLLLLO..",
            "..OAEEEEEEEELLLLLO..",
            ".OAEEEEOOOOLLLLLO...",
            "OEEEEEO...OOOOOO....",
            "OEEOO......G..G.....",
            ".OO.......G..G......",
            "..........GG.GG.....",
    };

    private static final String[] HELD_B = {
            "O.O.O.O.............",
            "OEOEOEOO...OOOO.....",
            ".OEEEEEAO.OBAABOO...",
            "..OEEEEEAOBBBYBNNO..",
            "...OEEEEAOBBBBBNNNO.",
            "....OEEEAOBBBBBNNNNO",
            ".....OEEABBBBBBOOTTO",
            "......OEALBBBBBBOTWO",
            "...OOLLLLLLBBBBBOOO.",
            "..OLLLLLLLLLBLLLLO..",
            ".OELLLLLLLLLLLLLLO..",
            "OEEELLLLLLLLLLLLO...",
            "OEEEEEOOOOOOOOOO....",
            "OEEOO......G..G.....",
            ".OO.......G..G......",
            "..........GG.GG.....",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND, STAND, STAND_BLINK, STAND, STAND_TILT, STAND_TILT, STAND_TILT_BLINK,
                    STAND_TILT, STAND, STAND_CAW, STAND, STAND_CAW, STAND, STAND, STAND_BLINK, STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.5, SIT_A, SIT_A, SIT_BLINK, SIT_A, SIT_FLUFF, SIT_FLUFF, SIT_A, SIT_A, SIT_BLINK, SIT_A)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 8, JUMP_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    // body (head, throat), belly (breast, back), leg, ear (wings, tail), outline, eye (glint), nose (bill),
    // accent (sheen), tailTip (gold coin)
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Raven", new Color(0x16171F), new Color(0x191A24), new Color(0x51567E),
                        new Color(0x1C1E2C), new Color(0x4B5078), new Color(0xDDE5FF), new Color(0x2B2E40),
                        new Color(0x5A6CC4), new Color(0xF2C232)),
                new PetKind.Palette("Carrion crow", new Color(0x1A1A1E), new Color(0x1C1C21), new Color(0x585866),
                        new Color(0x1E1E25), new Color(0x5A5A6E), new Color(0xE6E0F0), new Color(0x2E2E36),
                        new Color(0x7A5FA8), new Color(0xF2C232)),
                new PetKind.Palette("Hooded crow", new Color(0x18191E), new Color(0xA3A5AA), new Color(0x4C5062),
                        new Color(0x1C1D24), new Color(0x45495A), new Color(0xE6E8F0), new Color(0x2C2D34),
                        new Color(0x4C5778), new Color(0xF2C232)),
                new PetKind.Palette("Leucistic", new Color(0xEFECE6), new Color(0xF6F3EE), new Color(0xC99888),
                        new Color(0xDDD7CD), new Color(0x8F8778), new Color(0x5F86B5), new Color(0xEBD3C3),
                        new Color(0xFFFFFF), new Color(0xF2C232)));
    }
}
