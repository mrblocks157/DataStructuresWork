public class WordBreak {
    Trie trie;
    public WordBreak(String[] wordDict) {
        this.trie = new Trie();
        for (String word : wordDict) {
            trie.insert(word);
        }
    }

    public boolean check(String word){
        char[] C = trie.listify(word);
        int n = C.length;
        boolean[] dp = new boolean[n + 1];
        dp[n] = true;

        for (int i = n - 1; i >= 0; i--) {
            TrieNode node = trie.head;
            int j = i;
            while (j < n && node != null && !dp[i]) {
                if (!Character.isLetter(C[j])){
                    break;
                }
                node = node.getNext(C[j]);
                if (node != null && node.isWord && dp[j + 1]) {
                    dp[i] = true;
                }
                j++;
            }
        }
        return dp[0];
    }


    public static void main(String[] args){
        WordBreak t1 = new WordBreak(new String[]{"the", "quick", "fox", "brown"});
        System.out.println(t1.check("thequickbrownfox"));

    }
}
