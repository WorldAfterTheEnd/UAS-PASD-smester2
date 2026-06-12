package UASPraktek16;

public class Film16 {
    String kodeFilm;
    String judul;
    String genre;
    double rating;

    public Film16(String kodeFilm, String judul, String genre, double rating){
        this.kodeFilm = kodeFilm;
        this.judul = judul;
        this.genre = genre;
        this.rating = rating;
    }

    public void tampilData(){
        System.out.println("Kode Film : " + kodeFilm + "| Judul : " + judul + "| Genre : " + genre + "| Rating : " + rating);
        
    }
}
