import java.util.HashSet;

public class PasswordVerification {
    Trie trie;
    public PasswordVerification(){
        this.trie = new Trie(true);
    }

    public void addUser(String username, String password){
        password = password.toLowerCase();
        username = username.toLowerCase();
        boolean ignore = false;
        char[] parray = password.toCharArray();
        TrieNode node = trie.head;
        for(char c : parray){
            if(ignore == false && node.checkNext(c) == true){
                node = node.getNext(c);
                continue;
            }
            else{
                ignore = true;
            }
            node.setNext(new TrieNode(node, new HashSet<String>(), c, false));
            node = node.getNext(c);
        }
        node.isWord = true;
        node.usernames.add(username);
    }

    public boolean verify(String username, String password){
        password = password.toLowerCase();
        username = username.toLowerCase();
        boolean ignore = false;
        char[] parray = password.toCharArray();
        TrieNode node = trie.head;
        for(char c : parray){
            if(node.checkNext(c) == false){
                return false;
            }
            node = node.getNext(c);
        }
        if (node.isWord == false){
            return false;
        }
        if(!node.usernames.contains(username)){
            return false;
        }
        return true;
    }

    public static void main(String[] args){
        PasswordVerification p = new PasswordVerification();
        p.addUser("john doe", "abc123");
        System.out.println(p.verify("john doe", "abc123"));
    }
}
