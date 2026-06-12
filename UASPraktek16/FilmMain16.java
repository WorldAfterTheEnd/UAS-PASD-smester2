package UASPraktek16;

public class FilmMain16 {
    public static void main (String[] args){
        int jumlahFilm;

        BinarySearchTreeFilm16 bst = new BinarySearchTreeFilm16();

        bst.add(new Film16("FL105", "Interstellar", "Sci-Fi", 8.6));
        bst.add(new Film16("FL102", "Coco", "Animation", 8.4));
        bst.add(new Film16("FL108", "Inception", "Sci-Fi", 8.8));
        bst.add(new Film16("FL101", "Up", "Animation", 8.3));
        bst.add(new Film16("FL104", "Parasite", "Thriller", 8.5));
        bst.add(new Film16("FL107", "Sprited Away", "Fantasy", 8.6));

        //1. Tampilkan seluruh data film menggunakan in-order traversal.
        System.out.println("=====In-Order Traversal=====");
        bst.traverseInOrder(bst.root);
        System.out.println();

        //2. Tampilkan seluruh data film menggunakan pre-order traversal.
        System.out.println("=====Pre-Order Traversal=====");
        bst.traversePreOrder(bst.root);
        System.out.println();

        //3. Tampilkan hasil pencarian kode film FL104.
        System.out.println("=====Hasil Pencarian Kode Film FL104=====");
        bst.find("FL104");
        System.out.println();


        //4. Tampilkan hasil pencarian kode film FL110.
        System.out.println("=====Hasil Pencarian Kode Film FL110=====");
        bst.find("FL110");
        System.out.println();


        //5. Tampilkan jumlah seluruh film dalam tree.
        System.out.println("=====Jumlah Film dalam Tree=====");
        jumlahFilm = bst.hitungJumlahFilm(bst.root);
        System.out.println("Jumlah Film: " + jumlahFilm);
        System.out.println();


        //6. Tampilkan data film dengan rating tertinggi.
        System.out.println("=====Data Film dengan Rating Tertinggi=====");
        Film16 ratingTertinggi = bst.cariRatingTertinggi(bst.root);
        if(ratingTertinggi != null){
            ratingTertinggi.tampilData();
        }else{
            System.out.println("Tidak ada film dalam tree");
        }
    }
}
