public class Trie {
    private final Node root;

    public Trie() {
        root = new Node();
    }

    public void insert(String word) {
        Node cur = root;
        for (char ch : word.toCharArray()) {
            Node next = cur.children.get(ch);
            if (next == null) {
                next = new Node();
                cur.children.put(ch, next);
            }
            cur = next;
        }
        cur.isEnd = true;
    }

    public boolean contains(String word) {
        Node node = findNode(word);
        return node != null && node.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findNode(prefix) != null;
    }

    private Node findNode(String s) {
        Node cur = root;
        for (char ch : s.toCharArray()) {
            cur = cur.children.get(ch);
            if (cur == null) return null;
        }
        return cur;
    }

    public String[] getByPrefix(String prefix) {
        Node node = findNode(prefix);
        if (node == null) return new String[0];

        StringBuilder[] results = new StringBuilder[512];
        int count = collectWords(node, new StringBuilder(prefix), results, 0);
        String[] arr = new String[count];
        for (int i = 0; i < count; i++) {
            arr[i] = results[i].toString();
        }
        return arr;
    }

    private int collectWords(Node node, StringBuilder current, StringBuilder[] result, int index) {
        if (node.isEnd) {
            result[index++] = new StringBuilder(current);
        }
        Object[] keys = node.children.keySet();
        for (Object obj : keys) {
            char ch = (Character) obj;
            Node child = node.children.get(ch);
            current.append(ch);
            index = collectWords(child, current, result, index);
            current.setLength(current.length() - 1);
        }
        return index;
    }

    public void printTree() {
        System.out.println("ROOT");
        printNode(root, "", "");
    }

    private void printNode(Node node, String indent, String currentWord) {
        if (node.children.isEmpty()) return;

        Object[] rawKeys = node.children.keySet();
        char[] keys = new char[rawKeys.length];
        Node[] children = new Node[rawKeys.length];
        for (int i = 0; i < rawKeys.length; i++) {
            keys[i] = (Character) rawKeys[i];
            children[i] = node.children.get(keys[i]);
        }
        bubbleSort(keys, children);

        for (int i = 0; i < keys.length; i++) {
            char ch = keys[i];
            Node child = children[i];
            String newWord = currentWord + ch;

            boolean isLast = (i == keys.length - 1);
            String ptr = isLast ? "└── " : "├── ";

            if (child.isEnd) {
                System.out.println(indent + ptr + ch + "  ->  " + newWord);
            } else {
                System.out.println(indent + ptr + ch);
            }

            String nextIndent = indent + (isLast ? "    " : "│   ");
            printNode(child, nextIndent, newWord);
        }
    }

    // bubble sort for keys
    private void bubbleSort(char[] keys, Node[] values) {
        for (int i = 0; i < keys.length - 1; i++) {
            for (int j = 0; j < keys.length - i - 1; j++) {
                if (keys[j] > keys[j + 1]) {
                    char tempKey = keys[j];
                    Node tempVal = values[j];
                    keys[j] = keys[j + 1];
                    values[j] = values[j + 1];
                    keys[j + 1] = tempKey;
                    values[j + 1] = tempVal;
                }
            }
        }
    }

    private static class Node {
        HashMap<Character, Node> children = new HashMap<>();
        boolean isEnd = false;
    }
}