public class Client {
    public static void main(String[] args){
        System.out.println("Welcome to SoundAtlas!");

        MusicLibrary library = new MusicLibrary();

        Song song1 = new Song("Sycamore Tree", "RnB", "Khamari", 215);
        Song song2 = new Song("Hong Kong", "RnB", "The Weeknd", 223);
        Song song3 = new Song("Where You Are", "House", "John Summit", 236);
        Song song4 = new Song("NUEVAYoL", "Latin", "Bad Bunny", 205);

//        // TESTING: Prints out the attributes for Song1
//        System.out.println("\n" + song1.getTitle());
//        System.out.println(song1.getGenre());
//        System.out.println(song1.getArtist() + "\n");


        // Making a new playlist object
        Playlist kimboPlaylist = new Playlist("Kimlee's Playlist");

        // Making another new playlist object with no song objects within
        Playlist testingPlaylist = new Playlist("Testing Playlist");

        // Adding playlists to the library (The Arraylist)
        library.addPlaylist(kimboPlaylist);
        library.addPlaylist(testingPlaylist);

        // displaySong method testing on a playlist object that contains no song objects within the arraylist (playlist)
        testingPlaylist.displaySongs();
        System.out.println();

        // Adding the three songs to the library
        library.addSong(song1);
        library.addSong(song2);
        library.addSong(song3);

        // Adding the three songs to the kimbo playlist
        kimboPlaylist.addSong(song1);
        kimboPlaylist.addSong(song2);
        kimboPlaylist.addSong(song3);

        // Adding song2 to the testing playlist
        testingPlaylist.addSong(song2);

        // Display the songs from both kimbo and testing playlist
        System.out.println("Kimbo Playlist");
        kimboPlaylist.displaySongs();
        System.out.println();

        System.out.println("Testing Playlist");
        testingPlaylist.displaySongs();
        System.out.println();

        // Testing the removeSong method from library class
        // displaying the songs within the kimbo and testing playlist

        System.out.println("Library");
        library.displaySongs();
        System.out.println();
        System.out.println();


        library.removeSong(song2);
        kimboPlaylist.displaySongs();
        System.out.println();

        testingPlaylist.displaySongs();
        System.out.println();

        System.out.println("Library");
        library.displaySongs();

        System.out.println(song2.getTitle());
        System.out.println();

        library.addSong(song4);

        library.displayPlaylists();
        library.removePlaylist(testingPlaylist);
        library.displayPlaylists();
        library.displaySongs();

        kimboPlaylist.addSong(song1);
        library.addSong(song1);
        library.addPlaylist(kimboPlaylist);
    }
}
