class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        solve(0, nums, ans);
        return ans;
    }

    void solve(int index, int[] arr, List<List<Integer>> ans) {
        if(index == arr.length) {
            ans.add(Arrays.stream(arr)
                                .boxed()
                                .collect(Collectors.toCollection(ArrayList::new)));
            return;
        }

        for(int i = index; i < arr.length; i++) {
            swap(index, i, arr);
            solve(index + 1, arr, ans);
            swap(index, i, arr);
        }
    }

    void swap(int i, int j, int[] arr) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
