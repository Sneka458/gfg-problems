class Solution {
    public ArrayList<Integer> findIntersection(int[] a, int[] b) {
        // code here
        
        HashSet<Integer> set1 = new HashSet<>();
        HashSet<Integer> set2 = new HashSet<>();
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int x:b){
            set1.add(x);
        }
        
        for(int x:a){
            set2.add(x);
            if(set1.contains(x)) list.add(x);
        }
        
        return list;
    }
}