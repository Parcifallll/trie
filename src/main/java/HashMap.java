import java.util.Objects;

// realisation of HashMap + some basic methods
public class HashMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final double DEFAULT_LOADFACTOR = 0.75;

    private final double loadFactor;
    private final int initialCapacity;
    private Node<K, V>[] table;
    private int size = 0;

    public HashMap() {
        this(DEFAULT_CAPACITY, DEFAULT_LOADFACTOR);
    }

    @SuppressWarnings("unchecked") // for generics-array compilation error
    public HashMap(int initialCapacity, double loadFactor) {
        if (initialCapacity <= 0 || loadFactor <= 0 || loadFactor >= 1) {
            throw new IllegalArgumentException("Illegal arguments");
        }
        this.initialCapacity = initialCapacity;
        this.loadFactor = loadFactor;
        this.table = new Node[initialCapacity];
    }

    private static class Node<K, V> {
        final K key;
        final int hash; // key hash
        V value;
        Node<K, V> next;

        Node(int hash, K key, V value, Node<K, V> next) {
            this.hash = hash;
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private int hash(Object key) {
        int h = Objects.hashCode(key);
        return h ^ (h >>> 16); // for dispersion of lower-bytes in small numbers
    }

    private int index(int hash) {
        return hash & (table.length - 1);
    }

    private boolean equals(Object a, Object b) {
        return Objects.equals(a, b);
    }

    public V get(Object key) {
        int hash = hash(key);
        int i = index(hash);
        for (Node<K, V> node = table[i]; node != null; node = node.next) { // only non-null nodes in bucket
            if (node.hash == hash && equals(key, node.key)) {
                return node.value;
            }
        }
        return null;
    }

    public V put(K key, V value) {
        int hash = hash(key);
        int i = index(hash);

        for (Node<K, V> node = table[i]; node != null; node = node.next) {
            if (node.hash == hash && equals(key, node.key)) {
                V old = node.value;
                node.value = value;
                return old;
            }
        }
        addEntry(hash, key, value, i);
        return null;
    }

    public V remove(Object key) {
        int hash = hash(key);
        int i = index(hash);
        Node<K, V> prev = null;
        Node<K, V> node = table[i];

        while (node != null) {
            Node<K, V> next = node.next;
            if (node.hash == hash && equals(key, node.key)) {
                size--;
                if (prev == null) {
                    table[i] = next;
                } else {
                    prev.next = next;
                }
                return node.value;
            }
            prev = node;
            node = next;
        }
        return null;
    }

    public boolean containsKey(Object key) {
        return get(key) != null;
    }

    public int size() {
        return size;
    }
    public boolean isEmpty() {
        return size == 0;
    }

    @SuppressWarnings("unchecked")
    public void clear() {
        table = new Node[initialCapacity];
        size = 0;
    }

    public Object[] keySet() {
        Object[] keys = new Object[size];
        int idx = 0;
        for (int i = 0; i < table.length; i++) {
            for (Node<K, V> node = table[i]; node != null; node = node.next) {
                keys[idx++] = node.key;
            }
        }
        return keys;
    }

    public Object[] values() {
        Object[] vals = new Object[size];
        int idx = 0;
        for (int i = 0; i < table.length; i++) {
            for (Node<K, V> node = table[i]; node != null; node = node.next) {
                vals[idx++] = node.value;
            }
        }
        return vals;
    }

    @SuppressWarnings("unchecked")
    public Node<K, V>[] entrySet() {
        Node<K, V>[] entries = new Node[size];
        int idx = 0;
        for (int i = 0; i < table.length; i++) {
            for (Node<K, V> node = table[i]; node != null; node = node.next) {
                entries[idx++] = node;
            }
        }
        return entries;
    }

    private void addEntry(int hash, K key, V value, int bucket) {
        if (size >= (int) (table.length * loadFactor)) {
            resize();
        }
        table[bucket] = new Node<>(hash, key, value, table[bucket]);
        size++;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        int newCapacity = table.length * 2;
        Node<K, V>[] newTable = new Node[newCapacity];

        for (int i = 0; i < table.length; i++) {
            Node<K, V> node = table[i];
            while (node != null) {
                Node<K, V> next = node.next;
                int newIndex = node.hash & (newCapacity - 1);
                node.next = newTable[newIndex];
                newTable[newIndex] = node;
                node = next;
            }
        }
        table = newTable;
    }
}