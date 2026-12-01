class Solution {
    public boolean digitCount(String num) {
        int[] count=new int[10];
        for(int i=0;i<num.length();i++){
            count[num.charAt(i)-'0']++;
        }

        for(int i=0;i<num.length();i++){
           int  expected=num.charAt(i)-'0';
           int  actual=count[i];

            if(expected!=actual){
                return false;
            }
        }
        return true;
        
    }
}