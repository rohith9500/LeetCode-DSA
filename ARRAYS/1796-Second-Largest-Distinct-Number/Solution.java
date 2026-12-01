class Solution {
    public int secondHighest(String s) {
        int seclargest=-1;
        int largest=-1;
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);

            if(Character.isDigit(c)){
                int digit=c-'0';

                if(digit>largest){
                    
                    seclargest=largest;
                    largest=digit;

                }
                else if(digit<largest && digit>seclargest){
                    seclargest=digit;
                }
            }
        }
        return seclargest;
        
    }
}