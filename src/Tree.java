import java.awt.image.WritableRenderedImage;

public class Tree {

    private Node root;

    public void add(Integer data) {

        Node tempNode = new Node(data, null, null);

        if (this.root == null) {
            this.root = tempNode;
            return;
        }

        Node current;
        current = this.root;

        Node parent;
        while (true) {

            parent = current;


            if (data < parent.getData()) {
                current = current.getLeft();

                if (current == null) {

                    parent.setLeft(tempNode);

                    return;
                }
            } else  {

                current = current.getRight();

                if (current == null){
                    parent.setRight(tempNode);

                    return;
                }
            }
        }
    }

    public boolean isEmpty() {
        if (this.root == null) {
            return true;
        }

        return false;

    }

    public boolean contains(Comparable data) {
        Node current = this.root;

        while (current != null) {


            if (data.compareTo(current.getData()) < 0 ) {
                current = current.getLeft();
            }

            if (data.compareTo(current.getData()) == 0) {
                return true;
            }

            if (data.compareTo(current.getData()) > 0) {
                current = current.getRight();
            }
        }

        return false;

    }

    private Node cloneNo(Node node) {
        if (node == null) {
            return null;
        }

        //6
        Node newNode = new Node(node.getData());

        //a esquerda do novo no recebe a esquerda do no passado como parametro
        newNode.setLeft(cloneNo(node.getLeft()));
        newNode.setRight(cloneNo(node.getRight()));
        return newNode;
    }

    public Tree clone() {
        Tree tree = new Tree();
        tree.root = tree.cloneNo(this.root);
        return tree;

    }

    public Integer getRoot() {
        return root.getData();
    }


    public Integer getData() {
        return root.getRight().getData();
    }

    private Integer tamanho(Node node) {

        if (node == null) {
            return 0;
        }

        return 1 + (tamanho(node.getLeft()) + tamanho(node.getRight()));
    }

    public Integer getTamanho() {
        return tamanho(this.root);
    }

}
