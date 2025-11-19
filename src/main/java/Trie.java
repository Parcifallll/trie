import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import HashMap;
public class Trie {
    private Node root;

    public Trie() {
        root = new Node();  // root is empty
    }

    public void insert(String word) {
        Node cur = root;
        for (char ch : word.toCharArray()) {
            if (cur.children.containsKey(ch)) {
                cur = cur.children.get(ch);   // get existing child
            } else { // if cur Node has no child -> create new Node
                Node newNode = new Node();
                cur.children.put(ch, newNode);
                cur = newNode;
            }
        }
        cur.isEnd = true; // end of the word
    }

    public boolean contains(String word) {
        Node cur = root;
        for (char ch : word.toCharArray()) {
            cur = cur.children.get(ch); // get characters from cur child
            if (cur == null) {
                return false;  // no path -> word not exist
            }
        }
        return cur.isEnd; // reached the end -> word exists (true)
    }

    public boolean startsWith(String prefix) {
        Node cur = root;
        for (char ch : prefix.toCharArray()) {
            cur = cur.children.get(ch);
            if (cur == null) {
                return false;  // no path -> prefix not exist
            }
        }
        return true;  // reached the end -> prefix exists (true)
    }

    // get all words by prefix
    public List<String> getByPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        Node prefixNode = root;

        for (char ch : prefix.toCharArray()) {
            prefixNode = prefixNode.children.get(ch);
            if (prefixNode == null) {
                return result;  // prefix not found
            }
        }

        collectWords(prefixNode, prefix, result);
        return result;
    }

    // recursively collect all words with the same prefix
    public void collectWords(Node node, String currentWord, List<String> result) {
        if (node.isEnd) {
            result.add(currentWord);
        }
        for (Map.Entry<Character, Node> entry : node.children.entrySet()) {
            char ch = entry.getKey();
            Node child = entry.getValue();
            collectWords(child, currentWord + ch, result);  // run recursion for each child
        }
    }

    public void printTree() {
        System.out.println("ROOT");
        printNode(root, "", "");
    }

    private void printNode(Node node, String indent, String curWord) {
        List<Character> sortedKeys = new ArrayList<>(node.children.keySet());
        Collections.sort(sortedKeys);

        for (int i = 0; i < sortedKeys.size(); i++) {
            char ch = sortedKeys.get(i);
            Node child = node.children.get(ch);
            String newWord = curWord + ch;

            boolean isLast = (i == sortedKeys.size() - 1);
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

    static class Node {
        private Map<Character, Node> children = new HashMap<>();
        boolean isEnd = false; // check if Node is the end of the word
    }
}