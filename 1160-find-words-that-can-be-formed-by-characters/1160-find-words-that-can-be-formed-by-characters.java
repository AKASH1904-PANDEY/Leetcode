class Solution {
    public int countCharacters(String[] words, String chars) {
       char[] res = new char[26];
        for(char ch : chars.toCharArray()){
            res[ch-'a']++;
        }
        int result = 0;
        for(String word: words){
            char[] temp = new char[26];

            for(char ch: word.toCharArray()){
               temp[ch-'a']++;
            }
            boolean valid = true;
            for(int i = 0; i < 26; i++) {
                if(temp[i] > res[i]) {
                    valid = false;
                    break;
                }
            }
            if(valid){
                result+=word.length();
            }
        }
        return result;
    }
}