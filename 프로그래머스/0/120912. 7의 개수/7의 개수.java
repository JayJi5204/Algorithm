class Solution {
    public int solution(int[] array) {
        int answer = 0;
        
        for(int i=0;i<array.length;i++){
            
            String str=String.valueOf(array[i]);
            
            char[] charArr=str.toCharArray();
            
            for(int j=0;j<charArr.length;j++){
                
                System.out.println(charArr[j]);
                
                if(charArr[j]=='7'){
                    answer++;
                }
            }
        }
        
        
        return answer;
    }
}