// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.pixel;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;
import io.github.programmiererefz.codegschpaenli.render.Pose;

import java.awt.Color;
import java.util.List;

/**
 * Original pixel art: peacock. A slender bird with an iridescent blue neck and chest, a small fan-shaped crest, white
 * stripes above and below the eye, barred wings and a long green train dotted with eye-spots. Bobs its crest, blinks
 * and looks over its shoulder when idle, struts with a head-bobbing step, lifts the train off the ground when
 * running, settles with the train draped behind it, sleeps with its head turned back onto its wing, fans the train
 * into a half-circle display of eye-spots when jumping and flaps with scattered feathers when falling.
 *
 * <p>Palette slots: B head, neck and chest (and crest tips), L wing, E back and wing bars, A train, T eye-spot ring,
 * Y eye-spot centre, N beak, G legs; the face stripes are fixed white.</p>
 */
final class PixelPeacock {
    private PixelPeacock() {}

    private static final String[] STAND = {
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO..OG..OG..",
            "...OOOOOO...OGG.OGG.",
    };

    private static final String[] STAND_BLINK = {
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBOBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO..OG..OG..",
            "...OOOOOO...OGG.OGG.",
    };

    private static final String[] STAND_CREST = {
            "....................",
            "...............B.B.B",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO..OG..OG..",
            "...OOOOOO...OGG.OGG.",
    };

    private static final String[] STAND_LOOK = {
            "..............B.B.B.",
            "...............OOO..",
            "..............OBBBO.",
            "..............OBBWWO",
            "..............NBKBBO",
            "...............OWWBO",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO..OG..OG..",
            "...OOOOOO...OGG.OGG.",
    };

    private static final String[] STAND_LOOK_BLINK = {
            "..............B.B.B.",
            "...............OOO..",
            "..............OBBBO.",
            "..............OBBWWO",
            "..............NBOBBO",
            "...............OWWBO",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO..OG..OG..",
            "...OOOOOO...OGG.OGG.",
    };

    private static final String[] WALK_1 = {
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG.OG...",
            ".OOAAATAAO.OG...OG..",
            "...OOOOOO.OGG....OGG",
    };

    private static final String[] WALK_2 = {
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            "....OOOOYTEELELLBBBO",
            ".OOOAATATAAELELLBBBO",
            "OTYTATYTAAAOOOOOOOO.",
            ".OTAAATAAAO..OGOG...",
            "..OOOAAAAO...OG.OGG.",
            ".....OOOO....OGG....",
    };

    private static final String[] WALK_3 = {
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTAEELELLBBBO",
            "..OOOAATYTAELELLBBBO",
            ".OTAAATATAAOOOOOOOO.",
            "OTYTATYTAAO.OG..OG..",
            ".OOAAATAAO.OG....OG.",
            "...OOOOOO.OGG....OGG",
    };

    private static final String[] WALK_4 = {
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            "....OOOOYTEELELLBBBO",
            ".OOOAATATAAELELLBBBO",
            "OTYTATYTAAAOOOOOOOO.",
            ".OTAAATAAAO.OGOG....",
            "..OOOAAAAO.OGG.OG...",
            ".....OOOO......OGG..",
    };

    private static final String[] RUN_1 = {
            "....................",
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "OOO...........OBBKBN",
            "OAAOOO........OBWWO.",
            ".OTYTAOOOOOOOOOOBBO.",
            "..OTAATYTAAEELLOBBO.",
            "...OOAATAAEELLLLBBBO",
            ".....OOOAAAELELLBBBO",
            "........OOOOOOOOOOO.",
            "............OG...OG.",
            "...........OG.....OG",
            "..........OGG.......",
    };

    private static final String[] RUN_2 = {
            "....................",
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "OOOO..........OBWWO.",
            "OTYTOOOOOOOOOOOOBBO.",
            ".OTAATYTATAEELLOBBO.",
            "..OOAATATYEELLLLBBBO",
            "....OOOAATAELELLBBBO",
            ".......OOOOOOOOOOOO.",
            ".............OG.OG..",
            "...........OGG..OG..",
            "................OGG.",
    };

