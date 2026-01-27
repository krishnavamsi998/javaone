package meta.hard;

import java.util.HashSet;
import java.util.Set;

/*
https://leetcode.ca/all/489.html
 */
public class J009RobotRoomCleaner {

    private static class Robot {
        public void clean(){};
        public boolean move(){return true;};
        public void turnRight(){};
        public void turnLeft(){};
    }
    public static class Solution1 {
        private final int[][] dirs = {{-1,0}, {0,1}, {1,0}, {0,-1}}; // up, right, down, left

        public void cleanRoom(Robot robot) {
            Set<String> visited = new HashSet<>();
            dfs(robot, 0, 0, 0, visited);
        }

        private void dfs(Robot robot, int r, int c, int dir, Set<String> visited) {
            String key = r + "," + c;
            if (visited.contains(key)) return;

            visited.add(key);
            robot.clean();

            // Try all 4 directions
            for (int i = 0; i < 4; i++) {
                int newDir = (dir + i) % 4;
                int nr = r + dirs[newDir][0];
                int nc = c + dirs[newDir][1];

                // Try moving forward
                if (!visited.contains(nr + "," + nc) && robot.move()) {
                    dfs(robot, nr, nc, newDir, visited);
                    backtrack(robot);   // return to original position
                }

                robot.turnRight(); // turn to next direction
            }
        }

        // Move the robot back to previous cell
        private void backtrack(Robot robot) {
            robot.turnRight();
            robot.turnRight();
            robot.move();
            robot.turnRight();
            robot.turnRight();
        }
    }
}
