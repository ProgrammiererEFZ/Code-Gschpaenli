// Copyright (C) 2026 ProgrammiererEFZ
// SPDX-License-Identifier: GPL-3.0-only
// Additional permission under GNU GPL version 3 section 7: see the NOTICE file.

package io.github.programmiererefz.codegschpaenli.settings;

import io.github.programmiererefz.codegschpaenli.pet.PetKind;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** Default names offered when adopting a pet. */
public final class PetNames {

    private static final List<String> COMMON = List.of(
            "Pixel", "Byte", "Mochi", "Biscuit", "Nugget", "Pepper", "Waffles", "Noodle", "Tofu", "Pickle",
            "Sprout", "Maple", "Cookie", "Juniper", "Ziggy", "Olive", "Bean", "Dumpling", "Clover", "Sushi");

    private static final List<String> CAT = List.of("Whiskers", "Luna", "Tiger", "Miso", "Marmalade", "Kernel", "Socks", "Nova");
    private static final List<String> DOG = List.of("Buddy", "Rex", "Scout", "Bailey", "Ruby", "Lambda", "Max", "Daisy");
    private static final List<String> FOX = List.of("Ember", "Rusty", "Russet", "Sly", "Copper", "Saffron", "Kit");
    private static final List<String> BUNNY = List.of("Thistle", "Clover", "Hopper", "Cottontail", "Bun", "Dandelion");
    private static final List<String> PANDA = List.of("Bao", "Bamboo", "Mei", "Inkblot", "Panko", "Lin");
    private static final List<String> DUCK = List.of("Quackers", "Puddle", "Waddles", "Ducky", "Rubber", "Splash");
    private static final List<String> FROG = List.of("Ribbit", "Lily", "Hopscotch", "Toad", "Croak");
    private static final List<String> HEDGEHOG = List.of("Spike", "Prickles", "Bramble", "Quill", "Hazel");
    private static final List<String> RACCOON = List.of("Bandit", "Pockets", "Sneaky", "Trashy", "Ringo", "Masky");
    private static final List<String> HAMSTER = List.of("Peanut", "Cheeks", "Crumbs", "Butterscotch", "Nibbles", "Pip");
    private static final List<String> PIG = List.of("Truffle", "Hamlet", "Oinkers", "Petal", "Bacon", "Snout");
    private static final List<String> PENGUIN = List.of("Tuxedo", "Pebble", "Waddle", "Slider", "Iceberg", "Icicle");
    private static final List<String> MOUSE = List.of("Squeak", "Cheddar", "Whisper", "Click", "Brie", "Scroll");
    private static final List<String> SQUIRREL = List.of("Hazelnut", "Acorn", "Pinecone", "Nutmeg", "Scamper", "Cache");
    private static final List<String> TURTLE = List.of("Shelly", "Tortellini", "Speedy", "Sheldon", "Drift", "Mossy");
    private static final List<String> KOALA = List.of("Eucalyptus", "Kip", "Gumtree", "Matilda", "Snoozy", "Gumnut");
    private static final List<String> SHEEP = List.of("Woolly", "Dolly", "Fleecy", "Baabara", "Cotton", "Cumulus");
    private static final List<String> LION = List.of("Leo", "Jabari", "Amara", "Kibo", "Sunny", "Roary");
    private static final List<String> OWL = List.of("Hoot", "Wisp", "Athena", "Nightly", "Euclid", "Hooty");
    private static final List<String> LADYBUG = List.of("Dotty", "Scarlet", "Polka", "Breakpoint", "Spotty", "Bugsy", "Lady");
    private static final List<String> SEAL = List.of("Selkie", "Surf", "Blubber", "Sandy", "Pebbles", "Squishy");
    private static final List<String> CHICKEN = List.of("Henrietta", "Nugget", "Pecky", "Clucky", "Eggbert", "Drumstick");
    private static final List<String> AXOLOTL = List.of("Axel", "Gilly", "Lotl", "Bubbles", "Frilly", "Mochi");
    private static final List<String> PARROT = List.of("Polly", "Kiwi", "Mango", "Chatter", "Captain", "Rio", "Paprika");
    private static final List<String> COCKATOO = List.of("Crest", "Lemon", "Snowball", "Cookie", "Banjo", "Mohawk");
    private static final List<String> BEE = List.of("Buzz", "Honey", "Bumble", "Pollen", "Beeswax", "Nectar", "Stinger");
    private static final List<String> CRAB = List.of("Clawdia", "Snips", "Pincer", "Coral", "Bisque", "Sidestep");
    private static final List<String> SNAIL = List.of("Escargot", "Glide", "Comet", "Slimey", "Spiral", "Shelldon", "Lazy Loader");
    private static final List<String> BAT = List.of("Echo", "Lychee", "Fig", "Nightshade", "Flitter", "Ping", "Dusk");
    private static final List<String> OCELOT = List.of("Rosetta", "Ozzy", "Speckles", "Pounce", "Dotcom", "Tawny");
    private static final List<String> OTTER = List.of("Otto", "Ripple", "Kelp", "Brook", "Paddle", "Shale", "Slick");
    private static final List<String> RED_PANDA = List.of("Maple", "Sienna", "Momo", "Firefly", "Tango", "Cinnamon", "Fluffball");
    private static final List<String> SLOTH = List.of("Hustle", "Mossimo", "Lento", "Dozy", "Hangtime", "Async", "Snail Mail");
    private static final List<String> FLAMINGO = List.of("Rosie", "Flora", "Shrimpy", "Blush", "Stilts", "Peaches");
    private static final List<String> GOAT = List.of("Billy", "Nanny", "Pogo", "Capri", "Gruff", "Feta", "Bleat");
    private static final List<String> COW = List.of("Bella", "Blüemli", "Heidi", "Rösli", "Edelweiss", "Moo-ve", "Cudsworth");
    private static final List<String> PONY = List.of("Biscuit", "Meadow", "Shortbread", "Shetty", "Toffee", "Pixel", "Fudge");
    private static final List<String> FAWN = List.of("Thicket", "Bluebell", "Dapple", "Fern", "Foxglove", "Speckle", "Sprout");
    private static final List<String> HIPPO = List.of("Lilypad", "Burble", "Muddy", "Hugo", "Wallow", "Puddles", "Chonk");
    private static final List<String> ELEPHANT = List.of("Tembo", "Tusky", "Trumpet", "Dumpling", "Ellie", "Jumbo", "Memo");
    private static final List<String> KANGAROO = List.of("Springer", "Boomer", "Joey", "Mallee", "Bounce", "Bounder", "Wattle");
    private static final List<String> PLATYPUS = List.of("Platty", "Riffle", "Paddle Bill", "Eddy", "Duckbill", "Murray", "Webster");
    private static final List<String> CHAMELEON = List.of("Kami", "Prism", "Twig", "Swivel", "Hue", "Lurk", "Leafy");
    private static final List<String> PUFFIN = List.of("Puffkin", "Sprat", "Clownie", "Tammie", "Beaky", "Skerry", "Nori");
    private static final List<String> TOUCAN = List.of("Toco", "Tamarillo", "Banana", "Bigbill", "Guava", "Papaya", "Rainbow");
    private static final List<String> MEERKAT = List.of("Sentry", "Burrow", "Dune", "Peeper", "Kalahari", "Lookout", "Daybreak");
    private static final List<String> ARMADILLO = List.of("Dillo", "Armando", "Rolly", "Cobble", "Tank", "Scute", "Nacho");
    private static final List<String> BEAVER = List.of("Timber", "Chomper", "Bucky", "Willow", "Aspen", "Birch", "Lodge");
    private static final List<String> POLAR_BEAR = List.of("Snowdrift", "Nanuq", "Blizzard", "Floe", "Tundra", "Frosty", "Aurora");
    private static final List<String> OCTOPUS = List.of("Inky", "Octavia", "Squiggles", "Tako", "Bloop", "Eightball", "Marina");
    private static final List<String> CATERPILLAR = List.of("Inchy", "Munch", "Wiggles", "Nibbler", "Squiggle", "Chrysalis", "Hotfix");
    private static final List<String> ALPACA = List.of("Fluffy", "Cusco", "Paquita", "Quinoa", "Fuzz", "Topknot", "Pacarina");
    private static final List<String> WOLF = List.of("Sierra", "Shadow", "Grey", "Koda", "Flint", "Fang", "Moonsong");
    private static final List<String> LEMUR = List.of("Maki", "Katta", "Tamarind", "Baobab", "Ringlet", "Solstice", "Mada");
    private static final List<String> MOLE = List.of("Digby", "Molly", "Velvet", "Tunnel", "Rummage", "Burrows", "Mound");
    private static final List<String> DRAGON = List.of("Blaze", "Sparky", "Cinder", "Scorch", "Gem", "Flicker", "Smudge");
    private static final List<String> BADGER = List.of("Brock", "Sett", "Grizzle", "Snuffles", "Heather", "Trundle", "Nettle");
    private static final List<String> TIGER = List.of("Stripes", "Raja", "Tora", "Amber", "Rumble", "Bengal", "Paws");
    private static final List<String> GIRAFFE = List.of("Twiga", "Stretch", "Acacia", "Lanky", "Ossie", "Savanna", "Highness");
    private static final List<String> SKUNK = List.of("Pepper", "Stripe", "Petunia", "Domino", "Whiffy", "Magpie", "Sage");
    private static final List<String> PEACOCK = List.of("Indigo", "Sapphire", "Jewel", "Strut", "Opal", "Plume", "Argus");
    private static final List<String> GECKO = List.of("Sticky", "Freckles", "Mottle", "Pad Thai", "Wally", "Lickety", "Tangerine");
    private static final List<String> GUINEA_PIG = List.of("Popcorn", "Wheeky", "Pumpkin", "Patches", "Timothy", "Biscotti", "Haystack");
    private static final List<String> SNAKE = List.of("Noodle", "Coil", "Hiss", "Zigzag", "Monty", "Sssyntax", "Wiggle");
    private static final List<String> ZEBRA = List.of("Zuri", "Barcode", "Pyjama", "Humbug", "Zed", "Dash", "Zeb");
    private static final List<String> RHINO = List.of("Nubbin", "Kifaru", "Clay", "Bumper", "Thandi", "Rumbler", "Wallop");
    private static final List<String> CROCODILE = List.of("Snappy", "Chomp", "Bask", "Mangrove", "Nilo", "Toothy", "Bayou");
    private static final List<String> SWAN = List.of("Lilia", "Cygnus", "Pen", "Lohengrin", "Swanky", "Lakeside", "Feathers");
    private static final List<String> RAVEN = List.of("Huginn", "Muninn", "Corvin", "Edgar", "Onyx", "Trinket", "Cawmit");
    private static final List<String> MONKEY = List.of("Cappuccino", "Chico", "Tufty", "Plantain", "Bongo", "Kiki", "Monkeypatch");
    private static final List<String> WOMBAT = List.of("Tubby", "Dozer", "Wombo", "Mudge", "Boulder", "Cobber", "Spud");
    private static final List<String> KIWI = List.of("Kiri", "Ponga", "Rimu", "Huhu", "Totara", "Kauri", "Grep");

