// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: raccoon. A hump-backed grey forager with a black bandit mask (A) between white brows and a white
 * muzzle (L), white-rimmed pointed ears, dark nimble hands and feet (G) and a bushy tail ringed in A and T. Rubs its
 * paws together and plays peek-a-boo while idle, waddles with its rump high, sits up to nibble a found berry and sleeps
 * curled under its tail.
 */
final class PixelRaccoon {
    private PixelRaccoon() {}

    private static final String[] STAND_A = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".....OOOOOLEOOOELO..",
            "....OBBBOBBBBABBBBO.",
            "...OBBBBOBBLLABLLBO.",
            "..OBBBBBOAAYWAAYWAAO",
            "..OOOOBOBAAAAAAALLLN",
            ".OTATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            "OATATABBBBBBBBBO....",
            ".OOOOBBBBBBBBBBO....",
            "....OGGGOOOOOGGO....",
            "....OGGGO...OGGO....",
            "....OGGGO...OGGGO...",
            "....OOOOO...OOOOO...",
    };

    private static final String[] STAND_SWAY = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".....OOOOOLEOOOELO..",
            "....OBBBOBBBBABBBBO.",
            "...OBBBBOBBLLABLLBO.",
            "..OBBBBBOAAYWAAYWAAO",
            "..OBBBBOBAAAAAAALLLN",
            "..OOOOBOBBBBBLLLLLO.",
            ".OTATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            "OATATABBBBBBBBBO....",
            "OATATABBBBBBBBBO....",
            ".OOOOGGGOOOOOGGO....",
            "....OGGGO...OGGO....",
            "....OGGGO...OGGGO...",
            "....OOOOO...OOOOO...",
    };

    private static final String[] STAND_BLINK = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".....OOOOOLEOOOELO..",
            "....OBBBOBBBBABBBBO.",
            "...OBBBBOBBLLABLLBO.",
            "..OBBBBBOAAAAAAAAAAO",
            "..OOOOBOBAAAAAAALLLN",
            ".OTATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            "OATATABBBBBBBBBO....",
            ".OOOOBBBBBBBBBBO....",
            "....OGGGOOOOOGGO....",
            "....OGGGO...OGGO....",
            "....OGGGO...OGGGO...",
            "....OOOOO...OOOOO...",
    };

    /** Rears up on its hind legs and rubs its front paws together, as if washing a find. */
    private static final String[] STAND_WASH_1 = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            ".....OOOOBBBBABBBBO.",
            "....OBBBOBBLLABLLBO.",
            "...OBBBBOAAAAAAAAAAO",
            "..OBBBBOBAAYWAAYWLLN",
            "..OOOOBOBBBBBLLLLLO.",
            ".OTATABBOBBBBLLLOO..",
            "OATATABBBBBBBOOOOGO.",
            "OATATABBBBBBTTOGGOO.",
            "OATATABBBBBTTOOGGO..",
            ".OOOOBBBOOOOO..OO...",
            "....OGGGO...........",
            "....OGGGGGO.........",
            "....OOOOOOO.........",
    };

    private static final String[] STAND_WASH_2 = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            ".....OOOOBBBBABBBBO.",
            "....OBBBOBBLLABLLBO.",
            "...OBBBBOAAAAAAAAAAO",
            "..OBBBBOBAAYWAAYWLLN",
            "..OOOOBOBBBBBLLLLLO.",
            ".OTATABBOBBBBLLOO...",
            "OATATABBBBBBBOOGOO..",
            "OATATABBBBBBTTOOGGO.",
            "OATATABBBBBTTO.OGGO.",
            ".OOOOBBBOOOOO...OO..",
            "....OGGGO...........",
            "....OGGGGGO.........",
            "....OOOOOOO.........",
    };

    /** Peek-a-boo: both paws over the mask, then lowered just enough to peek over them. */
    private static final String[] STAND_PEEK_HIDE = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            ".....OOOOBBBBABBBBO.",
            "....OBBBOBBOOABOOBO.",
            "...OBBBBOAOGGOOGGOAO",
            "..OBBBBOBAOGGOOGGOLN",
            "..OOOOBOBBBOOOLOOLO.",
            ".OTATABBOBBOGOLLO...",
            "OATATABBBBBOGOOO....",
            "OATATABBBBBBTTO.....",
            "OATATABBBBBTTO......",
            ".OOOOBBBOOOOO.......",
            "....OGGGO...........",
            "....OGGGGGO.........",
            "....OOOOOOO.........",
    };

    private static final String[] STAND_PEEK_OUT = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            ".....OOOOBBBBABBBBO.",
            "....OBBBOBBLLABLLBO.",
            "...OBBBBOAAYWAAYWAAO",
            "..OBBBBOBAAOOAAOOLLN",
            "..OOOOBOBBOGGOOGGOO.",
            ".OTATABBOBOGGOOGGO..",
            "OATATABBBBBOOOOOO...",
            "OATATABBBBBOGOO.....",
            "OATATABBBBBOGO......",
            ".OOOOBBBOOOOO.......",
            "....OGGGO...........",
            "....OGGGGGO.........",
            "....OOOOOOO.........",
    };

    /** Hunched waddle: the rump rides higher than the head; contact frames sit one pixel lower. */
    private static final String[] WALK_1 = {
            "....................",
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "...OBBBBOBBBBABBBBO.",
            "..OBBBBBOBBLLABLLBO.",
            "..OOOOBBOAAYWAAYWAAO",
            ".OTATABOBAAAAAAALLLN",
            "OATATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            ".OOOOBBBBBBBBBBO....",
            "..OGGOOOOOOOOOOGGO..",
            ".OGGO..........OGGO.",
            ".OOOO..........OOOO.",
    };

    private static final String[] WALK_2 = {
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "...OBBBBOBBBBABBBBO.",
            "..OBBBBBOBBLLABLLBO.",
            "..OBBBBBOAAYWAAYWAAO",
            "..OOOOBOBAAAAAAALLLN",
            ".OTATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            "OATATABBBBBBBBBO....",
            ".OOOOGGGOOOOOGGO....",
            "....OGGGO...OGGO....",
            "....OGGGO...OGGGO...",
            "....OOOOO...OOOOO...",
    };

    private static final String[] WALK_3 = {
            "....................",
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "...OBBBBOBBBBABBBBO.",
            "..OBBBBBOBBLLABLLBO.",
            "..OOOOBBOAAYWAAYWAAO",
            ".OTATABOBAAAAAAALLLN",
            "OATATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            ".OOOOBBBBBBBBBBO....",
            "....OOGGOOOOGGO.....",
            "......OGGOOGGO......",
            "......OOOOOOOO......",
    };

    private static final String[] WALK_4 = {
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "...OBBBBOBBBBABBBBO.",
            "..OBBBBBOBBLLABLLBO.",
            "..OBBBBBOAAYWAAYWAAO",
            "..OOOOBOBAAAAAAALLLN",
            ".OTATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            "OATATABBBBBBBBBO....",
            ".OOOOOGGOOOOGGO.....",
            ".....OGGO..OGGO.....",
            ".....OGGGOOOGGGO....",
            ".....OOOOOOOOOOO....",
    };

    /** Bounding: gather and stretch, the ringed tail bouncing up and down. */
    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "...OBBBBOBBBBABBBBO.",
            "..OBBBBBOBBLLABLLBO.",
            "..OOOOBBOAAYWAAYWAAO",
            ".OTATABOBAAAAAAALLLN",
            "OATATABOBBBBBLLLLLO.",
            "OATATABBOBBBBLLLO...",
            "OATATABBBBBBBOOO....",
            ".OOOOBBBBBBBBBBO....",
            "..OGGOOOOOOOOOOGGO..",
            ".OGGO..........OGGO.",
            ".OOOO..........OOOO.",
    };

    private static final String[] RUN_2 = {
            ".OO.......O....O....",
            "OAAO.OOOOOLO..OLO...",
            "OTTTOBBBBOLEOOOELO..",
            "OAAAAOBBOBBBBABBBBO.",
            ".OTTTTBBOBBLLABLLBO.",
            "..OAAABBOAAYWAAYWAAO",
            "..OOOOBOBAAAAAAALLLN",
            "..OBBBBOBBBBBLLLLLO.",
            "..OBBBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOO....",
            "...OBBBBBBBBBBBO....",
            "....OGGOOOOOGGO.....",
            ".....OGGO.OGGO......",
            ".....OOOO.OOOO......",
            "....................",
            "....................",
    };

    private static final String[] RUN_3 = {
            "....................",
            "..........O....O....",
            ".....OOOOOLO..OLO...",
            "....OBBBBOLEOOOELO..",
            "..OOOOBBOBBBBABBBBO.",
            ".OTATABBOBBLLABLLBO.",
            "OATATABBOAAYWAAYWAAO",
            "OATATABOBAAAAAAALLLN",
            "OATATABOBBBBBLLLLLO.",
            ".OOOOBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOO....",
            "...OBBBBBBBBBBBO....",
            "...OGGOOOOOOOOGGO...",
            "..OGGO........OGGO..",
            ".OGO...........OGGO.",
            ".OO.............OOO.",
    };

    private static final String[] RUN_4 = {
            "..........O....O....",
            ".OO..OOOOOLO..OLO...",
            "OAAOOBBBBOLEOOOELO..",
            "OTTTOBBBOBBBBABBBBO.",
            "OAAAAOBBOBBLLABLLBO.",
            ".OTTTTBBOAAYWAAYWAAO",
            "..OAAABOBAAAAAAALLLN",
            "..OOOOBOBBBBBLLLLLO.",
            "..OBBBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOO....",
            "...OBBBBBBBBBBBO....",
            "....OGGOOOOOGGO.....",
            ".....OGGO.OGGO......",
            ".....OOOO.OOOO......",
            "....................",
            "....................",
    };

    /** Sits up on its haunches holding a found berry, turns it over and nibbles. */
    private static final String[] SIT_A = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            ".......OOAAYWAAYWAAO",
            "......OOBAAAAAAALLLN",
            "......OOBBBBBLLLLLO.",
            ".....OBBOBBBBLLLO...",
            ".....OBBBBBBBOOOOOO.",
            ".OO.OBBBBBBTTTOPWPO.",
            "OAAOOBBBBBBTTOGPPPGO",
            "OTTOOBBOOBBTTTOGOGO.",
            "OATATATBBOBBTTTO....",
            "OATATATBBBOGGGGGO...",
            ".OOOOOOOOOOOOOOOO...",
    };

    private static final String[] SIT_TURN = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            ".......OOAAYWAAYWAAO",
            "......OOBAAAAAAALLLN",
            "......OOBBBBBLLLLLO.",
            ".....OBBOBBBBLLLO...",
            ".....OBBBBBBBOOOOOO.",
            ".OO.OBBBBBBTTTOPPWO.",
            "OAAOOBBBBBBTTOGPPPGO",
            "OTTOOBBOOBBTTTOGOGO.",
            "OATATATBBOBBTTTO....",
            "OATATATBBBOGGGGGO...",
            ".OOOOOOOOOOOOOOOO...",
    };

    private static final String[] SIT_BLINK = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            ".......OOAAAAAAAAAAO",
            "......OOBAAAAAAALLLN",
            "......OOBBBBBLLLLLO.",
            ".....OBBOBBBBLLLO...",
            ".....OBBBBBBBOOOOOO.",
            ".OO.OBBBBBBTTTOPWPO.",
            "OAAOOBBBBBBTTOGPPPGO",
            "OTTOOBBOOBBTTTOGOGO.",
            "OATATATBBOBBTTTO....",
            "OATATATBBBOGGGGGO...",
            ".OOOOOOOOOOOOOOOO...",
    };

    private static final String[] SIT_NIBBLE = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            ".......OOAAYWAAYWAAO",
            "......OOBAAAAAAALLLN",
            "......OOBBBBBLLLOOO.",
            ".....OBBOBBBBLLOPWPO",
            ".....OBBBBBBBOOGPPPG",
            ".OO.OBBBBBBTTTOOGOGO",
            "OAAOOBBBBBBTTTTO....",
            "OTTOOBBOOBBTTTTO....",
            "OATATATBBOBBTTTO....",
            "OATATATBBBOGGGGGO...",
            ".OOOOOOOOOOOOOOOO...",
    };

    private static final String[] SIT_NIBBLE_2 = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            ".......OOAAAAAAAAAAO",
            "......OOBAAAAAAALLLN",
            "......OOBBBBBLLLOOO.",
            ".....OBBOBBBBLLOPWPO",
            ".....OBBBBBBBOOGPPPG",
            ".OO.OBBBBBBTTTOOGOGO",
            "OAAOOBBBBBBTTTTO....",
            "OTTOOBBOOBBTTTTO....",
            "OATATATBBOBBTTTO....",
            "OATATATBBBOGGGGGO...",
            ".OOOOOOOOOOOOOOOO...",
    };

    /** Curled up with the ringed tail wrapped over the lower face; only the ears and the mask peek out. */
    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "............O...O...",
            "......OOOOOOLO.OLO..",
            "....OOBBBBBOLEOELO..",
            "...OBBBBBBOBBBABBBO.",
            "..OBBBBBBBOBLLALLBO.",
            "..OBBBBBBBOAAAAAAAO.",
            ".OBBOOOOOOOOOOOOOOO.",
            ".OBOTTAATTAATTAATAAO",
            ".OBOTTAATTAATTAATAAO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "......OOOOO.O...O...",
            ".....OBBBBBOLO.OLO..",
            "....OBBBBBBOLEOELO..",
            "...OBBBBBBOBBBABBBO.",
            "..OBBBBBBBOBLLALLBO.",
            "..OBBBBBBBOAAAAAAAO.",
            ".OBBOOOOOOOOOOOOOOO.",
            ".OBOTTAATTAATTAATAAO",
            ".OBOTTAATTAATTAATAAO",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] JUMP_A = {
            ".OO.......O....O....",
            "OAAO.....OLO..OLO...",
            "OTTTOOOOOOLEOOOELO..",
            "OAAAAOBBOBBBBABBBBO.",
            ".OTTTTBBOBBLLABLLBO.",
            "..OAAABBOAAYWAAYWAAO",
            "..OOOOBOBAAAAAAALLLN",
            "..OBBBBOBBBBBLLLLLO.",
            "..OBBBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOOOOOO",
            "..OBBBBBBBBBBBOGGGGO",
            "...OOGGOBBBBBOGGGOO.",
            "..OGGGOOOOOOOOOOO...",
            ".OGGOO..............",
            ".OOO................",
            "....................",
    };

    private static final String[] FALL_A = {
            ".OO.......O....O....",
            "OAAO.....OLO..OLO...",
            "OTTTOOOOOOLEOOOELO..",
            "OAAAAOBBOBBBBABBBBO.",
            ".OTTTTBBOBBLLABLLBO.",
            "..OAAABBOAAWWAAWWAAO",
            "..OOOOBOBAAAAAAALLLN",
            "..OBBBBOBBBBBLLLOLO.",
            "..OBBBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOO....",
            "..OBBBBBBBBBBBBO....",
            "...OBBBBBBBBBBBO....",
            "...OGGOOOOOOOOGGO...",
            "..OGGO........OGGO..",
            ".OGO...........OGO..",
            ".OO.............OO..",
    };

    private static final String[] FALL_B = {
            "..........O....O....",
            ".OO......OLO..OLO...",
            "OAAO.OOOOOLEOOOELO..",
            "OTTTOBBBOBBBBABBBBO.",
            "OAAAAOBBOBBLLABLLBO.",
            ".OTTTTBBOAAWWAAWWAAO",
            "..OAAABOBAAAAAAALLLN",
            "..OOOOBOBBBBBLLLOLO.",
            "..OBBBBBOBBBBLLLO...",
            "..OBBBBBBBBBBOOO....",
            "..OBBBBBBBBBBBBO....",
            "...OBBBBBBBBBBBO....",
            "...OGGOOOOOOOOGGO...",
            "...OGO........OGO...",
            "...OO..........OO...",
            "....................",
    };

    /** Lifted: hind legs dangle, the tail hangs, a little hand grabs at the air. */
    private static final String[] HELD_A = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            "........OAAYWAAYWAAO",
            "......OOBAAAAAAALLLN",
            ".....OBOBBBBBOLOLOO.",
            ".OOOOBBBOBBBBGOGOG..",
            ".OTTOBBBBBBO.OGGGO..",
            "OAAAAOBBBTTBOOOGO...",
            "OTTTTOBBBTTTOOGO....",
            "OAAAAOBBBTTTO.......",
            ".OTTOGGOOOGGO.......",
            ".OAAOGGO.OGGO.......",
            "..OOOOOO.OOOO.......",
    };

    private static final String[] HELD_B = {
            "..........O....O....",
            ".........OLO..OLO...",
            ".........OLEOOOELO..",
            "........OBBBBABBBBO.",
            "........OBBLLABLLBO.",
            "........OAAYWAAYWAAO",
            "......OOBAAAAAAALLLN",
            ".....OBOBBBBBLLLLLO.",
            ".OOOOBBBOBBBBLOOO...",
            ".OTTOBBBBBBO.OGGGO..",
            "OAAAAOBBBTTBOOOGO...",
            "OTTTTOBBBTTTOOGO....",
            "OAAAAOBBBTTTO.......",
            ".OTTOGGOOOGGO.......",
            ".OAAOGGO..OGGO......",
            "..OOOOOO..OOOO......",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_A, STAND_SWAY, STAND_A, STAND_BLINK, STAND_A, STAND_WASH_1,
                    STAND_WASH_2, STAND_WASH_1, STAND_WASH_2, STAND_WASH_1, STAND_A, STAND_SWAY, STAND_A,
                    STAND_PEEK_HIDE, STAND_PEEK_HIDE, STAND_PEEK_OUT, STAND_PEEK_HIDE, STAND_PEEK_OUT, STAND_A,
                    STAND_BLINK, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2.5, SIT_A, SIT_A, SIT_TURN, SIT_A, SIT_NIBBLE, SIT_NIBBLE_2, SIT_NIBBLE, SIT_A, SIT_BLINK,
                    SIT_A, SIT_TURN, SIT_TURN)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 6, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body, light (brows, muzzle, ear rims), hands + feet, ear inside, outline, eye, nose,
                // accent (mask, dark tail rings), tail (light tail rings, belly)
                new PetKind.Palette("Grey", new Color(0x8E9096), new Color(0xF2F1EE), new Color(0x34343A),
                        new Color(0x4A4A50), new Color(0x202024), new Color(0x0C0C0E), new Color(0x141416),
                        new Color(0x2C2C32), new Color(0xC4C5CA)),
                new PetKind.Palette("Brown", new Color(0x9C8572), new Color(0xF4EDE3), new Color(0x3A2E26),
                        new Color(0x55453A), new Color(0x241C16), new Color(0x0C0806), new Color(0x16100C),
                        new Color(0x30241C), new Color(0xD3BFA6)),
                new PetKind.Palette("Cinnamon", new Color(0xC28E5E), new Color(0xFFF6EA), new Color(0x5A3C28),
                        new Color(0x7A5238), new Color(0x3E2614), new Color(0x160C06), new Color(0x2A1A10),
                        new Color(0x4A2A16), new Color(0xEDCDA4)),
                new PetKind.Palette("Dark", new Color(0x55555E), new Color(0xCDCDD3), new Color(0x1E1E22),
                        new Color(0x2E2E34), new Color(0x121214), new Color(0x060607), new Color(0x0A0A0C),
                        new Color(0x18181C), new Color(0x85858F)));
    }
}
