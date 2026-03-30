package usc.edu.midtermproject;

public class mangaModel {

    private String mangaName, mangaDescription, mangaAuthor, mangaGenre;
    private int mangaImage;

    public mangaModel(String mangaName, String mangaDescription, String mangaAuthor, String mangaGenre, int mangaImage) {
        this.mangaName = mangaName;
        this.mangaDescription = mangaDescription;
        this.mangaAuthor = mangaAuthor;
        this.mangaImage = mangaImage;
        this.mangaGenre = mangaGenre;
    }
    public String getMangaName() {return mangaName; }
    public void setMangaName(String mangaName) {this.mangaName = mangaName;}

    public String getMangaDescription() {return mangaDescription;}
    public void setMangaDescription(String mangaDescription) {this.mangaDescription = mangaDescription;}

    public String getMangaAuthor() {return mangaAuthor;}
    public void setMangaAuthor(String mangaAuthor) {this.mangaAuthor = mangaAuthor;}
    public int getMangaImage() {return mangaImage;}
    public void setMangaImage(int mangaImage) { this.mangaImage = mangaImage; }

    public String getMangaGenre() {return mangaGenre;}

    public void setMangaGenre(String mangaGenre) {this.mangaGenre = mangaGenre;}
}