    private PetNames() {
    }

    public static String random(PetKind kind) {
        List<String> specific = switch (kind.name().replace("PIXEL_", "")) {
            case "CAT" -> CAT;
            case "DOG" -> DOG;
            case "FOX" -> FOX;
            case "BUNNY" -> BUNNY;
            case "PANDA" -> PANDA;
            case "DUCK" -> DUCK;
            case "FROG" -> FROG;
            case "HEDGEHOG" -> HEDGEHOG;
            case "RACCOON" -> RACCOON;
            case "HAMSTER" -> HAMSTER;
            case "PIG" -> PIG;
            case "PENGUIN" -> PENGUIN;
            case "MOUSE" -> MOUSE;
            case "TURTLE" -> TURTLE;
            case "KOALA" -> KOALA;
            case "SHEEP" -> SHEEP;
            case "LION" -> LION;
            case "OWL" -> OWL;
            case "SQUIRREL" -> SQUIRREL;
            case "LADYBUG" -> LADYBUG;
            case "SEAL" -> SEAL;
            case "CHICKEN" -> CHICKEN;
            case "AXOLOTL" -> AXOLOTL;
            case "PARROT" -> PARROT;
            case "COCKATOO" -> COCKATOO;
            case "BEE" -> BEE;
            case "CRAB" -> CRAB;
            case "SNAIL" -> SNAIL;
            case "BAT" -> BAT;
            case "OCELOT" -> OCELOT;
            case "OTTER" -> OTTER;
            case "RED_PANDA" -> RED_PANDA;
            case "SLOTH" -> SLOTH;
            case "FLAMINGO" -> FLAMINGO;
            case "GOAT" -> GOAT;
            case "COW" -> COW;
            case "PONY" -> PONY;
            case "FAWN" -> FAWN;
            case "HIPPO" -> HIPPO;
            case "ELEPHANT" -> ELEPHANT;
            case "KANGAROO" -> KANGAROO;
            case "PLATYPUS" -> PLATYPUS;
            case "CHAMELEON" -> CHAMELEON;
            case "PUFFIN" -> PUFFIN;
            case "TOUCAN" -> TOUCAN;
            case "MEERKAT" -> MEERKAT;
            case "ARMADILLO" -> ARMADILLO;
            case "BEAVER" -> BEAVER;
            case "POLAR_BEAR" -> POLAR_BEAR;
            case "OCTOPUS" -> OCTOPUS;
            case "CATERPILLAR" -> CATERPILLAR;
            case "ALPACA" -> ALPACA;
            case "WOLF" -> WOLF;
            case "LEMUR" -> LEMUR;
            case "MOLE" -> MOLE;
            case "DRAGON" -> DRAGON;
            case "BADGER" -> BADGER;
            case "TIGER" -> TIGER;
            case "GIRAFFE" -> GIRAFFE;
            case "SKUNK" -> SKUNK;
            case "PEACOCK" -> PEACOCK;
            case "GECKO" -> GECKO;
            case "GUINEA_PIG" -> GUINEA_PIG;
            case "SNAKE" -> SNAKE;
            case "ZEBRA" -> ZEBRA;
            case "RHINO" -> RHINO;
            case "CROCODILE" -> CROCODILE;
            case "SWAN" -> SWAN;
            case "RAVEN" -> RAVEN;
            case "MONKEY" -> MONKEY;
            case "WOMBAT" -> WOMBAT;
            case "KIWI" -> KIWI;
            default -> COMMON;
        };
        ThreadLocalRandom r = ThreadLocalRandom.current();
        List<String> pool = r.nextBoolean() ? specific : COMMON;
        return pool.get(r.nextInt(pool.size()));
    }

