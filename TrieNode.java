import java.util.Set;

public class TrieNode {
    char C;
    boolean isWord;
    TrieNode[] next;
    TrieNode prev;
    Set<String> usernames;

    public TrieNode(char C, boolean isWord, TrieNode prev){
        this.C = C;
        this.isWord = isWord;
        this.next = new TrieNode[26];
        this.prev = prev;
    }

    public TrieNode(TrieNode prev, Set<String> usernames, char C, boolean isWord){
        this.C = C;
        this.next = new TrieNode[36];
        this.prev = prev;
        this.usernames = usernames;
        this.isWord = isWord;
    }

    private int index(char c) {
        c = Character.toLowerCase(c);
        if (c >= 'a' && c <= 'z') return c - 'a';
        if (c >= '0' && c <= '9') return c - '0' + 26;
        throw new IllegalArgumentException("Invalid character: " + c);
    }

    public void setNext(TrieNode node){
        next[index(node.C)] = node;
    }

    public TrieNode getNext (char C){
        return next[index(C)];
    }

    public boolean checkNext(char C){
        return !(next[index(C)] == null);
    }

    public boolean checkNextEmpty(){
        for (TrieNode T : next){
            if (T!= null){
                return false;
            }
        }
        return true;
    }

}
