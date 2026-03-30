package usc.edu.midtermproject;

public class EpisodeModel {
    private String episodeTitle, episodeDate;
    private int episodeImage;

    public EpisodeModel(String episodeTitle, String episodeDate, int episodeImage){
        this.episodeTitle = episodeTitle;
        this.episodeDate = episodeDate;
        this.episodeImage = episodeImage;
    }

    //getters
    public String getEpisodeTitle() {return episodeTitle;}
    public String getEpisodeDate() {return episodeDate;}
    public int getEpisodeImage() {return episodeImage;}

    //setters
    public void setEpisodeTitle(String episodeTitle) {this.episodeTitle = episodeTitle;}
    public void setEpisodeDate(String episodeDate) {this.episodeDate = episodeDate;}

    public void setEpisodeImage(int episodeImage) {this.episodeImage = episodeImage;}
}
