class Solution {
    public int[] solution(String my_string) {
        int[] answer = new int[52];
        
        char[] charArr=my_string.toCharArray();
        
        for(int i=0;i<charArr.length;i++){
            
            int value=charArr[i]-'0'-17;

            if(value<26){
                answer[value]++;
            }else{
                answer[value-6]++;
            }
        }
        
        
        return answer;
    }
}