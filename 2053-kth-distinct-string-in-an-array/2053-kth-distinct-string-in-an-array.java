class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer>map=new LinkedHashMap<>();
        ArrayList<String>res=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        for(String ele : map.keySet()){
            if(map.get(ele)==1) res.add(ele);
            
        }
        if(k>res.size()) return "";
        for(int i=0;i<res.size();i++){
            if(i+1==k) return res.get(i);
        }
        return "";
        
    }
}