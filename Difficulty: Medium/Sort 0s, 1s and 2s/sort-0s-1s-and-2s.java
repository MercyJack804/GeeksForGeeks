class Solution {
    public void sort012(int[] arr) {
        // code here
        int zero = 0;
        int one = 0;
        int two = 0;
        
        for(int num : arr){
            if(num == 0){
                zero++;
            }else if(num == 1){
                one++;
            }else{
                two++;
            }
        }
        
        int index = 0;
        while(zero-- > 0){
            arr[index++] = 0;
        }
        while(one-- > 0){
            arr[index++] = 1;
        }
        while(two-- > 0){
            arr[index++] = 2;
        }
    }
}