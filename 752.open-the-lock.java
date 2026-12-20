/*
 * @lc app=leetcode id=752 lang=java
 *
 * [752] Open the Lock
 */

// @lc code=start

class Solution {
    public int openLock(String[] deadends, String target) {

        Set<String> dead = new HashSet<>();

        for (String d : deadends) {
            dead.add(d);
        }

        String start = "0000";

        if (dead.contains(start)) {
            return -1;
        }

        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        int turns = 0;

        while (!queue.isEmpty()) {

            int size = queue.size();

            for (int i = 0; i < size; i++) {

                String current = queue.poll();

                if (current.equals(target)) {
                    return turns;
                }

                // Explore all 8 possible moves
                for (int j = 0; j < 4; j++) {

                    char[] digits = current.toCharArray();

                    // Turn wheel up
                    digits[j] = (char)('0' +
                        (current.charAt(j) - '0' + 1) % 10);

                    String up = new String(digits);

                    if (!dead.contains(up) &&
                        !visited.contains(up)) {

                        queue.offer(up);
                        visited.add(up);
                    }

                    // Turn wheel down
                    digits = current.toCharArray();

                    digits[j] = (char)('0' +
                        (current.charAt(j) - '0' + 9) % 10);

                    String down = new String(digits);

                    if (!dead.contains(down) &&
                        !visited.contains(down)) {

                        queue.offer(down);
                        visited.add(down);
                    }
                }
            }

            turns++;
        }

        return -1;
    }
}

// @lc code=end

