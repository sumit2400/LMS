import java.util.*;
import java.io.*;
import java.text.SimpleDateFormat;

class Student {
    String name;
    int id_no;
    String stream;
    String book1, book2;
    int issuedCount = 0;

    Student(String name, int id_no, String stream) {
        this.name = name;
        this.id_no = id_no;
        this.stream = stream;
    }
}

/* ------------------------ BINARY SEARCH TREE ------------------------ */

class BookTree {

    class Node {
        String key;
        Node left, right;

        Node(String key) {
            this.key = key;
        }
    }

    Node root;

    BookTree() {
        root = null;
    }

    void insert(String key) {
        root = insertRec(root, key);
    }

    Node insertRec(Node root, String key) {
        if (root == null) return new Node(key);

        if (key.compareToIgnoreCase(root.key) < 0)
            root.left = insertRec(root.left, key);
        else if (key.compareToIgnoreCase(root.key) > 0)
            root.right = insertRec(root.right, key);

        return root;
    }

    boolean contains(String key) {
        return search(root, key);
    }

    boolean search(Node root, String key) {
        if (root == null) return false;
        if (key.equalsIgnoreCase(root.key)) return true;

        return key.compareToIgnoreCase(root.key) < 0
                ? search(root.left, key)
                : search(root.right, key);
    }

    void delete(String key) {
        root = deleteRec(root, key);
    }

    Node deleteRec(Node root, String key) {
        if (root == null) return null;

        if (key.compareToIgnoreCase(root.key) < 0)
            root.left = deleteRec(root.left, key);
        else if (key.compareToIgnoreCase(root.key) > 0)
            root.right = deleteRec(root.right, key);
        else {
            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            root.key = minValue(root.right);
            root.right = deleteRec(root.right, root.key);
        }
        return root;
    }

    String minValue(Node root) {
        while (root.left != null) root = root.left;
        return root.key;
    }

    void printInorder() {
        inorder(root);
    }

    void inorder(Node root) {
        if (root == null) return;
        inorder(root.left);
        System.out.println(root.key);
        inorder(root.right);
    }

    void printTree() {
        printTree(root, 0);
    }

    void printTree(Node root, int space) {
        if (root == null) return;
        space += 5;
        printTree(root.right, space);
        System.out.println(" ".repeat(space) + root.key);
        printTree(root.left, space);
    }
}

/* ------------------------ MAIN SYSTEM ------------------------ */

