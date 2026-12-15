import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.ArrayList;
public class Autocomplete {
    Trie trie;

    public void loadFromFile(String path) throws IOException {
        for (String line : Files.readAllLines(Paths.get(path))) {
            String word = line.trim().toLowerCase();
            if (!word.isEmpty()) trie.insert(word);
        }
    }

    public Autocomplete() {
        trie = new Trie();
        try {
            loadFromFile("/Users/jason/Downloads/words.txt");
        } catch (IOException e) {
            System.out.println("Couldn't read word file: " + e.getMessage());
        }
    }

    public String[] giveSuggestion(String word){
        word = word.toLowerCase();
        TrieNode node = trie.head;
        String matched = "";
        for (char c : word.toCharArray()){
            TrieNode next = node.next[c - 'a'];
            if(next == null){
                break;
            }
            node = next;
            matched += c;
        }

        List<String> results = new ArrayList<>();
        collect(node, matched, results, Integer.MAX_VALUE);
        return results.toArray(new String[0]);
    }

    public void collect(TrieNode node, String path, List<String> results, int limit){
        if (results.size() >= limit) return;
        if (node.isWord) results.add(path);
        for (int i = 0; i < 26; i++) {
            if (node.next[i] != null) {
                collect(node.next[i], path + (char) ('a' + i), results, limit);
            }
        }
    }

    public String[] giveSuggestion(String word, int num){
        word = word.toLowerCase();
        TrieNode node = trie.head;
        String matched = "";
        for (char c : word.toCharArray()){
            TrieNode next = node.next[c - 'a'];
            if(next == null){
                break;
            }
            node = next;
            matched += c;
        }

        List<String> results = new ArrayList<>();
        collect(node, matched, results, num);
        return results.toArray(new String[0]);
    }

    public static void main(String[] args){
        Autocomplete auto = new Autocomplete();
        String[] suggestions = auto.giveSuggestion("b", 4);
        for(String word : suggestions){
            System.out.print(word + ", ");
        }
    }
}
