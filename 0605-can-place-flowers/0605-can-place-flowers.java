class Solution {
    public boolean canPlaceFlowers(int[] arr, int n) {
        int m=arr.length;
        if(n==0) return true;
        if(m==1){
            return arr[0]==0 && n<=1;
            // iska mtlb hai ki agr meri array ki length 1 hai and or agr array ka element bhi 0 hai or mera n bhi 1 ya usse chota hai to ye true return krdega
        }
        if(arr[0]==0 && arr[1]==0){
            arr[0]=1;
            n--;
        }
        if(arr[m-1]==0 && arr[m-2]==0){
            arr[m-1]=1;
            n--;
        } 

        for(int i=1;i<m-1;i++){
            if(arr[i]==0 && arr[i-1]==0 && arr[i+1]==0){
                arr[i]=1;
                n--;
            }
        }
        if(n<=0) return true; // agr n neg ho jaye to ye condition lgai hai
        else return false;
        
        

        
    }
}