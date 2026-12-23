//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Artist billie = new Artist("Billie Eilish", "alt-pop", 2015);
        Artist nbhd = new Artist("The Neighbourhood", "indie rock", 2011);
        Artist invalidArtist = new Artist("   ", null, 2050);
        Song s1 = new Song ("L'AMOUR DE MA VIE", billie, 333);
        Song s2 = new Song ("THE DINER", billie, 186);
        Song s3 = new Song ("Aili", billie,210);
        Song s4 = new Song ("Afraid", nbhd, 260);
        Song s5 = new Song ("A little death", nbhd, 153);
        Song invalidSong = new Song("", null, -50);
        System.out.println("invalid objects");
        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song: " + invalidSong);
        System.out.println();
        Playlist p1 = new Playlist("Late Night Drive", 10);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        Playlist p2 = new Playlist("Favorites", 10);
        p2.add(s1);
        p2.add(s4);
        p2.add(s5);

        // Запускаем playAll() 3 раза
        p1.playAll();
        p1.playAll();
        p2.playAll();

        // Ставим лайки
        s1.like();
        s1.like();
        s4.like();

        System.out.println("Playlist 1 Report ");
        p1.printReport();
        System.out.println();

        System.out.println("Playlist 2 Report ");
        p2.printReport();
        System.out.println();

        // Доказываем, что у общей песни одинаковое число прослушиваний
        System.out.println("=== Shared Song Proof ===");
        System.out.println("Plays in p1: " + p1.get(0).getPlays());
        System.out.println("Plays in p2: " + p2.get(0).getPlays());
        System.out.println("Same object? " + (p1.get(0) == p2.get(0)));
        System.out.println();

        // moveUp, remove и mostPlayed
        System.out.println("Playlist Operations");
        p1.moveUp(2);
        System.out.println("After moveUp(2):");
        p1.printReport();

        Song removed = p1.remove(1);
        System.out.println("Removed: " + removed.getTitle());
        System.out.println("Most played in p1: " + p1.mostPlayed());
        System.out.println();

        // Доказываем, что getSongs() возвращает копию массива
        System.out.println("getSongs() Copy Proof ");
        Song[] copy = p2.getSongs();
        copy[0] = null;
        System.out.println("copy[0] is null: " + (copy[0] == null));
        System.out.println("p2.get(0) is still safe: " + p2.get(0).getTitle());
    }
    }