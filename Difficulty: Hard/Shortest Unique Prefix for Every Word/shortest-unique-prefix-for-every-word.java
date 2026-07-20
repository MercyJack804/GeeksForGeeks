class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        int count = 0;
    }

    TrieNode root = new TrieNode();

    // Insert a word into the Trie
    void insert(String word) {
        TrieNode curr = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }

            curr = curr.children[idx];
            curr.count++;
        }
    }

    // Find the shortest unique prefix
    String getPrefix(String word) {
        TrieNode curr = root;
        StringBuilder prefix = new StringBuilder();

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';
            curr = curr.children[idx];
            prefix.append(ch);

            if (curr.count == 1) {
                break;
            }
        }

        return prefix.toString();
    }

    public ArrayList<String> findPrefixes(String[] arr) {

        // Insert all words into Trie
        for (String word : arr) {
            insert(word);
        }

        ArrayList<String> ans = new ArrayList<>();

        // Find unique prefix for each word
        for (String word : arr) {
            ans.add(getPrefix(word));
        }

        return ans;
    }
}