///*
// * To change this license header, choose License Headers in Project Properties.
// * To change this template file, choose Tools | Templates
// * and open the template in the editor.
// */
//package game;
//
//import java.util.List;
//import java.util.Scanner;
//
///**
// * @author
// */
//public class JavaApplication103 {
//
//    /**
//     * @param args the command line arguments
//     */
//    public static void main(String[] args) {
//        Game game = getGame();
//        Scanner scanner = new Scanner(System.in);
//        while (!game.getCurrentState().isFinal()) {
//            System.out.println("Current board:");
//            System.out.println(game.getCurrentState());
//            List<int[]> moves = game.getCurrentState().getNextMoves();
//            if (moves.isEmpty()) {
//                System.out.println("No moves available. Exiting.");
//                break;
//            }
//            System.out.println("Available moves (index: row,col):");
//            for (int i = 0; i < moves.size(); i++) {
//                int[] m = moves.get(i);
//                System.out.println(i + ": " + m[0] + "," + m[1]);
//            }
//            System.out.print("Choose move index: ");
//            String line = scanner.nextLine();
//            int choice;
//            try {
//                choice = Integer.parseInt(line.trim());
//            } catch (Exception e) {
//                System.out.println("Invalid input. Try again.");
//                continue;
//            }
//            if (choice < 0 || choice >= moves.size()) {
//                System.out.println("Index out of range. Try again.");
//                continue;
//            }
//            int[] selected = moves.get(choice);
//            State next = game.getCurrentState().move(selected[0], selected[1]);
//            game.setCurrentState(next);
//        }
//        System.out.println("Final state:");
//        System.out.println(game.getCurrentState());
//    }
//
//    private static Game getGame() {
//        String[][] codes = Game.getLevel3();
//        int h = codes.length;
//        int w = codes[0].length;
//        Cell[][] cells = new Cell[h][w];
//        for (int r = 0; r < h; r++) {
//            for (int c = 0; c < w; c++) {
//                cells[r][c] = new Cell(codes[r][c]);
//            }
//        }
//        State initialState = new State(cells);
//        return new Game(initialState);
//    }
//}

package game;

import java.util.List;
import java.util.Scanner;

public class JavaApplication103 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // اختيار المستوى
        System.out.println("اختر المستوى (1-5). اترك فارغ لاختيار افتراضي (4): ");
        String lvlLine = scanner.nextLine().trim();
        int level = 4;
        try {
            if (!lvlLine.isEmpty()) {
                int pick = Integer.parseInt(lvlLine);
                if (pick >= 1 && pick <= 5) level = pick;
            }
        } catch (Exception ignored) { }

        String[][] codes;
        switch (level) {
            case 1: codes = Game.getLevel1(); break;
            case 2: codes = Game.getLevel2(); break;
            case 3: codes = Game.getLevel3(); break;
            case 5: codes = Game.getLevel5(); break;
            default: codes = Game.getLevel4(); break;
        }

        // أنشئ اللعبة والحالة الابتدائية
        Game game = buildGameFromCodes(codes);

        // اختيار الوضع
        System.out.println("اختر وضع اللعب:");
        System.out.println("1 - لعب يدوي (الطريقة القديمة: تختار index للحركة)");
        System.out.println("2 - BFS يحل المستوى تلقائياً");
        System.out.println("3 - DFS يحل المستوى تلقائياً");
        System.out.print("اختيارك: ");
        String modeLine = scanner.nextLine().trim();
        int mode = 1;
        try {
            mode = Integer.parseInt(modeLine);
        } catch (Exception ignored) { }

        if (mode == 1) {
            playManual(game, scanner);
        } else if (mode == 2) {
            System.out.println("تشغيل BFS...");
            List<State> path = Game.BFS(game.getCurrentState());
            printSolutionPath(path);
        } else if (mode == 3) {
            System.out.println("تشغيل DFS...");
            List<State> path = Game.DFS(game.getCurrentState());
            printSolutionPath(path);
        } else {
            System.out.println("خيار غير معروف. انتهى البرنامج.");
        }

        scanner.close();
    }

    private static Game buildGameFromCodes(String[][] codes) {
        int h = codes.length;
        int w = codes[0].length;
        Cell[][] cells = new Cell[h][w];
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                cells[r][c] = new Cell(codes[r][c]);
            }
        }
        State initialState = new State(cells);
        return new Game(initialState);
    }

    /**
     * اللعب اليدوي — يطبع الحالة المتاحة، يطلب قائمة الحركات (getNextMoves)
     * ويطلب من المستخدم اختيار index (مثل ما كان عندك سابقاً).
     * هذه الطريقة لا تستخدم مدخلات 'U/D/L/R' بل تختار move index.
     */
    private static void playManual(Game game, Scanner scanner) {
        while (!game.getCurrentState().isFinal()) {
            System.out.println("الحالة الحالية:");
            System.out.println(game.getCurrentState());
            List<int[]> moves = game.getCurrentState().getNextMoves();
            if (moves.isEmpty()) {
                System.out.println("No moves available. Exiting manual mode.");
                break;
            }
            System.out.println("Available moves (index: row,col):");
            for (int i = 0; i < moves.size(); i++) {
                int[] m = moves.get(i);
                System.out.println(i + ": " + m[0] + "," + m[1]);
            }
            System.out.print("اختَر index الحركة أو Q للخروج: ");
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("q")) {
                System.out.println("خروج من الوضع اليدوي.");
                break;
            }
            int choice;
            try {
                choice = Integer.parseInt(line);
            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                continue;
            }
            if (choice < 0 || choice >= moves.size()) {
                System.out.println("Index out of range. Try again.");
                continue;
            }
            int[] selected = moves.get(choice);
            State next = game.getCurrentState().move(selected[0], selected[1]);
            game.setCurrentState(next);
        }

        System.out.println("Final state:");
        System.out.println(game.getCurrentState());
    }

    private static void printSolutionPath(List<State> path) {
        if (path == null) {
            System.out.println("No solution found.");
            return;
        }
        System.out.println("Solution found! Steps: " + path.size());
        for (int i = 0; i < path.size(); i++) {
            System.out.println("Step " + i + ":");
            System.out.println(path.get(i));
            System.out.println("------------");
        }
    }
}
