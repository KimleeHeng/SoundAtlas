public class Song {
    private String title;
    private String genre;
    private String artist;
    private int durationInSeconds;
    private int uniqueID;


    public Song(String title, String genre, String artist, int durationInSeconds){
        this.title = title;
        this.genre = genre;
        this.artist = artist;
        this.durationInSeconds = durationInSeconds;
    }

    // Getter and setter methods for the durationInSeconds attribute
    public int getDurationInSeconds(){
        return durationInSeconds;
    }
    public void setDurationInSeconds(int durationInSeconds){
        this.durationInSeconds = durationInSeconds;
    }

    // Method to convert the seconds in duration into minute and second format when displaying duration
    public String getFormattedDuration(){
        int minuteDisplay = durationInSeconds/60;
        int secondDisplay = durationInSeconds%60;
        if(secondDisplay < 10){
            return minuteDisplay + ":0" + secondDisplay;
        }
        return minuteDisplay + ":" + secondDisplay;
    }


    // Getter and setter methods for title attribute
    public String getTitle(){
        return title;
    }
    public void setTitle(String title){
        this.title = title;
    }

    // Getter and setter methods for genre attribute
    public String getGenre(){
        return genre;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }

    // Getter and setter methods for artist attribute
    public String getArtist(){
        return artist;
    }
    public void setArtist(String artist){
        this.artist = artist;
    }

    @Override
    public String toString(){
        return getArtist() + "\t" + getTitle() + "\t" + getFormattedDuration();
    }
}
