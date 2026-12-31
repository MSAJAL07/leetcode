class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int num : nums) {
            count.put(num, count.getOrDefault(num, 0) + 1);
        }

        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }
        for (int key : count.keySet()) {
            buckets.get(count.get(key)).add(key);
        }

        int[] res = new int[k];
        int n = 0;
        for (int i = nums.length; i >= 1 && n < k; --i) {
            List<Integer> bucket = buckets.get(i);
            for (int j : bucket) {
                res[n++] = j;
               
                if (n == k) break;

            }
        }
        return res;

    }
}
