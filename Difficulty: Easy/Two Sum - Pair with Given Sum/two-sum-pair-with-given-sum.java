class Solution {
    boolean twoSum(int arr[], int target) {
        // code here
        // for(int i = 0;i<arr.length;i++){
        //     for(int j = i+1;j<arr.length;j++){
        //         if(arr[i]+arr[i+1] == target){
        //             return true;
        //         }
        //     }
        // }
        // return false;
        
        HashSet<Integer> set = new HashSet<>();
        for(int num : arr){
            int need = target - num;
            
            if(set.contains(need)){
                return true;
            }
            set.add(num);
        }
        return false;
    }
}