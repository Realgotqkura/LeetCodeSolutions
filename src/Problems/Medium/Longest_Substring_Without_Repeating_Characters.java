package Problems.Medium;

import java.util.ArrayList;
import java.util.List;

public class Longest_Substring_Without_Repeating_Characters {

    /*
    Better than 5% of submissions for Time
    Better than 80% of submissions for Memory
     */

    public int lengthOfLongestSubstring(String s) {
        char[] arr = s.toCharArray();
        List<Character> chars = new ArrayList<>();

        int highestRepeating = 0;
        int currentStreak = 0;

        for(int i = 0; i < arr.length; i++){
            for(int j = i; j < arr.length; j++){
                if(!chars.contains(arr[j])){
                    currentStreak++;
                    chars.add(arr[j]);

                    if(highestRepeating < currentStreak) highestRepeating = currentStreak;
                }else{
                    break;
                }
            }

            currentStreak = 0;
            chars.clear();
        }

        return highestRepeating;
    }
}
