// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: swan (big waterbird with a long S-curved neck, a slim head with a knobbed bill behind a dark
 * face mask, a plump boat-shaped body with folded wings and short legs on wide webbed feet). Sways its neck, bends
 * round to preen its back and blinks when standing, waddles on land, runs with its neck stretched and wings half
 * raised as if taking off, settles down with its wings arched over its back like sails, sleeps with its neck folded
 * back and its head tucked under a wing, and spreads or beats its wings when jumping, falling or held.
 */
final class PixelSwan {
    private PixelSwan() {}

    // ---- STAND (neck sway, preening the back, blink) ----
    private static final String[] STAND_A = {
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            ".......OBBO.........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGO..OGO.....",
            ".......OGGGOOGGGO...",
    };
    private static final String[] STAND_LOW = {
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGO..OGO.....",
            ".......OGGGOOGGGO...",
    };
    private static final String[] STAND_BLINK = {
            "...........OOOOOO...",
            "..........OBOBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            ".......OBBO.........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGO..OGO.....",
            ".......OGGGOOGGGO...",
    };
    private static final String[] STAND_PREEN = {
            "....................",
            "......OOOO..........",
            ".....OBBBBO.........",
            "....OBBOOBBO........",
            "...OBYBOOBBO........",
            "...OBEEOOBBO........",
            "....ONNOBBO.........",
            "OO..OTNOBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGO..OGO.....",
            ".......OGGGOOGGGO...",
    };

    // ---- WALK (waddle: head dips and tail swings on each step, feet slap one after the other) ----
    private static final String[] WALK_1 = {
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "......OGO...OGO.....",
            "......OGGGO.OGGGO...",
    };
    private static final String[] WALK_2 = {
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            ".......OBBO.........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".........OGOOGGO....",
            ".........OGGGO......",
    };
    private static final String[] WALK_3 = {
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            ".......OBBO.........",
            ".OOOOOOOBBBO........",
            "OBBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "......OGO...OGO.....",
            "......OGGGO.OGGGO...",
    };
    private static final String[] WALK_4 = {
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "........OBBO........",
            ".......OBBO.........",
            "OO.....OBBO.........",
            "OBOOOOOOBBBO........",
            ".OBBAAAABBBBLO......",
            ".OBAAAAAABBBBLLO....",
            "..OBAAAAAABBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "........OGGOOGO.....",
            "............OGGGO...",
    };

