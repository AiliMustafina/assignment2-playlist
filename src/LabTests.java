public class LabTests {
        private static int passed = 0;
        private static int failed = 0;

        private static void check(String name, boolean condition) {
            if (condition) {
                System.out.println("[PASS] " + name);
                passed++;
            } else {
                System.out.println("[FAIL] " + name);
                failed++;
            }
        }

        public static void main(String[] args) {
            Artist billie = new Artist("Billie Eilish", "alt-pop", 2015);
            Artist nbhd = new Artist("The Neighbourhood", "indie rock", 2011);

            Song s1 = new Song("No Time To Die", billie, 242);
            Song s2 = new Song("Softcore", nbhd, 251);
            Song s3 = new Song("Billie Bossa Nova", billie, 196);

            // --- 3 NORMAL ---
            check("Normal 1: Artist isActiveIn", billie.isActiveIn(2020));
            s1.play();
            check("Normal 2: Song like after play", s1.like() && s1.getLikes() == 1);
            Playlist p = new Playlist("Test", 5);
            p.add(s1);
            p.add(s2);
            check("Normal 3: Playlist add & count", p.getCount() == 2);

            // --- 3 BOUNDARY ---
            Artist minYear = new Artist("Old Band", "rock", 1900);
            check("Boundary 1: debutYear 1900 valid", minYear.getDebutYear() == 1900);
            Playlist minCap = new Playlist("Tiny", 0);
            check("Boundary 2: capacity < 1 becomes 1", minCap.getCapacity() == 1);
            check("Boundary 3: moveUp(0) returns false", !p.moveUp(0));

            // --- 3 INVALID ---
            Artist badArtist = new Artist(null, "", 1800);
            check("Invalid 1: Artist defaults", badArtist.getName().equals("Unknown artist") && badArtist.getDebutYear() == 0);
            Song badSong = new Song("  ", null, 5000);
            check("Invalid 2: Song invalid duration", badSong.duration().equals("-:--"));
            check("Invalid 3: Cannot add duplicate song", !p.add(s1));

            // --- 1 COPY CHECK ---
            Song[] copy = p.getSongs();
            copy[0] = s3;
            check("Copy check: modifying getSongs() does not affect playlist", p.get(0) == s1);

            System.out.println("--------------------------------");
            System.out.println("Passed: " + passed + ", Failed: " + failed);
        }
    }

