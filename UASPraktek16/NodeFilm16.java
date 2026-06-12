package UASPraktek16;
public class NodeFilm16{
    Film16 data;
    NodeFilm16 right;
    NodeFilm16 left;

    public NodeFilm16(){
    }

    public NodeFilm16(Film16 data){
        this.data = data;
        this.right = null;
        this.left = null;
    }


}