    // ---- RUN (take-off run: neck stretched forward, wings half raised and beating, feet slapping) ----
    private static final String[] RUN_1 = {
            "....................",
            ".OO.................",
            ".OAOO...............",
            "..OAAOO....OOOOOO...",
            "..OAAAAO..OBYBEENOO.",
            "...OAAAAO.OBBBENNNTO",
            "...OAAAAAOOBBOOOOOO.",
            "....OAAAAOBBO.......",
            "OBOOOOAAABBBO.......",
            ".OBBBBBAABBBBLO.....",
            ".OBBBBBBBBBBBLLO....",
            "..OBBBBBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "....OGO.....OGO.....",
            "...OGGO.....OGGGO...",
    };
    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            "OOOOOOO..OBBO.......",
            "OAAAAAAOOBBBO.......",
            ".OAAAAAAABBBBLO.....",
            "..OOAAAABBBBBLLO....",
            "..OBOOOBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGOOGO.......",
            ".......OGGOGGGO.....",
    };
    private static final String[] RUN_3 = {
            "....................",
            ".OO.................",
            ".OAOO...............",
            "..OAAOO....OOOOOO...",
            "..OAAAAO..OBYBEENOO.",
            "...OAAAAO.OBBBENNNTO",
            "...OAAAAAOOBBOOOOOO.",
            "....OAAAAOBBO.......",
            "OBOOOOAAABBBO.......",
            ".OBBBBBAABBBBLO.....",
            ".OBBBBBBBBBBBLLO....",
            "..OBBBBBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "......OGO...OGO.....",
            "......OGGGOOGGGO....",
    };
    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            "OOOOOOO..OBBO.......",
            "OAAAAAAOOBBBO.......",
            ".OAAAAAAABBBBLO.....",
            "..OOAAAABBBBBLLO....",
            "..OBOOOBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "......OGO....OGO....",
            ".....OGGO....OGGGO..",
    };

    // ---- SIT (settled on the ground, neck drawn back, wings arched over the back like sails) ----
    private static final String[] SIT_A = {
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "...OOOOOOBBO........",
            "..OBBBBBOBBO........",
            ".OBAAAAAOBBO........",
            ".OAAAAAAAOBBBO......",
            "OBAAAAAAAAOBBBLO....",
            "OBBAAAAAAABBBBLLO...",
            ".OBBAAAAABBBBBLLO...",
            ".OBBBBBBBBBBBBLLO...",
            "..OBBBBBBBBBBBLLO...",
            "...OOOOOOOOOOOOO....",
    };
    private static final String[] SIT_B = {
            "....................",
            "...........OOOOOO...",
            "..........OBOBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            ".........OBBO.......",
            "...OOOOOOBBO........",
            "..OBBBBBOBBO........",
            ".OBAAAAAOBBO........",
            ".OAAAAAAAOBBBO......",
            "OBAAAAAAAAOBBBLO....",
            "OBBAAAAAAABBBBLLO...",
            ".OBBAAAAABBBBBLLO...",
            ".OBBBBBBBBBBBBLLO...",
            "..OBBBBBBBBBBBLLO...",
            "...OOOOOOOOOOOOO....",
    };

    // ---- SLEEP (neck folded back over the body, head tucked under the wing with only the bill tip showing) ----
    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".........OOOO.......",
            "........OBBBBO......",
            "...OOOOOBOOOBBO.....",
            "..OAAAANOBBBBBBLO...",
            ".OAAAAAAAOBBBBBLO...",
            "OBAAAAAAAABBBBBLLO..",
            "OBBBBBBBBBBBBBBLLO..",
            ".OOOOOOOOOOOOOOOO...",
    };
    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            ".........OOOO.......",
            "........OBBBBO......",
            "...OOOOOBOOOBBO.....",
            "..OAAAANOBBBBBBLO...",
            ".OAAAAAAAOBBBBBLO...",
            "OBAAAAAAAABBBBBLLO..",
            "OBBBBBBBBBBBBBBLLO..",
            "OBBBBBBBBBBBBBBLLO..",
            ".OOOOOOOOOOOOOOOO...",
    };

    // ---- JUMP (wings spread wide above the back, neck stretched, feet tucked back) ----
    private static final String[] JUMP_A = {
            "OO..................",
            "OAOO................",
            ".OAAOO..............",
            ".OAAAAOO...OOOOOO...",
            "..OAAAAAO.OBYBEENOO.",
            "..OAAAAAAOOBBBENNNTO",
            "...OAAAAAOOBBOOOOOO.",
            "....OAAAAOBBO.......",
            "OBOOOOAAABBBO.......",
            ".OBBBBBAABBBBLO.....",
            ".OBBBBBBBBBBBLLO....",
            "..OBBBBBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            "....OGGOOGGO........",
            "....................",
    };

    // ---- FALL (flapping: wings up, wings down, legs dangling) ----
    private static final String[] FALL_UP = {
            "OO..................",
            "OAOO................",
            ".OAAOO..............",
            ".OAAAAOO...OOOOOO...",
            "..OAAAAAO.OBYBEENOO.",
            "..OAAAAAAOOBBBENNNTO",
            "...OAAAAAOOBBOOOOOO.",
            "....OAAAAOBBO.......",
            "OBOOOOAAABBBO.......",
            ".OBBBBBAABBBBLO.....",
            ".OBBBBBBBBBBBLLO....",
            "..OBBBBBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".....OGO..OGO.......",
            "....OGGO..OGGO......",
    };
    private static final String[] FALL_DOWN = {
            "....................",
            "....................",
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            "OO.......OBBO.......",
            "OBOOOOOOOBBBO.......",
            ".OBBBBBBBBBBBLO.....",
            ".OOOOOOAABBBBLLO....",
            ".OAAAAAAOBBBBLLO....",
            "OAAAAAAOOBBBLLO.....",
            "OAAAAOO.OOOOOO......",
            ".OOOO...OGO.OGO.....",
            "........OGGO.OGGO...",
    };

    // ---- HELD (dangling, wings beating, feet kicking) ----
    private static final String[] HELD_A = {
            "OO..................",
            "OAOO................",
            ".OAAOO..............",
            ".OAAAAOO...OOOOOO...",
            "..OAAAAAO.OBYBEENOO.",
            "..OAAAAAAOOBBBENNNTO",
            "...OAAAAAOOBBOOOOOO.",
            "....OAAAAOBBO.......",
            "OBOOOOAAABBBO.......",
            ".OBBBBBAABBBBLO.....",
            ".OBBBBBBBBBBBLLO....",
            "..OBBBBBBBBBBBLLO...",
            "...OBBBBBBBBBBLLO...",
            "....OOOOOOOOOOOO....",
            ".......OGO.OGO......",
            ".......OGGOOGGO.....",
    };
    private static final String[] HELD_B = {
            "....................",
            "....................",
            "....................",
            "...........OOOOOO...",
            "..........OBYBEENOO.",
            "..........OBBBENNNTO",
            "..........OBBOOOOOO.",
            "OO.......OBBO.......",
            "OBOOOOOOOBBBO.......",
            ".OBBBBBBBBBBBLO.....",
            ".OOOOOOAABBBBLLO....",
            ".OAAAAAAOBBBBLLO....",
            "OAAAAAAOOBBBLLO.....",
            "OAAAAOO.OOOOOO......",
            ".OOOO..OGO.OGO......",
            ".......OGGOOGGO.....",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.0, STAND_A, STAND_A, STAND_LOW, STAND_A, STAND_BLINK, STAND_A, STAND_PREEN,
                    STAND_PREEN, STAND_A)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.0, SIT_A, SIT_A, SIT_A, SIT_B)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 4, JUMP_A)
            .anim(Pose.FALL, 6, FALL_UP, FALL_DOWN)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body, belly (breast highlight), leg, ear (knob and face mask), outline, eye, nose (bill),
                // accent (folded wing), tailTip (bill tip)
                new PetKind.Palette("Mute white", new Color(0xF4F4F0), new Color(0xFFFFFF), new Color(0x2C2C30),
                        new Color(0x1A1A1D), new Color(0x4C5566), new Color(0x1E1A18), new Color(0xF0862A),
                        new Color(0xD3D8DF), new Color(0xD9561F)),
                new PetKind.Palette("Black swan", new Color(0x3A3B44), new Color(0x4B4C56), new Color(0x1E1E22),
                        new Color(0x3A3B44), new Color(0x101014), new Color(0xE0363E), new Color(0xD8343C),
                        new Color(0x5E5F6B), new Color(0xF2EEE8)),
                new PetKind.Palette("Cygnet", new Color(0xAA9E92), new Color(0xC6BCB2), new Color(0x5A5450),
                        new Color(0x4A4440), new Color(0x4A3F38), new Color(0x1E1A18), new Color(0x8C7A78),
                        new Color(0x8F8377), new Color(0x5E5650)),
                new PetKind.Palette("Trumpeter", new Color(0xF7F7F4), new Color(0xFFFFFF), new Color(0x26262A),
                        new Color(0x18181B), new Color(0x4A5262), new Color(0x2A2A2E), new Color(0x34343B),
                        new Color(0xD6DADF), new Color(0x404048)));
    }
}
