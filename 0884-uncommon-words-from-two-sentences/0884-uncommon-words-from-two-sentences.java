class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String, Integer> map1= new HashMap<>();
        HashMap<String, Integer> map2= new HashMap<>();

        String [] arr1= s1.split(" ");
        String [] arr2= s2.split(" ");

        for(int i=0;i<arr1.length;i++){
            map1.put(arr1[i], map1.getOrDefault(arr1[i], 0)+1);
        }
        for(int j=0;j<arr2.length;j++){
            map2.put(arr2[j], map2.getOrDefault(arr2[j] ,0) +1);
        }
        ArrayList<String> list= new ArrayList<>();

        for(int i=0;i<arr1.length;i++){
            if(map1.get(arr1[i]) ==1 && !map2.containsKey(arr1[i])){
                list.add(arr1[i]);
            }
        }
        for(int j=0;j<arr2.length;j++){
            if(map2.get(arr2[j])==1 && !map1.containsKey(arr2[j])){
                list.add(arr2[j]);
            }
        }
        return list.toArray(new String[0]);
    }
}