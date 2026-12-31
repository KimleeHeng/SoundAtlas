import java.util.ArrayList;
public class Playlist {

    // Name of playlist
    private String name;
    // Arraylist to hold songs objects in playlist
    // "songs" is the name of the arraylist
    private ArrayList<Song> songs;

    public Playlist(String name){
        this.name = name;
        this.songs = new ArrayList<>();
    }

    // Getter and setter methods for name attribute of playlist object
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

    // Method to add songs to playlist
    public void addSong(Song song){
        if(songs.contains(song)){
            System.out.println("This playlist already contains " + song.getTitle());
        }
        else{
            songs.add(song);
        }
    }

    public void removeSong(Song song){
        songs.remove(song);
    }

    // returns how many song objects within arraylist: songs
    public int getSongCount(){
        return songs.size();
    }

    public void displaySongs(){
        // if statement will execute if no song objects are present within the songs arraylist (playlist)
        if(songs.isEmpty()){
            System.out.println("There are no songs within this playlist.");
        }
        for(int counter = 0; counter < songs.size(); counter++){
            Song currentSong;
            currentSong = songs.get(counter);
            // Utilizes the toString method within Song
            System.out.println(currentSong);
        }
    }

    public String getTotalDuration(){
        int total = 0;
        for(int counter = 0; counter < songs.size(); counter++){
            total += songs.get(counter).getDurationInSeconds();
        }
        int minuteDisplay = total/60;
        int secondDisplay = total%60;
        if(secondDisplay < 10){
            return "Total Duration: " + minuteDisplay + ":0" + secondDisplay;
        }
        return "Total Duration: " + minuteDisplay + ":" + secondDisplay;
    }
}
