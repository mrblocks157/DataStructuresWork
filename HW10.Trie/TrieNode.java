public class TrieNode {
    char C;
    boolean isWord;
    TrieNode[] next;
    TrieNode prev;

    public TrieNode(char C, boolean isWord, TrieNode prev){
        this.C = C;
        this.isWord = isWord;
        this.next = new TrieNode[26];
        this.prev = prev;
    }

    public void setNext(TrieNode node){
        next[Character.toLowerCase(node.C) - 'a'] = node;
    }

    public TrieNode getNext (char C){
        return next[Character.toLowerCase(C) - 'a'];
    }

    public boolean checkNext(char C){
        return !(next[Character.toLowerCase(C) - 'a'] == null);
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
