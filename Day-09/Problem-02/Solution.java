class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int size = 0;
        int output = 0;
        for (int value : pushed) {
            pushed[size++] = value;
            while (size > 0 && pushed[size - 1] == popped[output]) {
                size--;
                output++;
            }
        }
        return size == 0;
    }
}
