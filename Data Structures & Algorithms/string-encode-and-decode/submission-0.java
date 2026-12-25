class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb = new StringBuilder();
        for(String s : strs) {
            int n = s.length();
            sb.append(n);
            sb.append('#');
            sb.append(s);
        }
        return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> ans = new ArrayList<>();
        int left = 0, index = 0;
        int n = str.length();
        while(index < n) {
            char c = str.charAt(index);
            if(c == '#') {
                int len = Integer.parseInt(str.substring(left, index));
                ans.add(str.substring(index + 1, index + len + 1));
                left = index + len + 1;
                index = index + len;
            }
            index++;
        }


        return ans;
    }
}
