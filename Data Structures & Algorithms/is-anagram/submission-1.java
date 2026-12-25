class Solution {
    public boolean isAnagram(String s, String t) {
        int m = s.length();
        int n = t.length();
        if(m != n) return false;
        int[] arr1 = new int[26];
        int[] arr2 = new int[26];

        for(int i = 0; i < m; i++) {
            arr1[s.charAt(i) - 'a']++;
            arr2[t.charAt(i) - 'a']++;            
        }

        return Arrays.equals(arr1, arr2);

    }
}
