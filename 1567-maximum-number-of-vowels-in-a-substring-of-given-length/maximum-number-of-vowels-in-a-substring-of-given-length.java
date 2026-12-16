class Solution {
    public int maxVowels(String s, int k) {
        int n=s.length();
        int vowel=0;
        for(int i=0;i<k;i++){
            if(isVowel(s.charAt(i))) 
              vowel++;
        }
        int maxvowel=vowel;
        for(int i=k;i<n;i++){
            if(isVowel(s.charAt(i))) 
            
            vowel++;
            if(isVowel(s.charAt(i-k))) 
            vowel--;
            if(vowel>maxvowel){
                maxvowel=vowel;
            }
        }
        return maxvowel;
    }
        private boolean isVowel(char s){
            if(s=='a'||s=='e'||s=='i'||s=='o'||s=='u'){
                return true;
            }
            return false;
        }
    }
