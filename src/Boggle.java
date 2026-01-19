import java.util.ArrayList;
import java.util.Arrays;

public class Boggle {

    public static String[] findWords(char[][] board, String[] dictionary) {

        ArrayList<String> validWords = new ArrayList<String>();

        // Insert all the dictionary elements into the TST structure for quick lookups
        TST dictionaryOfWords = new TST();
        for (int i = 0; i < dictionary.length; i++) {
            dictionaryOfWords.insert(dictionary[i], i);
        }

        // Create an array to keep track of the cells that are visited and not
        boolean[][] visited = new boolean[board.length][board[0].length];

        // Loop through each cell and do a DFS search so that you can calculate all the possible words
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                dfs(board, visited, i, j, "", dictionaryOfWords, validWords);
            }
        }

        // Convert the list into a sorted array of strings, then return the array.
        String[] sol = new String[validWords.size()];
        validWords.toArray(sol);
        Arrays.sort(sol);
        return sol;
    }


    public static void dfs(char[][] boggle, boolean[][] visited, int i, int j, String currentWord, TST dictionaryofWords, ArrayList<String> validWords) {
        // BASE CASES: if the position is out of bounds, if it's already been visted, & if it's not a valid prefix of any word in TST
        if (i < 0 || j < 0 || i >= boggle.length || j >= boggle[0].length) {
            return;
        }

        if (visited[i][j]) {
            return;
        }

        // Mark the cell as visited
        visited[i][j] = true;

        // Add the first letter of the word to the currentWord that we are making
        currentWord += boggle[i][j];

        // Check if the word is a prefix using TST
        String prefix = dictionaryofWords.getLongestPrefix(currentWord);
        if (prefix.equals(currentWord) == false) {
            // Make sure to set it to false that way you reset it and close the loop
            visited[i][j] = false;
            return;
        }

        // DictionaryOfWords.EMPTY represents when the lookup function can't find the word
        if (dictionaryofWords.lookup(currentWord) != dictionaryofWords.EMPTY) {
            // If the word isn't already in the dictionary then you should add it (avoiding repeats)
            if (validWords.contains(currentWord) == false) {
                validWords.add(currentWord);
            }
        }

        // Recursively iterate through the rest of the cells
        dfs(boggle, visited, i - 1, j, currentWord, dictionaryofWords, validWords);
        dfs(boggle, visited, i + 1, j, currentWord, dictionaryofWords, validWords);
        dfs(boggle, visited, i, j - 1, currentWord, dictionaryofWords, validWords);
        dfs(boggle, visited, i, j + 1, currentWord, dictionaryofWords, validWords);

        // Make sure to unmark the cell so that it can be used in other searches
        visited[i][j] = false;
    }
}
