class Solution {
    public int largestAltitude(int[] gain) {
    int[]altitude=new int[gain.length+1];
    altitude[0]=0;
    for(int i=1;i<=gain.length;i++){
      altitude[i]=altitude[i-1]+gain[i-1];  
    } 
     int highest=0;
     for(int j=0;j<=gain.length;j++){
        if(altitude[j]>highest){
            highest=altitude[j];
        }
     } 
     return highest;
    }
}