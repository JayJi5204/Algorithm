class Solution {
    public boolean solution(boolean x1, boolean x2, boolean x3, boolean x4) {
       
        
        boolean value1=x1 || x2;
        
        boolean value2=x3||x4;
            
         boolean answer = value1 &&value2;
        
        return answer;
    }
}