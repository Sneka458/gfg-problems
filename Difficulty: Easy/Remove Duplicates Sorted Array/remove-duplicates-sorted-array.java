class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        
        for(int i=0;i<arr.length;i++){
            if(i==0 || arr[i]!=arr[i-1])
            list.add(arr[i]);
        }
        
        return list;
    }
}
