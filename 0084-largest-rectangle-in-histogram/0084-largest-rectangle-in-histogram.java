class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // int slow = 1;
        int max_area = 0;
        // if(n==1){
        //     return heights[0];
        // }
        // for(int i=0; i<n; i++){
        //     int smaller = Math.min(heights[i], heights[slow]);
        //     max_area = Math.max(max_area, smaller+smaller);
        //     slow++;
        //     if(slow == n){
        //         break;
        //     }
        // }
        // return max_area;

        int[] nsl = new int[n];
        int[] nsr = new int[n];
        Stack<Integer> stack = new Stack<>();

        // 1. Next Smaller to Left (NSL)
        for (int i = 0; i < n; i++) {

            while (!stack.isEmpty() &&
                   heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }

            nsl[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }

        stack.clear();

        // 2. Next Smaller to Right (NSR)
        for (int i = n - 1; i >= 0; i--) {

            while (!stack.isEmpty() &&
                   heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }

            nsr[i] = stack.isEmpty() ? n : stack.peek();

            stack.push(i);
        }

        // 3. Calculate maximum area
        int maxArea = 0;

        for (int i = 0; i < n; i++) {

            int width = nsr[i] - nsl[i] - 1;

            int area = heights[i] * width;

            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}