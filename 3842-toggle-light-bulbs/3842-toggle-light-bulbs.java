class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        HashMap<Integer,Integer> h=new HashMap<>();
        for(int n:bulbs){
            h.put(n,h.getOrDefault(n,0)+1);
        }
        for(int i:h.keySet()){
            if(h.get(i)%2!=0){
               l.add(i);
            }
        }
        Collections.sort(l);
        return l;
    }
}