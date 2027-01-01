import java.util.ArrayList;

public class MusicLibrary {
    private ArrayList<Playlist> playlists;
    private ArrayList<Song> songs;

    public MusicLibrary(){
        this.playlists = new ArrayList<>();
        this.songs = new ArrayList<>();
    }

    // Adding the song OBJECT, not the title
    public void addSong(Song song){
        if(songs.contains(song)){
            System.out.println("This library already contains the song: " + song.getTitle());
        }
        else{
            songs.add(song);
        }
    }

    public void removeSong(Song song){
        songs.remove(song);
        for(int counter = 0; counter < playlists.size(); counter++){
            playlists.get(counter).removeSong(song);
        }
    }

    public void addPlaylist(Playlist playlist){
        if(playlists.contains(playlist)){
            System.out.println("This library already contains this playlist: " + playlist.getName());
        }
        else{
            playlists.add(playlist);
        }
    }

    public void removePlaylist(Playlist playlist){
        playlists.remove(playlist);
    }

    public void displayPlaylists(){
        if(playlists.isEmpty()){
            System.out.println("There are no playlists within the library");
        }
        for(int counter = 0; counter < playlists.size(); counter++){
            System.out.println(playlists.get(counter).getName() + " (" + playlists.get(counter).getSongCount()
                               + " songs)");
        }
    }

    public void displaySongs(){
        if(songs.isEmpty()){
            System.out.println("There are no songs in this library.");
        }
        for(int counter = 0; counter < songs.size(); counter++){
            System.out.println(songs.get(counter));
        }
    }
}
// Testing