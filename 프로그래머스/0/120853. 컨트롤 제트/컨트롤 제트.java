import java.util.*;

class Solution {
    public int solution(String s) {

        Stack<Integer> stack=new Stack<>();
        
        String[] strArr=s.split(" ");

        for(int i=0;i<strArr.length;i++){
            if(strArr[i].equals("Z")){
                stack.pop();
            }else{
                stack.push(Integer.parseInt(strArr[i]));
            }
        }
        
        int answer = 0;
        
        int size=stack.size();
        
        for(int i=0;i<size;i++){
            
            answer+=stack.pop();
        }
        
        return answer;
    }
}