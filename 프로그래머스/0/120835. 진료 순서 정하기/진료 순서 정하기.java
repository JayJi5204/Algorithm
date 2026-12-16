class Solution {
    public int[] solution(int[] emergency) {
        int[] answer = new int[emergency.length];
        
        for(int i=0;i<answer.length;i++){
            answer[i]+=1;
        }
        
        for(int i=0;i<answer.length;i++){
            for(int j=0;j<answer.length;j++){
                if(i==j){
                    continue;
                }else{
                    if(emergency[i]<emergency[j]){
                        answer[i]++;
                    }
                }
            }
            System.out.println(answer[i]);
        }
        
        
        return answer;
    }
}