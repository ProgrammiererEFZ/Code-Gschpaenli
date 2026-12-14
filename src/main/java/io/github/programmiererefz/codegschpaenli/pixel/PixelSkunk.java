// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: skunk. Waddles along with its plume held high, sits under its tail like an umbrella, sleeps
 * curled up beneath it, does a warning handstand when it jumps and lets out a tiny green puff when it falls. The puff
 * uses the accent slot, which is pale green in every palette; the ear slot only colours the flank spots.
 */
final class PixelSkunk {
    private PixelSkunk() {}

    private static final String[] STAND_A = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
            "..OGGGO...OGGGO.....",
    };

    private static final String[] STAND_SWAY = {
            "...OOOOO............",
            "..OTTTBBOO..........",
            ".OTTTTBBBBO.........",
            "OTTBTTTBBBO.........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
            "..OGGGO...OGGGO.....",
    };

    private static final String[] STAND_SNIFF = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLN",
            ".OBBBLLLLLLBBBBYYBBO",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
            "..OGGGO...OGGGO.....",
    };

    private static final String[] STAND_BLINK = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBBBBLO",
            ".OBBBLLLLLLBBBBOOBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
            "..OGGGO...OGGGO.....",
    };

    private static final String[] WALK_1 = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOOGGGO....",
            ".OGGGO.....OGGGO....",
    };

    private static final String[] WALK_2 = {
            "....................",
            "...OOOOO............",
            "..OTTTBBOO..........",
            ".OTTTTBBBBO.........",
            "OTTBTTTBBBO.........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
    };

    private static final String[] WALK_3 = {
            "...OOOOO............",
            "..OTTTBBOO..........",
            ".OTTTTBBBBO.........",
            "OTTBTTTBBBO.........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
            "...OGGGO.OGGGO......",
    };

    private static final String[] WALK_4 = {
            "....................",
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOGGGO.....",
    };

    private static final String[] RUN_1 = {
            "....................",
            "OOOO................",
            "TTTTOOO.............",
            "OTTTBBBOOO..........",
            "OBBTTTBBBBO..OO.....",
            ".OBBBTTTTBO.OEOOOO..",
            "..OBBBBTTTOOLLLLLLO.",
            "..OBBBBBTTBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            ".OGGGOOOOOOOOGGGO...",
            "OGGO...........OGGO.",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "OOOOOO..............",
            "TTTTBBOOO...........",
            "OTTTTBBBBOO..OO.....",
            ".OOBBTTTTBO.OEOOOO..",
            "...OBBBTTTOOLLLLLLO.",
            "..OBBBBBTTBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OOOGGGOOGGGOO.....",
            "....OGGGOOGGGO......",
    };

    private static final String[] RUN_3 = {
            "....................",
            "OOOO................",
            "TTTTOOO.............",
            "OTTTBBBOOO..........",
            "OBBTTTBBBBO..OO.....",
            ".OBBBTTTTBO.OEOOOO..",
            "..OBBBBTTTOOLLLLLLO.",
            "..OBBBBBTTBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "..OGGGOOOOOOGGGO....",
            ".OGGO.......OGGO....",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "OOOOOO..............",
            "TTTTBBOOO...........",
            "OTTTTBBBBOO..OO.....",
            ".OOBBTTTTBO.OEOOOO..",
            "...OBBBTTTOOLLLLLLO.",
            "..OBBBBBTTBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "...OOGGGOGGGOO......",
            "....OGGGOGGGO.......",
    };

    private static final String[] SIT_A = {
            "..OOOOOOO...........",
            ".OTTTTTTTOO..OO.....",
            "OTTBBBBBBTTOOEOOOO..",
            "OTBBBBBBBTTOLLLLLLO.",
            "OBBBBBBBBTOLLBBBLLBO",
            "OBBBOOOOOOLLBBBYWBLO",
            "OBBBOBBBLLLBBBBYYBBN",
            "OBBBOBLLLBBBBBBBBBO.",
            "OBBBOLLBBBBBBBBBBO..",
            "OBBBLLBBEBBBBBBBBO..",
            "OBBBLBBBBBBBEBBBBBO.",
            ".OBBBBEBBBBBBBBBBBO.",
            ".OBBBBBBBEBBBBBBBO..",
            ".OBBEBBBBBBBOGGGO...",
            "..OBBBBBBBBOOGGGO...",
            "...OOGGGOOOOOGGGGO..",
    };

    private static final String[] SIT_SNIFF = {
            "..OOOOOOO...........",
            ".OTTTTTTTOO..OO.....",
            "OTTBBBBBBTTOOEOOOO..",
            "OTBBBBBBBTTOLLLLLLO.",
            "OBBBBBBBBTOLLBBBLLBO",
            "OBBBOOOOOOLLBBBYWBLN",
            "OBBBOBBBLLLBBBBYYBBO",
            "OBBBOBLLLBBBBBBBBBO.",
            "OBBBOLLBBBBBBBBBBO..",
            "OBBBLLBBEBBBBBBBBO..",
            "OBBBLBBBBBBBEBBBBBO.",
            ".OBBBBEBBBBBBBBBBBO.",
            ".OBBBBBBBEBBBBBBBO..",
            ".OBBEBBBBBBBOGGGO...",
            "..OBBBBBBBBOOGGGO...",
            "...OOGGGOOOOOGGGGO..",
    };

    private static final String[] SIT_BLINK = {
            "..OOOOOOO...........",
            ".OTTTTTTTOO..OO.....",
            "OTTBBBBBBTTOOEOOOO..",
            "OTBBBBBBBTTOLLLLLLO.",
            "OBBBBBBBBTOLLBBBLLBO",
            "OBBBOOOOOOLLBBBBBBLO",
            "OBBBOBBBLLLBBBBOOBBN",
            "OBBBOBLLLBBBBBBBBBO.",
            "OBBBOLLBBBBBBBBBBO..",
            "OBBBLLBBEBBBBBBBBO..",
            "OBBBLBBBBBBBEBBBBBO.",
            ".OBBBBEBBBBBBBBBBBO.",
            ".OBBBBBBBEBBBBBBBO..",
            ".OBBEBBBBBBBOGGGO...",
            "..OBBBBBBBBOOGGGO...",
            "...OOGGGOOOOOGGGGO..",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "...OOOOOOO..........",
            ".OOTTTTTTTOO........",
            "OTTBBBBBBBTTO.......",
            "OTBBBBBBBBBBTO......",
            "OBBBBBBBBBBBTOO.....",
            "OBBBBBBBBBBTOEOOOO..",
            "OBBBBBBBBBTOLLLLLLO.",
            "OBBBEBBBBBBLLBBBLLBO",
            "OBBEBBBBEBBBBBBBBBLO",
            ".OBBBBEBBBBBBBBOOBBN",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "...OOOOOOO..........",
            ".OOTTTTTTTOO........",
            "OTTBBBBBBBTTO.......",
            "OTTBBBBBBBTTO.......",
            "OTBBBBBBBBBBTO......",
            "OBBBBBBBBBBBTOO.....",
            "OBBBBBBBBBBTOEOOOO..",
            "OBBBBBBBBBTOLLLLLLO.",
            "OBBBEBBBBBBLLBBBLLBO",
            "OBBEBBBBEBBBBBBBBBLO",
            ".OBBBBEBBBBBBBBOOBBN",
            "..OOOOOOOOOOOOOOOOO.",
    };

    private static final String[] JUMP_A = {
            "..OOOOOO............",
            ".OTTTTTTOO..........",
            "OTTBBBBTTTO.........",
            "OTBBTTBBBBTOOO......",
            "OBBBBTTBBBBOGGO.....",
            ".OBBBBTTBBOBGGO.....",
            "..OOBBBTLLBBBGO.....",
            "....OOBBLLLBBBO.....",
            "......OBBLLBBOO.....",
            ".......OBBLLOEOOOO..",
            ".......OBBBLLLLLLLO.",
            "......OBBBBLLBBBLLBO",
            ".....OBBBBBBBBBYWBLO",
            "....OGGOBBBBBBBYYBBN",
            "....OGGOBBBBBBBBBBO.",
            "....OGGO.OOOOOOOOO..",
    };

    private static final String[] FALL_A = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBWWBLO",
            ".OOOBOOLLLLBBBBWYBBN",
            ".OAAOAAOBEBBBBBBBBO.",
            "OAWAAAAOBBBEBBBBBO..",
            "OAAAAAOBEBBBBBBBO...",
            ".OOOOOBBBBEBBBBO....",
            ".OGOOOOOOOOOOOGO....",
            "OGO...........OGGO..",
    };

    private static final String[] FALL_B = {
            "..OOOOO.............",
            ".OTTTBBOO...........",
            "OTTTTBBBBO..........",
            "OTBTTTBBBO..........",
            "OBBBTTTBBO...OO.....",
            ".OBBBTTTBO..OEOOOO..",
            ".OBBBBTTTOOOLLLLLLO.",
            "OOOBBBBTTBBLLBBBLLBO",
            "OAOBOOLLLLLLBBBWWBLO",
            ".OOOAAOLLLLBBBBWYBBN",
            ".OAWAAAOBEBBBBBBBBO.",
            "OAAAAAAOBBBEBBBBBO..",
            ".OOOOOOBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            ".OGOOOOOOOOOOOGO....",
            "OGO...........OGGO..",
    };

    private static final String[] HELD_A = {
            "O.OOOOO.O...........",
            ".OTTTTBBOO..........",
            "OTTTTBBBBBO.........",
            "OTBTTTBBBBO.........",
            "OBBBTTTBBBO..OO.....",
            "OBBBBTTTBBO.OEOOOO..",
            ".OBBBBTTTBOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "...OGGOOOOOOGGO.....",
            "...OGGO....OGGO.....",
    };

    private static final String[] HELD_B = {
            "O.OOOOO.O...........",
            ".OTTTTBBOO..........",
            "OTTTTBBBBBO.........",
            "OTBTTTBBBBO.........",
            "OBBBTTTBBBO..OO.....",
            "OBBBBTTTBBO.OEOOOO..",
            ".OBBBBTTTBOOLLLLLLO.",
            "..OBBBBTTBBLLBBBLLBO",
            ".OBBBBLLLLLLBBBYWBLO",
            ".OBBBLLLLLLBBBBYYBBN",
            ".OBBEBBBBEBBBBBBBBO.",
            ".OBBBBEBBBBEBBBBBO..",
            ".OBEBBBBEBBBBBBBO...",
            "..OBBBBBBBEBBBBO....",
            "...OGGOOOOOOGGO.....",
            "..OGGO......OGGO....",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND_A, STAND_SWAY, STAND_A, STAND_SWAY, STAND_A, STAND_SNIFF, STAND_A, STAND_SWAY,
                    STAND_A, STAND_BLINK)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 2.5, SIT_A, SIT_A, SIT_SNIFF, SIT_A, SIT_A, SIT_BLINK, SIT_A, SIT_SNIFF)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 5, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    static List<PetKind.Palette> palettes() {
        return List.of(
                // name, body, stripe (belly slot), leg, flank spots (ear slot), outline, eye, nose,
                // puff cloud (accent, pale green in every palette), tail plume
                new PetKind.Palette("Classic", new Color(0x2E2E35), new Color(0xF7F6F2), new Color(0x26262C),
                        new Color(0x2E2E35), new Color(0x0D0D10), new Color(0x6E4A34), new Color(0x1C1C22),
                        new Color(0xBFE6A0), new Color(0xFFFFFF)),
                new PetKind.Palette("Brown", new Color(0x5A3F2E), new Color(0xF4E6CC), new Color(0x4A3324),
                        new Color(0x5A3F2E), new Color(0x21140C), new Color(0x120A06), new Color(0x2C1A12),
                        new Color(0xBFE6A0), new Color(0xFBF1DE)),
                new PetKind.Palette("Spotted", new Color(0x2B2729), new Color(0xFFFFFF), new Color(0x232022),
                        new Color(0xF2F0EA), new Color(0x0D0B0C), new Color(0x6E4A34), new Color(0x1C1A1B),
                        new Color(0xBFE6A0), new Color(0xF7F5F0)),
                new PetKind.Palette("Albino", new Color(0xEFE6D6), new Color(0xFFFDF8), new Color(0xE6DAC6),
                        new Color(0xEFE6D6), new Color(0x9C8B78), new Color(0xC2304A), new Color(0xEE8F9A),
                        new Color(0xBFE6A0), new Color(0xFFFFFF)));
    }
}
