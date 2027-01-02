class Solution {
    public void func(int i, int target, int[] candidates,List<Integer> ds, List<List<Integer>> ans) {
        if(i == candidates.length) {
            if(target == 0) {
                ans.add(new ArrayList<>(ds));
            }
            return;
        }
        if(candidates[i] <= target) {// take
            ds.add(candidates[i]);
            func(i, target - candidates[i], candidates, ds, ans);
            ds.remove(ds.size() - 1);
        }
        func(i + 1, target, candidates, ds, ans);// nt
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {

        List<List<Integer>> ans = new ArrayList<>();

        func(0, target, candidates, new ArrayList<>(), ans);

        return ans;
    }
}


