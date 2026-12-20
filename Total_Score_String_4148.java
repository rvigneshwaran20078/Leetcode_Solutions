import java.util.HashMap;
class Total_Score_String_4148 {
    public static int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer> a=new HashMap<>();
        for(int i=0;i<chars.length();i++){
            char ch=chars.charAt(i);
            a.put(ch,limits[i]);
        }
        int score=0;
        
        for(int i=0;i<word.length();i++){
            char ch=word.charAt(i);
            if(a.containsKey(ch)  && a.get(ch)!=0){
                score++;
               a.put(ch,a.get(ch)-1);
            }
            
        }
        return score;
    }
    public static void main(String[] args) {
        //Testcase 1
        String word1 = "aabbc";
        String chars1 = "abc";
        int[] limits1 = {2,1,3};
        int score1 = calculateScore(word1, chars1, limits1);
        System.out.println("Score: " + score1); // Output: Score: 4


        //Testcase 2
        String word2 = "aba";
        String chars2 = "abc";
        int[] limits2 = {1,2,5};
        int score2 = calculateScore(word2, chars2, limits2);
        System.out.println("Score: " + score2); // Output: Score: 2
    }
}


//Solved date:20-12-2026
//Problem: This problem is based on calculating the score of a word based on the available characters and their limits.
//Problem link: https://leetcode.com/problems/total-character-score/description/


//The function `calculateScore` takes a word, a string of characters, and an array of limits for each character.
// It calculates the score by checking how many characters from the word can be formed using the available characters and their respective limits.
//This problem is based on character frequency and mapping.
//This prolem is solved on the Biweekly contest 4148 on Leetcode.

