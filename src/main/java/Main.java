import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Trie trie = new Trie();

        trie.insert("qwerty");
        trie.insert("qwerty qwerty");
        trie.insert("asdf");
        trie.insert("кириллица+символы_1");
        trie.printTree();
    }
}