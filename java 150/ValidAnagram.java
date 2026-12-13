class Solution {
    public boolean isAnagram(String s, String t) {
        
        int ss=s.length();
        int tt=t.length();
        if(ss!=tt){
            return false;
        }
        int []arr=new int[26];
        int []arr2=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            int cha=ch-97;
            arr[cha]=arr[cha]+1;


        }
         for(int j=0;j<t.length();j++){
              char ch=t.charAt(j);
            int cha=ch-97;
            arr2[cha]=arr2[cha]+1;

            }
        boolean equals=Arrays.equals(arr,arr2);
        return equals;

    }
}