    private static final String[] RUN_3 = {
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "OOO...........OBBKBN",
            "OAAOOO........OBWWO.",
            ".OTYTAOOOOOOOOOOBBO.",
            "..OTAATYTAAEELLOBBO.",
            "...OOAATAAEELLLLBBBO",
            ".....OOOAAAELELLBBBO",
            "........OOOOOOOOOOO.",
            ".............OGGOGG.",
            "....................",
            "....................",
            "....................",
    };

    private static final String[] RUN_4 = {
            "....................",
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "OOOO..........OBWWO.",
            "OTYTOOOOOOOOOOOOBBO.",
            ".OTAATYTATAEELLOBBO.",
            "..OOAATATYEELLLLBBBO",
            "....OOOAATAELELLBBBO",
            ".......OOOOOOOOOOOO.",
            ".............OG.OG..",
            ".............OG..OG.",
            ".............OGG..OG",
    };

    private static final String[] SIT_A = {
            "....................",
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTYEELELLBBBO",
            "..OOOAATATAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_BLINK = {
            "....................",
            "....................",
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBOBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTYEELELLBBBO",
            "..OOOAATATAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_CREST = {
            "....................",
            "....................",
            "....................",
            "...............B.B.B",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTYEELELLBBBO",
            "..OOOAATATAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SIT_LOOK = {
            "....................",
            "....................",
            "..............B.B.B.",
            "...............OOO..",
            "..............OBBBO.",
            "..............OBBWWO",
            "..............NBKBBO",
            "...............OWWBO",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".....OOOTYEELELLBBBO",
            "..OOOAATATAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SLEEP_A = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..........B.B.B.....",
            "...........OOO......",
            "..........OBBBOOOO..",
            "..........OBBWWOBBO.",
            "..........NBOBBOBBBO",
            "........OOOOWWBOBBBO",
            ".....OOOAAEEOOOLLBBO",
            "..OOOAATAAAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] SLEEP_B = {
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "....................",
            "..........B.B.B.....",
            "...........OOO.OOO..",
            "..........OBBBO.BBO.",
            "..........OBBWWOBBBO",
            "........OONBOBBOBBBO",
            ".....OOOAAEOWWBOLBBO",
            "..OOOAATAAAELELLBBBO",
            "OOTYTATYTAAAEEEEBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
    };

    private static final String[] JUMP_A = {
            ".......OOOOO...B.B.B",
            ".....OOAAAAAOO..OOO.",
            "....OAAAATAAAAOOBBBO",
            "...OAATATYTATAOWWBBO",
            "..OAATYTATATYTOBBKBN",
            "..OATATAAAAATAOBWWO.",
            ".OATYTAAATAAATYOBBO.",
            ".OAATATATYTATATOBBO.",
            ".OAAATYTATAOOOOOBBO.",
            "OATAAATAEOOEELLLBBBO",
            "OTYTAAAEOEEELELLBBBO",
            "OATAAAAEOEELELLLBBBO",
            "OOOOOOOOOOOOOOOOOOO.",
            "............OG..OG..",
            "............OG..OG..",
            "............OG..OG..",
    };

    private static final String[] FALL_A = {
            "..O....OO......B.B.B",
            ".OTO..OLLO......OOO.",
            "OTYTO.OLELO....OBBBO",
            ".OTAO..OLELO..OWWBBO",
            "..OOAO.OELELO.OBBKBN",
            "....OAO.OLELO.OBWWO.",
            ".O...OAO.OLELO.OBBO.",
            "OTOO..OAO.OLLO.OBBO.",
            "TYTAOOOOAO.OOOOOBBO.",
            "OTOOAAAAOOOEEEEEBBBO",
            ".O..OOOOOEEEEEEEBBBO",
            "..O.OOOAOEEEEEEEBBBO",
            ".OTOAAAOAOOOOOOOOOO.",
            "OTYTOOOTAO..OG..OG..",
            ".OTO.OTYTO..OG..OG..",
            "..O...OTO...OG..OG..",
    };

