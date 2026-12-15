import java.util.HashSet;

public class Trie {
    TrieNode head;
    public Trie(){
        head = new TrieNode(' ', false, null);
    }

    public Trie(boolean isPassword){
        head = new TrieNode(null, new HashSet<String>(), ' ', false);
    }


    public void insert(String word){
        // turn into list and then mark is a word or if it doesn't exist create the word
        TrieNode current = head;
        boolean ignore = false;
        char[] C = listify(word);
        for(char ch : C){
            if(ignore == false && current.checkNext(ch) == true){
                current = current.getNext(ch);
                continue;
            }
            else{
                ignore = true;
            }
            current.setNext(new TrieNode(ch, false, current));
            current = current.getNext(ch);
        }
        current.isWord = true;
    }

    public boolean find(String word){
        TrieNode current = head;

        char[] C = listify(word);
        for (char ch : C){
            if (current.checkNext(ch) == false){
                return false;
            }
            current = current.getNext(ch);
        }
        return current.isWord;
    }

    public void delete(String word){
        TrieNode current = head;
        char[] C = listify(word);
        for(char ch : C){
            if (current.checkNext(ch) == false){
                System.out.println("No word exists");
                break;
            }
            current = current.getNext(ch);
        }
        if(!current.checkNextEmpty()){
            if(current.isWord == false){
                System.out.println("The word wasn't marked");
            }
            else{
                System.out.println("The word was marked");
            }
            current.isWord = false;
        }
        else{
            for (int i = C.length; i > 0; i--) {
                current = current.prev;
                current.next[Character.toLowerCase(C[i - 1]) - 'a'] = null;
                if (current.isWord || !current.checkNextEmpty()) {
                    return;
                }
            }
        }
    }

    public char[] listify (String word){
        return word.toCharArray();
    }

    public static void main(String[] args){
        Trie trie = new Trie();
        TrieNode node1 = new TrieNode('a', false, trie.head);
        trie.head.setNext(node1);
        trie.insert("apple");
        System.out.println(trie.find("apples"));
        trie.delete("apple");
        System.out.println(trie.head.checkNext('a'));
    }
}
