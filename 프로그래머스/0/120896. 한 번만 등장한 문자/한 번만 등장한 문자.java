import java.util.*;

class Solution {
    public String solution(String s) {
        
        int[] arr=new int[26];
        
        char[] charArr=s.toCharArray();
        
        for(int i=0;i<charArr.length;i++){
            int value=charArr[i]-'a';
            arr[value]++; 
        }
           
        String answer = "";
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]==1){
                char charValue=(char) (i+'a');
                answer+=charValue;
            }
        }
     
        return answer;
    }
}