class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] count = new int[101];
        for(int x : bulbs){
            count[x]++;
        }
        List<Integer> ans =new ArrayList<>();
        for(int i=1;i<=100;i++){
            if((count[i]& 1) ==1) ans.add(i);
        }
        return ans;

    }
}