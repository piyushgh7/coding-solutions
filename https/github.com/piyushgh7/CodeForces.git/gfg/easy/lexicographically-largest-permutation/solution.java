class Solution {
    public ArrayList<Integer> largestPermutation(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : arr) {
            if (result.isEmpty() || num >= result.get(0)) {
                result.add(0, num);
            } else {
                result.add(num);
            }
        }

        return result;
    }
}