package UASPraktek16;

public class BinarySearchTreeFilm16 {

    NodeFilm16 root;

    public BinarySearchTreeFilm16(){
        root = null;
    }


    boolean isEmpety(){
        return root == null;
    }

    void add(Film16 data){
        NodeFilm16 newNode = new NodeFilm16(data);
        if(isEmpety()){
            root = newNode;
        }else{
            NodeFilm16 current = root;
            NodeFilm16 parent = null;
            while(true){
                parent = current;
                if(newNode.data.kodeFilm.compareTo(current.data.kodeFilm) < 0){
                    current = current.left;
                    if(current == null){
                        parent.left = newNode;
                        return;
                    }
                }else{
                    current = current.right;
                    if(current == null){
                        parent.right = newNode;
                        return;
                    }
                }
            }
        }
    }

    boolean find(String kodeFilm){
        NodeFilm16 current = root;
        while (current != null) {
            if (current.data.kodeFilm.equals(kodeFilm)) {
                current.data.tampilData();
                return true;
            } else if (kodeFilm.compareTo(current.data.kodeFilm) < 0) {
                current = current.left;
            } else {
                current = current.right;
            }
        }
        System.out.println("Data tidak ditemukan");
        return false;
        
    }

    void traverseInOrder(NodeFilm16 node){
        if(node != null){
            traverseInOrder(node.left);
            node.data.tampilData();
            traverseInOrder(node.right);
        }
    }

    void traversePreOrder(NodeFilm16 node){
        if(node != null){
            node.data.tampilData();
            traversePreOrder(node.left);
            traversePreOrder(node.right);
        }
    }

    void traversePostOrder(NodeFilm16 node){
        if(node != null){
            traversePostOrder(node.left);
            traversePostOrder(node.right);
            node.data.tampilData();
        }
    }   

    int hitungJumlahFilm(NodeFilm16 node){
        if(node == null){
            return 0;
        }else{
            return 1 + hitungJumlahFilm(node.left) + hitungJumlahFilm(node.right);
        }
    }

    Film16 cariRatingTertinggi(NodeFilm16 node){
        //method ini untuk mencari rating tertinggi film
        if (node == null) {
            return null;
        }

        Film16 maxFilm = node.data;

        Film16 leftMax = cariRatingTertinggi(node.left);
        if (leftMax != null && leftMax.rating > maxFilm.rating) {
            maxFilm = leftMax;
        }

        Film16 rightMax = cariRatingTertinggi(node.right);
        if (rightMax != null && rightMax.rating > maxFilm.rating) {
            maxFilm = rightMax;
        }

        return maxFilm;
        
    }//method cariRatingTertinggi dilakukan secara rekursif

    

}
