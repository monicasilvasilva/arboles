import java.util.Scanner;

//Nodo de un Árbol Binario de Búsqueda (ABB)
class Node {
    int key;
    Node left, right;

    public Node(int key) {
        this.key = key;
        this.left = null;
        this.right = null;
    }
}

//Árbol Binario de Búsqueda (ABB)
class BinarySearchTree {
    private Node root;

    public BinarySearchTree() {
        this.root = null;
    }

    /**
     * Inserta un número en el ABB.
     * @return true si se insertó; false si ya existía (duplicado).
     */
    public boolean insert(int key) {
        if (search(key)) {
            return false; // duplicado
        }
        root = insertRec(root, key);
        return true;
    }

    private Node insertRec(Node current, int key) {
        if (current == null) return new Node(key);

        if (key < current.key) {
            current.left = insertRec(current.left, key);
        } else if (key > current.key) {
            current.right = insertRec(current.right, key);
        }
        return current; // iguales (duplicados) no se insertan
    }

    /** Busca un número en el ABB. */
    public boolean search(int key) {
        return searchRec(root, key);
    }

    private boolean searchRec(Node current, int key) {
        if (current == null) return false;
        if (current.key == key) return true;
        return key < current.key
                ? searchRec(current.left, key)
                : searchRec(current.right, key);
    }

    /** Muestra el recorrido inorden (de menor a mayor). */
    public void inorder() {
        inorderRec(root);
        System.out.println();
    }

    private void inorderRec(Node current) {
        if (current == null) return;
        inorderRec(current.left);
        System.out.print(current.key + " ");
        inorderRec(current.right);
    }

    public boolean isEmpty() {
        return root == null;
    }
}

// Programa con menú en consola
public class Main {

    public static void main(String[] args) {
        BinarySearchTree tree = new BinarySearchTree();
        Scanner sc = new Scanner(System.in);

        while (true) {
            printMenu();
            int option = readInt(sc, "Elige una opción: ");

            switch (option) {
                case 1 -> { // Insertar
                    int value = readInt(sc, "Número a insertar: ");
                    boolean inserted = tree.insert(value);
                    if (inserted) {
                        System.out.println("Insertado: " + value);
                    } else {
                        System.out.println("El número " + value + " ya existe en el árbol (no se insertó).");
                    }
                    pause(sc);
                }
                case 2 -> { // Inorden
                    if (tree.isEmpty()) {
                        System.out.println("El árbol está vacío. Inserta números primero.");
                    } else {
                        System.out.print("Recorrido inorden: ");
                        tree.inorder(); // ya imprime salto de línea
                    }
                    pause(sc);
                }
                case 3 -> { // Buscar
                    int key = readInt(sc, "Número a buscar: ");
                    if (tree.search(key)) {
                        System.out.println("Número encontrado: " + key);
                    } else {
                        System.out.println("El número " + key + " no existe en el árbol.");
                    }
                    pause(sc);
                }
                case 4 -> { // Salir
                    System.out.println("¡Hasta luego!");
                    sc.close();
                    return;
                }
                default -> {
                    System.out.println("Opción inválida. Intenta de nuevo.");
                    pause(sc);
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== MENÚ: ÁRBOL BINARIO DE BÚSQUEDA ===");
        System.out.println("1. Insertar número");
        System.out.println("2. Mostrar recorrido inorden");
        System.out.println("3. Buscar número");
        System.out.println("4. Salir");
    }

    // Lee enteros de forma robusta (evita InputMismatchException)
    private static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingresa un número entero válido.");
            }
        }
    }

    private static void pause(Scanner sc) {
        System.out.println("\nPresiona Enter para continuar...");
        sc.nextLine();
    }
}
