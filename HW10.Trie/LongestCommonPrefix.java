public class LongestCommonPrefix {
    Trie trie;
    public LongestCommonPrefix(String[] words){
        this.trie = new Trie();
        for(String word : words){
            trie.insert(word);
        }
    }

    public String Longest(){
        String longest = "";
        TrieNode node = trie.head;
        while(node.isWord == false){
            int count = 0;
            char letter = ' ';
            for (TrieNode T : node.next){
                if (T!= null){
                    letter = T.C;
                    count++;
                }
                if (count > 1){
                    return longest;
                }
            }
            if(count == 0){
                break;
            }
            longest = longest + letter;
            node = node.getNext(letter);
        }
        return longest;
    }

    public static void main(String[] args){
        String[] words = {"Hello", "Help", "Helper", "Helicopter"};
        String[] words2 = {"cat", "dog", "robot"};
        LongestCommonPrefix test = new LongestCommonPrefix(words);
        LongestCommonPrefix test2 = new LongestCommonPrefix(words2);
        System.out.println(test.Longest());
        System.out.println(test2.Longest());
    }
}
