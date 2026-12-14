// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: kiwi (round, wingless, shaggy pear-shaped bird with a very long thin bill, whisker feathers at
 * the bill base and sturdy legs with big feet; no wings or tail). Probes the ground with its bill, sniffs and blinks
 * when idle, bobs along on short legs, settles into a fluff ball with its bill resting on the floor, sleeps with the
 * bill tucked into its feathers and tumbles feet over head when it falls.
 */
final class PixelKiwi {
    private PixelKiwi() {}

    // ---- STAND (bill angled at the ground, blink, probing the soil, sniffing with the bill raised) ----
    private static final String[] STAND = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "..OGGBBBLGO........O",
            "..OGGOOOGGOO........",
            "..OGGGGOGGGGO.......",
    };

    private static final String[] STAND_BLINK = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBOOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "..OGGBBBLGO........O",
            "..OGGOOOGGOO........",
            "..OGGGGOGGGGO.......",
    };

    private static final String[] PROBE_1 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBO........",
            ".OBBBBABBBBOOO......",
            "OBBABBABBABBBBO.....",
            "OBBABABBBABBBYOE....",
            "OBBBBABABBBBBLON....",
            ".OBBBBBABBLLLOEON...",
            "..OBBBBBBLOOO...ON..",
            "..OGGBBBLGO......N..",
            "..OGGOOOGGOO.....ONO",
            "..OGGGGOGGGGO.....O.",
    };

    private static final String[] PROBE_2 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBO........",
            ".OBBBBABBBBOOO......",
            "OBBABBABBABBBBO.....",
            "OBBABABBBABBBYLE....",
            "OBBBBABABBBLBLON....",
            ".OBBBBBABBLOLOEON...",
            "..OBBBBBBLO.O...N...",
            "..OGGBBBLGO.....ON..",
            "..OGGOOOGGOO.....N..",
            "..OGGGGOGGGGO....ONO",
    };

    private static final String[] SNIFF = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOOOOO......",
            "..OTBBBBBBBBBBO.....",
            ".OBBBBABBBBBBYOE....",
            "OBBABBABBABBBLONNN..",
            "OBBABABBBABBLOEOOON.",
            "OBBBBABABBBLO.....ON",
            ".OBBBBBABBLO.......O",
            "..OBBBBBBLO.........",
            "..OGGBBBLGO.........",
            "..OGGOOOGGOO........",
            "..OGGGGOGGGGO.......",
    };

    // ---- WALK (contact / up / contact / up: the round body bobs on short legs) ----
    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            ".OGGOBBBLGGO.......O",
            ".OGGOOOOOGGOO.......",
            ".OGGGGO.OGGGGO......",
    };

    private static final String[] WALK_2 = {
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "..OGGBBBLO.........O",
            "..OGGOGGO...........",
            "..OGGGGGOO..........",
            "...OOOGGGGO.........",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "..OGGBBBLGGO.......O",
            "..OGGOOOOGGOO.......",
            "..OGGGGOOGGGGO......",
    };

    private static final String[] WALK_4 = {
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "...OOBBBLGGO.......O",
            "....OGGOOGGGO.......",
            "....OGGOOOOO........",
            "....OGGGGO..........",
    };

    // ---- RUN (leaning in, bill straight ahead, little legs blurring, airborne on the up frames) ----
    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYLE....",
            "OBBABABBBABBBLONNN..",
            "OBBBBABABBBLLOEOOONN",
            ".OBBBBBABBLOO.....OO",
            ".OOBBBBBBLO.........",
            "OGGOOBBBLGGO........",
            "OGGOOOOOOGGOO.......",
            "OGGGGO..OGGGGO......",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYLE....",
            "OBBABABBBABBBLONNN..",
            "OBBBBABABBBLLOEOOONN",
            ".OBBBBBABBLOO.....OO",
            "..OBBBBBBLO.........",
            "...OGBBBLGO.........",
            "..OOGGOOGGOO........",
            ".OGGGGOOGGGGO.......",
            "..OOOO..OOOO........",
    };

    private static final String[] RUN_3 = {
            "....................",
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYLE....",
            "OBBABABBBABBBLONNN..",
            "OBBBBABABBBLLOEOOONN",
            ".OBBBBBABBLOO.....OO",
            ".OOBBBBBBLO.........",
            "OGGGGBBBLO..........",
            ".OOOOOGGOO..........",
            ".....OGGGGO.........",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBBO.....",
            "OBBABBABBABBBYLE....",
            "OBBABABBBABBBLONNN..",
            "OBBBBABABBBLLOEOOONN",
            ".OBBBBBABBLOO.....OO",
            "..OBBBBBBLO.........",
            "..OGGBBBLO..........",
            ".OOGGOOGGOO.........",
            "OGGGGOOGGGGO........",
            ".OOOO..OOOO.........",
    };

    // ---- SIT (settled into a fluff ball, bill resting on the ground) ----
    private static final String[] SIT = {
            "....................",
            "....................",
            "....................",
            "....OOOOO...........",
            "..OOTTTTTOO.........",
            ".OBTBBABBBBO........",
            ".OBABBABBABBOO......",
            "OBBABABBBABBBBO.....",
            "OBBBBABABBBBBYO.....",
            "OBBBABBABBABBLOE....",
            ".OBBABBBABALLO.N....",
            ".OBBBBBBABLOO.EON...",
            "..OOBBBBLLO.....ONNN",
            "....OOOOOO.......OOO",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "....................",
            "....................",
            "....OOOOO...........",
            "..OOTTTTTOO.........",
            ".OBTBBABBBBO........",
            ".OBABBABBABBOO......",
            "OBBABABBBABBBBO.....",
            "OBBBBABABBBBBOO.....",
            "OBBBABBABBABBLOE....",
            ".OBBABBBABALLO.N....",
            ".OBBBBBBABLOO.EON...",
            "..OOBBBBLLO.....ONNN",
            "....OOOOOO.......OOO",
    };

    // ---- SLEEP (head turned back, bill tucked into the feathers, breathing) ----
    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            ".....OOOOOO.........",
            "...OOTTTTBBOO.......",
            "..OTTBABBBBBBO......",
            ".OBABBABBABBBBO.....",
            ".OBABABBBABBBBBO....",
            ".OBBBABABBBBNNEO....",
            ".OBBABBABBNNOOLO....",
            ".OBBABBBABOOBLO.....",
            "..OBBBBBABBLLO......",
            "...OOBBBLLLOO.......",
            ".....OOOOOO.........",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....OOOOOOOO........",
            "...OTTTTTBBBO.......",
            "..OTBBBBBABBBO......",
            ".OBBBABBBABBBBO.....",
            ".OBBBABABBBBBBBO....",
            ".OBBABBABBABNNEO....",
            ".OBBABBBABNNOOLO....",
            "..OBBBBBABOOLOO.....",
            "...OBBBBLLLLO.......",
            "....OOOOOOOO........",
    };

    // ---- JUMP (surprised hop, wide eye, legs dangling) ----
    private static final String[] JUMP = {
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBWO.....",
            "OBBABBABBABBWYOE...N",
            "OBBABABBBABBBLONNNNO",
            "OBBBBABABBBLLOEOOOO.",
            ".OBBBBBABBLOO.......",
            "..OBBBBBBLO.........",
            "...OGBBBLGO.........",
            "...OGGOOGGO.........",
            "...OGGOOGGO.........",
            "...OGGOOGGO.........",
            "...OGGGOGGGO........",
    };

    // ---- HELD (legs kicking) ----
    private static final String[] HELD_A = {
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBWO.....",
            "OBBABBABBABBWYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "...OGBBBLGO........O",
            "...OGGOOGGOO........",
            "...OGGOOGGGGO.......",
            "...OGGO.OOOO........",
            "...OGGGO............",
    };

    private static final String[] HELD_B = {
            "....OOOOO...........",
            "...OTTTTTOO.........",
            "..OTBBBBBBBOOO......",
            ".OBBBBABBBBBBWO.....",
            "OBBABBABBABBWYOE....",
            "OBBABABBBABBBLONN...",
            "OBBBBABABBBLLOEOON..",
            ".OBBBBBABBLOO....ON.",
            "..OBBBBBBLO.......ON",
            "...OGBBBLGO........O",
            "...OGGOOGGO.........",
            "...OGGGGGGO.........",
            "....OOOOGGO.........",
            ".......OGGGO........",
    };

    // ---- FALL (spinning fluff ball: feet up, then round in quarter turns) ----
    private static final String[] FALL_1 = {
            "......OOO.OOO.......",
            ".....OGGGOGGGO......",
            "......OGGOGGO.......",
            ".......OLBBBO.......",
            "......OLBABBBO......",
            "...O.OLBBABABBO.....",
            "...NOOBABBBABBO.....",
            "....NLBABBABBBO.....",
            "....OYWBBBABBTO.....",
            ".....WBBBBBBTO......",
            "......OOTTTTO.......",
            "........OOOO........",
            "....................",
            "....................",
    };

    private static final String[] FALL_2 = {
            "..........NO........",
            "........ONO.........",
            ".......WYLOO...O....",
            "......OBWBBLO.OGO...",
            "......OBBAABLOGGO...",
            ".....OTBBBBBBLGGO...",
            ".....OTBBBBAABOO....",
            ".....OTBAABBBBGGO...",
            ".....OTBBBAABBGGO...",
            "......OTBBBBBOOGO...",
            ".......OTBBBO..O....",
            "........OOOO........",
            "....................",
            "....................",
    };

    private static final String[] FALL_3 = {
            "....................",
            "....................",
            "........OOOO........",
            ".......OTTTTOO......",
            "......OTBBBBBBW.....",
            ".....OTBBABBBWYO....",
            ".....OBBBABBABLN....",
            ".....OBBABBBABOON...",
            ".....OBBABABBLO.O...",
            "......OBBBABLO......",
            ".......OBBBLO.......",
            ".......OGGOGGO......",
            "......OGGGOGGGO.....",
            ".......OOO.OOO......",
    };

    private static final String[] FALL_4 = {
            "....................",
            "....................",
            "........OOOO........",
            "....O..OBBBTO.......",
            "...OGOOBBBBBTO......",
            "...OGGBBAABBBTO.....",
            "...OGGBBBBAABTO.....",
            "....OOBAABBBBTO.....",
            "...OGGLBBBBBBTO.....",
            "...OGGOLBAABBO......",
            "...OGO.OLBBWBO......",
            "....O...OOLYW.......",
            ".........ONO........",
            "........ON..........",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 14)
            .anim(Pose.STAND, 2.5, STAND, STAND, STAND_BLINK, STAND, PROBE_1, PROBE_2, PROBE_1, PROBE_2, PROBE_1,
                    STAND, SNIFF, STAND, SNIFF, STAND, STAND_BLINK, STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 0.8, SIT, SIT, SIT, SIT_BLINK)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 4, JUMP)
            .anim(Pose.FALL, 8, FALL_1, FALL_2, FALL_3, FALL_4)
            .anim(Pose.HELD, 7, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body, belly, leg, ear (whiskers), outline, eye, nose (bill), accent (streaks), tailTip (sheen)
                new PetKind.Palette("Brown", new Color(0x8A5F3A), new Color(0xA67C55), new Color(0x8E7E6C),
                        new Color(0x2E2016), new Color(0x2A1A0F), new Color(0x120C08), new Color(0xE8D8B2),
                        new Color(0x6A4628), new Color(0xB0844E)),
                new PetKind.Palette("Great spotted", new Color(0x7D7466), new Color(0x9A9282), new Color(0x9C9282),
                        new Color(0x2A2622), new Color(0x221F1A), new Color(0x0F0D0B), new Color(0xEADFC4),
                        new Color(0xBDB39E), new Color(0xA79E8A)),
                new PetKind.Palette("Rowi", new Color(0xA88660), new Color(0xC2A27E), new Color(0xA89680),
                        new Color(0x3A2A1C), new Color(0x3A2716), new Color(0x140E0A), new Color(0xF2E4C4),
                        new Color(0x86643F), new Color(0xCCA97C)),
                new PetKind.Palette("Albino", new Color(0xF3EFE8), new Color(0xFFFFFF), new Color(0xE6AFA8),
                        new Color(0xCFC6B8), new Color(0x8C847A), new Color(0xC2475A), new Color(0xF4A3B2),
                        new Color(0xDDD5C8), new Color(0xFFFFFF)));
    }
}
