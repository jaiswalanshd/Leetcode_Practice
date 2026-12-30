class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> mpp = new HashMap<>();
        int n = arr.length;
        String ans = "";
        
        for(int i = 0; i < n; i++){
            mpp.put(arr[i],mpp.getOrDefault(arr[i],0)+1);
        }

        for(int j=0; j<n; j++){
            if(mpp.get(arr[j])==1){
                k--;
                if(k==0){
                    ans=arr[j];
                }
            }
        }

        return ans;
    }
}