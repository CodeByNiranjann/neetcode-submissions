class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n=s1.length();
        int m=s2.length();
        Map<Character,Integer> map1 = new HashMap<>();
        for(int i = 0 ; i < n ; i++){
            map1.put(s1.charAt(i),map1.getOrDefault(s1.charAt(i),0)+1);
        }
        for(int i=0;i<m;i++){
            Map<Character,Integer> map2 = new HashMap<>();
            for(int j=i;j<m;j++){
                map2.put(s2.charAt(j),map2.getOrDefault(s2.charAt(j),0)+1);

                if(j-i+1 == n ){
                    if(map1.equals(map2)){
                        return true;
                    }
                }

                if(j-i+1>n) break;
            }
        }
        return false;
    }
}
