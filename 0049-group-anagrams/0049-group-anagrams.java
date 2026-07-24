class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> map = new HashMap<>();
        for(int i=0;i<strs.length;i++){
            String s=strs[i];
            char ch[]=s.toCharArray();
            Arrays.sort(ch);
            String sortedarr = new String(ch);
            if(map.containsKey(sortedarr)==false){
                map.put(sortedarr,new ArrayList<>());
            }
            map.get(sortedarr).add(s);
        }
       return new ArrayList<>(map.values());
    }
}