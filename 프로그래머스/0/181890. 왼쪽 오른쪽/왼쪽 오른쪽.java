import java.util.*;

class Solution {
    public String[] solution(String[] str_list) {
        
        int value=0;

        String strValue="";
        
        for(int i=0;i<str_list.length;i++){
            String str=str_list[i];
            if(str.equals("l")){
                value=i;
                strValue="l";
                break;
            }else if(str.equals("r")){
                value=i;
                strValue="r";
                break;
            }else{
                continue;
            }
        }
        
        ArrayList<String> list=new ArrayList<>();
        
        
        
        if(strValue.equals("l")){
            for(int i=0;i<value;i++){
                list.add(str_list[i]);
            }
        }else{
            for(int i=value+1;i<str_list.length;i++){
                list.add(str_list[i]);
            }
        }
        
        
        String[] answer = new String[list.size()];
        
        for(int i=0;i<answer.length;i++){
            answer[i]=list.get(i);
        }
        
        return answer;
    }
}