package _03SlidingWindow_DSAVeryHigh_SDLow.NeetCode250._08_Hard_LC76_MinimumWindowSubstring.easyVersion_WithoutDuplicateInputsInSandT;

import java.util.HashMap;
import java.util.Map;

public class OnplusmOk_SlidingWindow {
    // here assuming both s and t have no duplicate chars
    public static String minWindow(String s, String t){
        Map<Character,Integer> tFreqMap = new HashMap<>();
        for(int i =0;i<t.length();i++){
            tFreqMap.put(t.charAt(i),tFreqMap.getOrDefault(t.charAt(i),0)+1);
        }
        Map<Character,Integer> windowFreqMap = new HashMap<>();
        int left=0;
        int have=0;
        int need = tFreqMap.size();
        int[] res = {-1,-1};
        int minLength=Integer.MAX_VALUE;
        for(int currIdx=0;currIdx<s.length();currIdx++){
            windowFreqMap.put(s.charAt(currIdx),windowFreqMap.getOrDefault(s.charAt(currIdx),0)+1);
            if(tFreqMap.containsKey(s.charAt(currIdx))){
                have++;
            }
            while(have==need){
                if(currIdx-left+1<minLength){
                    minLength=currIdx-left+1;
                    res[0]=left;
                    res[1]=currIdx;
                }
                char leftChar=s.charAt(left);
                windowFreqMap.put(leftChar,windowFreqMap.get(leftChar)-1);
                left++;
                if(tFreqMap.containsKey(leftChar)){
                    have--;
                }
            }


        }
        return s.substring(res[0],res[1]+1);
    }
    public static void main(String[] args){
        String s = "ADOBECFG";
        String t = "ABC";
        System.out.println(minWindow(s,t));
    }
}