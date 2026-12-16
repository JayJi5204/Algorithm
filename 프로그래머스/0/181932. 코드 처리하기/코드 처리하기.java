class Solution {
    public String solution(String code) {
        String answer = "";
        
        char[] charArr=code.toCharArray();
        
        int mode=0;
        
        for(int i=0;i<charArr.length;i++){
            // System.out.println("mode: "+mode);
            if(mode==0){
                if(charArr[i]=='1'){
                    mode=1;
                }else{
                    if(i%2==0){
                        answer+=charArr[i];
                    }
                }
            }else{
                 if(charArr[i]=='1'){
                    mode=0;
                }else{
                    if(i%2!=0){
                        answer+=charArr[i];
                    }
                }
            }
        }
        
        if(answer.equals("")){
            answer="EMPTY";
        }
        
        return answer;
    }
}