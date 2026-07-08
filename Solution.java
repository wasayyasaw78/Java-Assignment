public class Solution {
    public static boolean judgeCircle(String moves) {
        if (moves == null) {
            return true;
        }

        int x = 0;
        int y = 0;

        for (int i = 0; i < moves.length(); i++) {
            char move = moves.charAt(i);
            
            if (move == 'U' || move == 'u') {
                y++;
            } else if (move == 'D' || move == 'd') {
                y--;
            } else if (move == 'R' || move == 'r') {
                x++;
            } else if (move == 'L' || move == 'l') {
                x--;
            }
        }

        return x == 0 && y == 0;
    }
}
