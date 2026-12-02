class Solution {
    public char findTheDifference(String s, String t) {
        /*
        Map<Character,Integer> map = new HashMap<>();
        for(char ch : s.toCharArray()){
          map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(char ch:t.toCharArray()){
         if(!map.containsKey(ch) || map.get(ch)==0){
            return ch;
         }
         map.put(ch,map.get(ch)-1);
        }
        return ' ';
        */
        int xor =0;
        for(char ch : s.toCharArray()){
            xor^=ch;
        }
        for(char ch : t.toCharArray()){
            xor^=ch;
        }
        return (char)xor;
    }
}