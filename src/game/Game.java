//package game;
//
//import java.util.HashMap;
//import java.util.LinkedList;
//import java.util.List;
//import java.util.Map;
//import java.util.Queue;
//
//public class Game {
//
//    private State currentState;
//
//    public Game(State initialState) {
//        this.currentState = initialState;
//    }
//
//    public State getCurrentState() {
//        return currentState;
//    }
//
//    public void setCurrentState(State newState) {
//        this.currentState = newState;
//    }
//    public static List<State> BFS(State start) {
//
//    Queue<State> queue = new LinkedList<>();
//    Map<String, State> visited = new HashMap<>();
//
//    queue.add(start);
//    visited.put(start.toString(), start);
//
//    while (!queue.isEmpty()) {
//
//        State current = queue.poll();
//
//        // إذا وصلنا للحل
//        if (current.isFinal()) {
//            return buildPath(current);
//        }
//
//        // توليد الحالات التالية
//        for (State next : current.getNextStates()) {
//
//            String key = next.toString();
//
//            if (!visited.containsKey(key)) {
//                visited.put(key, next);
//                next.parent = current;   // مهم لتعقب المسار
//                queue.add(next);
//            }
//        }
//    }
//
//    return null; // إذا ما في حل
//}
//
//
//    public static String[][] getLevel1() {
//        return new String[][]{
//                new String[]{"E", "E", "E", "E", "E", "E"},
//                new String[]{"P_RD", "E", "S", "E", "E", "ET"},
//                new String[]{"S", "E", "E", "E", "E", "E"},
//                new String[]{"ET", "ET", "E", "S", "E", "P_L"},
//        };
//    }
//
//    public static String[][] getLevel2() {
//        return new String[][]{
//                new String[]{"D", "TE", "E", "S", "E"},
//                new String[]{"E", "E", "E", "E", "E"},
//                new String[]{"S", "E", "E", "TE", "DE"},
//        };
//    }
//
//    public static String[][] getLevel3() {
//        return new String[][]{
//                new String[]{"P_R", "S", "P_D", "TE", "TE"},
//                new String[]{"E", "E", "S", "E", "E"},
//                new String[]{"E", "E", "E", "TE", "D_L"},
//        };
//    }
//
//    public static String[][] getLevel4() {
//        return new String[][]{
//                new String[]{"E", "E", "E", "E", "E", "E"},
//                new String[]{"P_R", "E", "TE", "D_L", "E", "TE"},
//                new String[]{"E", "E", "E", "E", "E", "E"},
//        };
//    }
//
//    public static String[][] getLevel5() {
//        return new String[][]{
//                new String[]{"E", "E", "TE", "E", "E"},
//                new String[]{"S", "TE", "E", "TE", "S"},
//                new String[]{"S", "TE", "E", "TE", "S"},
//                new String[]{"E", "E", "D_RL", "E", "E"},
//                new String[]{"E", "E", "P_U", "E", "E"},
//        };
//    }
//}
//

package game;

import java.util.Queue;
import java.util.LinkedList;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;

public class Game {

    private State currentState;

    public Game(State initialState) {
        this.currentState = initialState;
    }

    public State getCurrentState() {
        return currentState;
    }

    public void setCurrentState(State newState) {
        this.currentState = newState;
    }

    public static String[][] getLevel1() {
        return new String[][]{
                new String[]{"E", "E", "E", "E", "E", "E"},
                new String[]{"P_RD", "E", "S", "E", "E", "ET"},
                new String[]{"S", "E", "E", "E", "E", "E"},
                new String[]{"ET", "ET", "E", "S", "E", "P_L"},
        };
    }

    public static String[][] getLevel2() {
        return new String[][]{
                new String[]{"D", "TE", "E", "S", "E"},
                new String[]{"E", "E", "E", "E", "E"},
                new String[]{"S", "E", "E", "TE", "DE"},
        };
    }

    public static String[][] getLevel3() {
        return new String[][]{
                new String[]{"P_R", "S", "P_D", "TE", "TE"},
                new String[]{"E", "E", "S", "E", "E"},
                new String[]{"E", "E", "E", "TE", "D_L"},
        };
    }

    public static String[][] getLevel4() {
        return new String[][]{
                new String[]{"TE", "E", "E", "E", "TE"},
                new String[]{"E", "P_R", "E", "P_L", "E"},
                new String[]{"E", "E", "E", "E", "E"},
                new String[]{"E", "P_U", "E", "P_U", "E"},
        };
    }

    public static String[][] getLevel5() {
        return new String[][]{
                new String[]{"E", "E", "TE", "E", "E"},
                new String[]{"S", "TE", "E", "E", "S"},
                new String[]{"S", "TE", "E", "E", "S"},
                new String[]{"E", "E", "D_RL", "E", "E"},
                new String[]{"E", "E", "P_U", "E", "E"},
        };
    }

    public static List<State> BFS(State start) {
        if (start == null) return null;

        Queue<State> queue = new LinkedList<>();
        Map<String, State> visited = new HashMap<>();

        start.setParent(null);
        queue.add(start);
        visited.put(start.toString(), start);

        int explored = 0;
        int generated = 1;

        while (!queue.isEmpty()) {
            State current = queue.poll();
            explored++;

            if (current.isFinal()) {
                System.out.println("BFS: solution found. generated=" + generated + " explored=" + explored);
                return buildPath(current);
            }

            for (State next : current.getNextStates()) {
                String key = next.toString();
                if (!visited.containsKey(key)) {
                    next.setParent(current);
                    visited.put(key, next);
                    queue.add(next);
                    generated++;
                }
            }
        }

        System.out.println("BFS: no solution. generated=" + generated + " explored=" + explored);
        return null;
    }
    /**
 * Depth-First Search (iterative) using an explicit stack.
 * Returns the path (start ... goal) or null if no solution.
 */
public static List<State> DFS(State start) {
    if (start == null) return null;

    java.util.Stack<State> stack = new java.util.Stack<>();
    Map<String, State> visited = new HashMap<>();

    start.setParent(null);
    stack.push(start);
    visited.put(start.toString(), start);

    int explored = 0;
    int generated = 1;

    while (!stack.isEmpty()) {
        State current = stack.pop();
        explored++;

        if (current.isFinal()) {
            System.out.println("DFS: solution found. generated=" + generated + " explored=" + explored);
            return buildPath(current);
        }

        // توليد الحالات التالية
        // IMPORTANT: لِأننا نستخدم ستاك ونريد سلوك DFS مماثل للنسخة العودية،
        // يمكن عكس ترتيب getNextStates() هنا لو تحب ترتيبًا معينًا.
        List<State> children = current.getNextStates();

        // نحرّك الأطفال إلى الستاك بدون زيارة المكررة.
        // نضيفهم عكس الترتيب حتى يتم استكشاف الأول أولاً (اختياري حسب رغبتك).
        for (int i = children.size() - 1; i >= 0; i--) {
            State next = children.get(i);
            String key = next.toString();
            if (!visited.containsKey(key)) {
                next.setParent(current);
                visited.put(key, next);
                stack.push(next);
                generated++;
            }
        }
    }

    System.out.println("DFS: no solution. generated=" + generated + " explored=" + explored);
    return null;
}


    private static List<State> buildPath(State goal) {
        List<State> path = new ArrayList<>();
        State cur = goal;
        while (cur != null) {
            path.add(cur);
            cur = cur.getParent();
        }
        Collections.reverse(path);
        return path;
    }
}

