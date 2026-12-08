class Solution {
    String reverses(String s) {
        // your code here
        
        char[] arr = s.toCharArray();
        int left=0;
        int right=s.length()-1;

                while(left < right){
                    
                    if(arr[left]==' ') left++;
                    
                    else if(arr[right]==' ') right--;
                    
                    else{
                            char temp=arr[left];
                            arr[left]=arr[right];
                            arr[right]=temp;
        
                            left++;
                            right--;
                        }
                    
                }

                return new String(arr);
            
    }
}