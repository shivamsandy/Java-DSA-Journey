public class k_is_Binary_tree_heap {

    public static void main(String[] args) {


        System.out.println("\n \tTREE \n");

        Integer[] arr = { 97, 46, 37, 12, 3, 7, 31, 6, 9};

        node root = node.buildTree(arr);
        node.display(root);
        System.out.println("\n\t VISUAL");
        node.printTree(root);




















    }

}
