class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        for(int n : nums) list.add(n);
        solve(0,  list, ans);
        return ans;
    }

    void solve(int index, List<Integer> list, List<List<Integer>> ans) {
        if(index == list.size()) {
            ans.add(new ArrayList<>(list));
            return;
        }

        for(int i = index; i < list.size(); i++) {
            swap(index, i, list);
            solve(index + 1, list, ans);
            swap(index, i, list);
        }
    }

    void swap(int i, int j, List<Integer> list) {
        int temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