    /** A short greeting for the roll call. */
    public static String greeting(PetKind kind) {
        return switch (kind.name().replace("PIXEL_", "")) {
            case "CAT" -> "Meow! Your code compiles... probably.";
            case "DOG" -> "Woof! Shall we fetch some bugs?";
            case "FOX" -> "Yip! What does the fox refactor?";
            case "BUNNY" -> "*twitches nose* Hop to it!";
            case "PANDA" -> "*munches bamboo* Take a break soon.";
            case "DUCK" -> "Quack! Have you tried explaining it to me?";
            case "FROG" -> "Ribbit. I caught a bug for you.";
            case "HEDGEHOG" -> "*snuffles* Careful, sharp edges in that code.";
            case "RACCOON" -> "*rummages* One dev's dead code is my treasure.";
            case "HAMSTER" -> "*stuffs cheeks* I'm caching everything for later.";
            case "PIG" -> "Oink! Rolling around in your legacy code.";
            case "PENGUIN" -> "*waddles* Sliding in to review your kernel patch.";
            case "MOUSE" -> "Squeak! Point and click, point and click.";
            case "TURTLE" -> "Slow and steady passes the tests.";
            case "KOALA" -> "*yawns* Wake me when the build is green.";
            case "SHEEP" -> "Baa! I've been counting your bugs to fall asleep.";
            case "LION" -> "Roar! I'm the king of this codebase.";
            case "OWL" -> "Hoo! Still up debugging? Me too.";
            case "SQUIRREL" -> "*buries a nut* I stashed your snippets for winter.";
            case "LADYBUG" -> "*flutters* Relax, I'm the only bug you'll ever want in your code.";
            case "SEAL" -> "*claps flippers* Arf! Seal of approval on that commit.";
            case "CHICKEN" -> "*pecks at the screen* Bawk! Found a bug, can I eat it?";
            case "AXOLOTL" -> "*wiggles gills* I regenerate, you refactor. Same thing really.";
            case "PARROT" -> "Squawk! Hello world! Hello world! *repeats it until it compiles*";
            case "COCKATOO" -> "*raises crest* SCREECH! Oh, sorry. Is this a meeting?";
            case "BEE" -> "Bzzz! Busy as a bee, pollinating your pull requests.";
            case "CRAB" -> "*snip snip* Let me trim that trailing whitespace for you.";
            case "SNAIL" -> "*slides in* No rush, I left a trail so you can find your way back.";
            case "BAT" -> "*squeak* My echolocation found a bug two files over.";
            case "OCELOT" -> "*pads silently* I spotted a bug... and a few more rosettes.";
            case "OTTER" -> "*juggles a pebble* Holding paws so we never drift from main.";
            case "RED_PANDA" -> "*rears up, paws in the air* Ta-da! Your build looks ferociously fluffy.";
            case "SLOTH" -> "*waves... very... slowly* Hi! No rush, the build gets there eventually. So do I.";
            case "FLAMINGO" -> "*balances on one leg* Perfectly stable, unlike that build.";
            case "GOAT" -> "*chews thoughtfully* Mind if I nibble on that stack trace?";
            case "COW" -> "*ding-ding* Mooo! Chewing on your diff, it needs a second pass.";
            case "PONY" -> "*shakes mane* Neigh! Small pony, big horsepower. Let's trot through that backlog.";
            case "FAWN" -> "*wobbles on long legs* Still finding my feet, just like this codebase.";
            case "HIPPO" -> "*big yawn* Don't mind me, just wallowing in your mud... I mean, your merge conflicts.";
            case "ELEPHANT" -> "*toots trunk* An elephant never forgets... unlike your uncommitted changes.";
            case "KANGAROO" -> "*thumps a big foot* I can leap over that whole stack trace in one bound.";
            case "PLATYPUS" -> "*flaps tail* Part duck, part beaver, all merge conflict. Hi!";
            case "CHAMELEON" -> "*one eye on you, one eye on the code* Thwip! Got a bug. Still blending in?";
            case "PUFFIN" -> "*flaps in, beak full of fish* Mmf! Brought you some fresh commits. Ten at once, no squash.";
            case "TOUCAN" -> "*clacks bill* Big beak, bigger diffs. Toucan play at this game.";
            case "MEERKAT" -> "*stands on tiptoe* Lookout post manned. No merge conflicts on the horizon.";
            case "ARMADILLO" -> "*uncurls* Oh, it's you. I rolled up when I saw that stack trace.";
            case "BEAVER" -> "*slaps tail* Chomp chomp! I dammed up that memory leak. Busy beaver, clean build.";
            case "POLAR_BEAR" -> "*belly-slides in* Ice to meet you! Shall we break the ice on that backlog?";
            case "OCTOPUS" -> "*waves all eight arms* Eight hands on deck! I can review, refactor and resolve conflicts at once.";
            case "CATERPILLAR" -> "*inches over* Still a work in progress. One day this code and I will both have wings.";
            case "ALPACA" -> "*hums softly* Mmmh. Push to main on a Friday and I will spit. Ptoo.";
            case "WOLF" -> "*tilts head back* Awoo! The pack is all here, and so is the green build.";
            case "LEMUR" -> "*curls tail into a question mark* Got a question? I've got rings of experience.";
            case "MOLE" -> "*pops out of a mound* Hi! Can't see a thing, but I can smell a bug three files deep.";
            case "DRAGON" -> "*puffs a tiny smoke ring* Rawr! I'm small, but I can still roast your legacy code.";
            case "BADGER" -> "*digs furiously* Don't mind me, just tunnelling to the root cause. It's always deeper than you think.";
            case "TIGER" -> "*pounces on the cursor* Grrr... rawr! Every bug in this file has earned its stripes.";
            case "GIRAFFE" -> "*peeks over your monitor* Hi from up here! I can see the whole call stack.";
            case "SKUNK" -> "*raises tail politely* Don't worry, I only spray code smells.";
            case "PEACOCK" -> "*fans out a hundred eyes* All eyes on your diff! Very pretty, but one of these spots is a bug.";
            case "GECKO" -> "*licks own eyeball* Sorry, had something in it. I'll stick around, walls are my thing.";
            case "GUINEA_PIG" -> "*wheek wheek!* Was that the fridge? No? Then I'll just popcorn over this green build.";
            case "SNAKE" -> "*flicks tongue* Sss! I tasted the air: smells like a missing semicolon.";
            case "ZEBRA" -> "*flicks big ears* Black on white or white on black? Either way, I'm a fan of dark mode.";
            case "RHINO" -> "*snorts and paws the ground* Point me at the blocker. Thick skin, tiny horn, zero hesitation.";
            case "CROCODILE" -> "*opens a mouth full of tiny teeth* Just sunbathing! I only snap at bugs.";
            case "SWAN" -> "*glides in* Serene on the surface, paddling like mad underneath. Just like this sprint.";
            case "RAVEN" -> "*tilts head* Caw! I found something shiny in your stack trace. Mine now.";
            case "MONKEY" -> "*hangs from the tab bar by its tail* Ooh-ooh! Toss me a banana and I'll monkey-patch that for you.";
            case "WOMBAT" -> "*backs into the burrow bum-first* Nothing gets past this rump. Not even a null pointer.";
            case "KIWI" -> "*probes your code with a long bill* Sniff sniff... No wings, no worries: I find bugs by smell.";
            default -> "Hello!";
        };
    }
}
