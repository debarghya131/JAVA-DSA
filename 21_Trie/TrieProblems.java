public class TrieProblems {
    // Insert, search, startsWith, word dictionary style trie.
    private static class Node {
        Node[] child = new Node[26];
        boolean end;
        int prefixCount;
        int wordCount;
    }

    private final Node root = new Node();

    public void insert(String word) {
        Node current = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            if (current.child[index] == null) current.child[index] = new Node();
            current = current.child[index];
            current.prefixCount++;
        }
        current.end = true;
        current.wordCount++;
    }

    public boolean search(String word) {
        Node node = walk(word);
        return node != null && node.end;
    }

    public boolean startsWith(String prefix) {
        return walk(prefix) != null;
    }

    public int countWordsEqualTo(String word) {
        Node node = walk(word);
        return node == null ? 0 : node.wordCount;
    }

    public int countWordsStartingWith(String prefix) {
        Node node = walk(prefix);
        return node == null ? 0 : node.prefixCount;
    }

    public void erase(String word) {
        if (!search(word)) return;
        Node current = root;
        for (char ch : word.toCharArray()) {
            int index = ch - 'a';
            current = current.child[index];
            current.prefixCount--;
        }
        current.wordCount--;
        current.end = current.wordCount > 0;
    }

    private Node walk(String s) {
        Node current = root;
        for (char ch : s.toCharArray()) {
            int index = ch - 'a';
            if (current.child[index] == null) return null;
            current = current.child[index];
        }
        return current;
    }
}
