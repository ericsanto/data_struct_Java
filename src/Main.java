//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Tree tree = new Tree();


        tree.add(5);
        tree.add(6);
        tree.add(7);
        tree.add(4);
        tree.add(58);

        System.out.println(tree.getRoot());
        System.out.println(tree.getData());
        System.out.println(tree.isEmpty());
        System.out.println(tree.contains(6));
        Tree clone = tree.clone();
        System.out.println(clone.contains(6));

        System.out.print("o TAMANHO É: ");
        System.out.println(tree.getTamanho());

    }
}