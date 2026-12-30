class Solution {
    public int countWords(String[] words1, String[] words2) {
        HashMap<String, Integer> map1= new HashMap<>();
        HashMap<String, Integer> map2= new HashMap<>();

        for(int i=0;i<words1.length;i++){
            map1.put(words1[i], map1.getOrDefault(words1[i], 0)+1);
        }
        for(int j=0;j<words2.length;j++){
            map2.put(words2[j] ,map2.getOrDefault(words2[j], 0)+1);
        }
        int count=0;
        for(int i=0;i<words1.length;i++){
        if(map1.get(words1[i]) ==1 && map2.getOrDefault(words1[i],0) ==1){
            count++;
        }   
        }
        return count;
    }
}