public class library_management {

    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) throws Exception {

        BookTree tree = new BookTree();
        HashMap<String, Integer> indexMap = new HashMap<>();

        /* QUANTITY ARRAYS */
        int[][] quantity = new int[500][2];  
        // [i][0] = total
        // [i][1] = available

        /* LOAD BOOK NAMES */
        BufferedReader b1 = new BufferedReader(new FileReader("x.txt"));
        BufferedReader b2 = new BufferedReader(new FileReader("y.txt"));
        BufferedReader b3 = new BufferedReader(new FileReader("z.txt"));

        String line;
        int bookIndex = 0;

        while ((line = b1.readLine()) != null) {
            tree.insert(line);
            indexMap.put(line, bookIndex);

            int total = Integer.parseInt(b2.readLine());
            int available = Integer.parseInt(b3.readLine());

            quantity[bookIndex][0] = total;
            quantity[bookIndex][1] = available;

            bookIndex++;
        }

        b1.close();
        b2.close();
        b3.close();

        /* Students */
        Student[] students = {
                new Student("Rajvi", 1741078, "B.Tech-ICT"),
                new Student("Krushna", 1741086, "B.Tech-ICT"),
                new Student("Kalagee", 1741052, "B.Tech-ICT")
        };

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");

        boolean exit = false;

        while (!exit) {

            System.out.println("\n=============================");
            System.out.println("1. Librarian Login");
            System.out.println("2. User Login");
            System.out.println("3. Exit");
            System.out.println("=============================");
            System.out.print("Enter choice: ");
            int ch = input.nextInt();

            switch (ch) {

                /* ---------------- LIBRARIAN ---------------- */
                case 1:
                    System.out.print("User ID: ");
                    String uid = input.next();

                    System.out.print("Password: ");
                    String pwd = input.next();

                    if (!uid.equals("dsa@1") || !pwd.equals("abc123")) {
                        System.out.println("Invalid credentials.");
                        break;
                    }

                    librarianMenu(tree, indexMap, quantity, sdf, bookIndex);
                    break;

                /* ---------------- USER ---------------- */
                case 2:
                    userMenu(tree, indexMap, quantity, students, sdf);
                    break;

                case 3:
                    exit = true;
                    break;
            }
        }

        System.out.println("System closed.");
    }

    /* ---------------- LIBRARIAN MENU ---------------- */

    static void librarianMenu(BookTree tree, HashMap<String, Integer> map,
                              int[][] qty, SimpleDateFormat sdf, int index) throws Exception {

        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- Librarian Menu ---");
            System.out.println("1. Add Book");
            System.out.println("2. Delete Book");
            System.out.println("3. Update Quantity");
            System.out.println("4. Print All Books");
            System.out.println("5. Inorder Print");
            System.out.println("6. Print Tree");
            System.out.println("7. Exit");

            System.out.print("Choice: ");
            int c = input.nextInt();

            switch (c) {

                case 1:
                    System.out.print("Book Name: ");
                    String name = input.next();

                    if (tree.contains(name)) {
                        System.out.println("Already exists.");
                        break;
                    }

                    System.out.print("Quantity: ");
                    int q = input.nextInt();

                    tree.insert(name);
                    map.put(name, index);
                    qty[index][0] = q;
                    qty[index][1] = q;
                    index++;

                    System.out.println("Book added.");
                    break;

                case 2:
                    System.out.print("Enter book name to delete: ");
                    String del = input.next();

                    if (!tree.contains(del)) {
                        System.out.println("Not found.");
                        break;
                    }

                    tree.delete(del);
                    map.remove(del);
                    System.out.println("Deleted.");
                    break;

                case 3:
                    System.out.print("Book name: ");
                    String nm = input.next();

                    if (!tree.contains(nm)) {
                        System.out.println("Not found.");
                        break;
                    }

                    int idx = map.get(nm);

                    System.out.print("Add quantity: ");
                    int add = input.nextInt();
                    qty[idx][0] += add;
                    qty[idx][1] += add;

                    System.out.println("Updated.");
                    break;

                case 4:
                    for (String key : map.keySet()) {
                        int i = map.get(key);
                        System.out.println("\nBook: " + key);
                        System.out.println("Total: " + qty[i][0]);
                        System.out.println("Available: " + qty[i][1]);
                    }
                    break;

                case 5:
                    tree.printInorder();
                    break;

                case 6:
                    tree.printTree();
                    break;

                case 7:
                    exit = true;
                    break;
            }
        }
    }

    /* ---------------- USER MENU ---------------- */

    static void userMenu(BookTree tree, HashMap<String, Integer> map,
                         int[][] qty, Student[] arr, SimpleDateFormat sdf) throws Exception {

        boolean exit = false;

        FileWriter log = new FileWriter("append.txt", true);
        BufferedWriter bw = new BufferedWriter(log);

        while (!exit) {

            System.out.println("\n--- User Menu ---");
            System.out.println("1. Issue Book");
            System.out.println("2. Return Book");
            System.out.println("3. Exit");

            System.out.print("Choice: ");
            int c = input.nextInt();

            switch (c) {

                /* ISSUE */
                case 1:

                    System.out.print("Student ID: ");
                    int id = input.nextInt();

                    Student st = getStudent(arr, id);
                    if (st == null) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    if (st.issuedCount == 2) {
                        System.out.println("Cannot issue more than 2 books.");
                        break;
                    }

                    System.out.print("Book name: ");
                    String book = input.next();

                    if (!tree.contains(book)) {
                        System.out.println("Book not found.");
                        break;
                    }

                    int idx = map.get(book);

                    if (qty[idx][1] == 0) {
                        System.out.println("Not available.");
                        break;
                    }

                    if (st.book1 == null) st.book1 = book;
                    else st.book2 = book;

                    st.issuedCount++;
                    qty[idx][1]--;

                    Date now = new Date();
                    Calendar cal = Calendar.getInstance();
                    cal.add(Calendar.SECOND, 5);
                    Date due = cal.getTime();

                    bw.write("\nStudent: " + st.name);
                    bw.write("\nID: " + st.id_no);
                    bw.write("\nBook: " + book);
                    bw.write("\nIssued: " + sdf.format(now));
                    bw.write("\nDue: " + sdf.format(due));
                    bw.write("\n-----------------------");

                    System.out.println("Issued successfully.");
                    break;

                /* RETURN */
                case 2:

                    System.out.print("Student ID: ");
                    int rid = input.nextInt();

                    Student s = getStudent(arr, rid);
                    if (s == null) {
                        System.out.println("Invalid ID.");
                        break;
                    }

                    System.out.print("Book name: ");
                    String rbook = input.next();

                    if (!rbook.equalsIgnoreCase(s.book1) && !rbook.equalsIgnoreCase(s.book2)) {
                        System.out.println("This student didn't issue this book.");
                        break;
                    }

                    if (s.book1 != null && s.book1.equalsIgnoreCase(rbook))
                        s.book1 = null;
                    else
                        s.book2 = null;

                    int idxx = map.get(rbook);
                    qty[idxx][1]++;

                    s.issuedCount--;

                    System.out.println("Returned successfully.");
                    break;

                case 3:
                    exit = true;
                    break;
            }
        }

        bw.close();
    }

    static Student getStudent(Student[] arr, int id) {
        for (Student s : arr)
            if (s.id_no == id)
                return s;
        return null;
    }
}
