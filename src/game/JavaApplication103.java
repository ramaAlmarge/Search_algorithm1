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
        Game game = getGame();
        State start = game.getCurrentState();

        System.out.println("اختر وضع اللعب:");
        System.out.println("1 - لعب يدوي");
        System.out.println("2 - BFS يحل المستوى تلقائياً");
        System.out.print("اختيارك: ");

        int choice = scanner.nextInt();

        if (choice == 1) {
            playManual(game);
        } else if (choice == 2) {
            runBFS(start);
        } else {
            System.out.println("اختيار غير صحيح.");
        }
    }

    private static void runBFS(State start) {
        System.out.println("تشغيل BFS...");
        List<State> path = Game.BFS(start);

        if (path == null) {
            System.out.println("لا يوجد حل.");
            return;
        }

        System.out.println("عدد الخطوات: " + path.size());
        for (int i = 0; i < path.size(); i++) {
            System.out.println("Step " + i + ":");
            System.out.println(path.get(i));
            System.out.println("------------");
        }
    }

    private static void playManual(Game game) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("الحالة الحالية:");
            System.out.println(game.getCurrentState());
            System.out.println("------------");

            if (game.getCurrentState().isFinal()) {
                System.out.println("تهانينا! وصلت للحل!");
                break;
            }

            System.out.println("ادخل حركة (U/D/L/R) أو Q للخروج:");
            String move = scanner.next().toUpperCase();

            if (move.equals("Q")) break;

            State next = game.getCurrentState().move(move);

            if (next == null) {
                System.out.println("حركة غير ممكنة.");
            } else {
                game.setCurrentState(next);
            }
        }
    }

    private static Game getGame() {
        String[][] codes = Game.getLevel4();  // نفس المستوى اللي استخدمتيه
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
}