    private static final String[] FALL_B = {
            "....O...............",
            "...OTO.........B.B.B",
            "..OTYTO........OBBBO",
            "...OTAO.......OWWBBO",
            ".O..OOAO......OBBKBN",
            "OTO..OAO......OBWWO.",
            "TYTOO.OAO......OBBO.",
            "OTOAAOOOAO.....OBBO.",
            ".O.OOAAOAO.OOOOOBBO.",
            ".O...OOAOOOOOOEEBBBO",
            "OTOOOOAAOOLELOEEBBBO",
            "TYTAAAOOOLELOEEEBBBO",
            "OTOOOOOOLELOOOOOOOO.",
            ".O..OTOLLLO.OG..OG..",
            "...OTYOOOO..OG..OG..",
            "....OTO.....OG..OG..",
    };

    private static final String[] HELD_A = {
            "...............B.B.B",
            "................OOO.",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            ".......OATEELELLBBBO",
            "......OATYTELELLBBBO",
            ".....OATATAOOOOOOOO.",
            "....OATYTAO.OG..OG..",
            "....OAATAO..OG..OG..",
            ".....OOOO...OG..OG..",
    };

    private static final String[] HELD_B = {
            "....................",
            "...............B.B.B",
            "...............OBBBO",
            "..............OWWBBO",
            "..............OBBKBN",
            "..............OBWWO.",
            "...............OBBO.",
            "...............OBBO.",
            "...........OOOOOBBO.",
            "........OOOEELLLBBBO",
            "........OAEELELLBBBO",
            ".......OAAAELELLBBBO",
            ".......OATAAOOOOOOO.",
            "......OATYTAOG..OG..",
            "......OAATAOOG..OG..",
            ".......OOOO.OG..OG..",
    };

    static final PixelSheet SHEET = PixelSheet.builder(20, 16)
            .anim(Pose.STAND, 2.5, STAND, STAND, STAND_BLINK, STAND, STAND_CREST, STAND, STAND_CREST, STAND, STAND,
                    STAND_LOOK, STAND_LOOK, STAND_LOOK_BLINK, STAND_LOOK, STAND, STAND_BLINK, STAND)
            .anim(Pose.WALK, 0, WALK_1, WALK_2, WALK_3, WALK_4)
            .anim(Pose.RUN, 0, RUN_1, RUN_2, RUN_3, RUN_4)
            .anim(Pose.SIT, 1.5, SIT_A, SIT_A, SIT_BLINK, SIT_A, SIT_CREST, SIT_A, SIT_A, SIT_LOOK, SIT_LOOK, SIT_A)
            .anim(Pose.SLEEP, 1.2, SLEEP_A, SLEEP_B)
            .anim(Pose.JUMP, 1, JUMP_A)
            .anim(Pose.FALL, 8, FALL_A, FALL_B)
            .anim(Pose.HELD, 4, HELD_A, HELD_B)
            .build();

    // body (neck/chest), belly (wing), leg, ear (back), outline, eye (eye-spot centre), nose (beak), accent (train),
    // tailTip (eye-spot ring)
    static List<PetKind.Palette> palettes() {
        return List.of(
                new PetKind.Palette("Indian blue", new Color(0x1E6FD8), new Color(0xCDA870), new Color(0x8C7E70),
                        new Color(0x1E4E57), new Color(0x0C1530), new Color(0x1B2A8A), new Color(0xB8AA94),
                        new Color(0x3C9A3E), new Color(0xE0B23A)),
                new PetKind.Palette("Green peafowl", new Color(0x2E9E72), new Color(0x3C6FA8), new Color(0x6E6A62),
                        new Color(0x2B5A44), new Color(0x0C2218), new Color(0x2A2F90), new Color(0x7E7868),
                        new Color(0x6AAE3A), new Color(0xE8C04A)),
                new PetKind.Palette("White", new Color(0xF4F4F0), new Color(0xE6E3DA), new Color(0xD8B8A8),
                        new Color(0xDEDCD4), new Color(0x707080), new Color(0xB8B6AA), new Color(0xE0CDA8),
                        new Color(0xECEBE4), new Color(0xD2CFC0)),
                new PetKind.Palette("Peahen", new Color(0x2F8A6E), new Color(0xA6957E), new Color(0x7A6E62),
                        new Color(0x8A7A68), new Color(0x2A2018), new Color(0x5A4A38), new Color(0x9A8C78),
                        new Color(0x9A8A74), new Color(0xB8A68C)));
    }
}
