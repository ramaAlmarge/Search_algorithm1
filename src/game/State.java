//package game;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//
//public class State {
//    private final int width;
//    private final int height;
//    private final Cell[][] cells;
//
//    public State(Cell[][] cells) {
//        this.width = cells[0].length;
//        this.height = cells.length;
//        for (int r = 0; r < height; r++) {
//            if (cells[r] == null || cells[r].length != width) {
//                throw new IllegalArgumentException("each row length must equal width");
//            }
//        }
//        this.cells = cells;
//    }
//
//    public int getWidth() {
//        return width;
//    }
//
//    public int getHeight() {
//        return height;
//    }
//
//    public Cell[][] getCells() {
//        Cell[][] copy = new Cell[height][width];
//        for (int r = 0; r < height; r++) {
//            System.arraycopy(cells[r], 0, copy[r], 0, width);
//        }
//        return copy;
//    }
//
//    public Cell getCellAt(int row, int col) {
//        validateBounds(row, col);
//        return cells[row][col];
//    }
//
//    public void setCellAt(int row, int col, Cell value) {
//        validateBounds(row, col);
//        cells[row][col] = value;
//    }
//
//    private void validateBounds(int row, int col) {
//        if (row < 0 || row >= height || col < 0 || col >= width) {
//            throw new IndexOutOfBoundsException("row or col out of bounds");
//        }
//    }
//
//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//        for (int r = 0; r < height; r++) {
//            for (int c = 0; c < width; c++) {
//                Cell cell = getCellAt(r, c);
//                if (cell == null) {
//                    sb.append(" ");
//                } else {
//                    String t = cell.getType() == null ? "" : cell.getType();
//                    String dirs = cell.getMoveDirections() == null ? "" : cell.getMoveDirections();
//                    sb.append((cell.isTarget() ? "T" : "")).append(t.isEmpty() ? "E" : t.charAt(0)).append(dirs.isEmpty() ? "" : "_" + dirs);
//                }
//                if (c < width - 1) {
//                    sb.append("\t\t");
//                }
//            }
//            if (r < height - 1) {
//                sb.append(System.lineSeparator());
//            }
//        }
//        return sb.toString();
//    }
//
//    @Override
//    public boolean equals(Object obj) {
//        if (this == obj) {
//            return true;
//        }
//        if (obj == null || getClass() != obj.getClass()) {
//            return false;
//        }
//        State other = (State) obj;
//        if (this.width != other.width || this.height != other.height) {
//            return false;
//        }
//        for (int r = 0; r < height; r++) {
//            for (int c = 0; c < width; c++) {
//                Cell a = this.cells[r][c];
//                Cell b = other.cells[r][c];
//                if (a == null) {
//                    if (b != null) {
//                        return false;
//                    }
//                } else {
//                    if (b == null) return false;
//                    String at = a.getType();
//                    String bt = b.getType();
//                    String ad = a.getMoveDirections();
//                    String bd = b.getMoveDirections();
//                    if (a.isTarget() != b.isTarget()) return false;
//                    if (!Objects.equals(at, bt)) return false;
//                    if (!Objects.equals(ad, bd)) return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    @Override
//    public int hashCode() {
//        int result = 1;
//        result = 31 * result + width;
//        result = 31 * result + height;
//        for (int r = 0; r < height; r++) {
//            for (int c = 0; c < width; c++) {
//                Cell v = cells[r][c];
//                if (v == null) continue;
//                String t = v.getType();
//                String d = v.getMoveDirections();
//                result = 31 * result + (v.isTarget() ? 1 : 0);
//                result = 31 * result + (t == null ? 0 : t.hashCode());
//                result = 31 * result + (d == null ? 0 : d.hashCode());
//            }
//        }
//        return result;
//    }
//
//    public List<State> getNextStates() {
//        List<State> next = new ArrayList<State>();
//        int h = this.getHeight();
//        int w = this.getWidth();
//        for (int r = 0; r < h; r++) {
//            for (int c = 0; c < w; c++) {
//                Cell cell = this.getCellAt(r, c);
//                if (cell == null || isEmpty(cell)) {
//                    continue;
//                }
//                if (isActorCell(cell)) {
//                    State moved = move(r, c);
//                    if (moved != null) {
//                        next.add(new State(moved.getCells()));
//                    }
//                }
//            }
//        }
//        return next;
//    }
//
//    public List<int[]> getNextMoves() {
//        List<int[]> moves = new ArrayList<int[]>();
//        int h = this.getHeight();
//        int w = this.getWidth();
//        for (int r = 0; r < h; r++) {
//            for (int c = 0; c < w; c++) {
//                Cell cell = this.getCellAt(r, c);
//                if (isActorCell(cell)) {
//                    moves.add(new int[]{r, c});
//                }
//            }
//        }
//        return moves;
//    }
//
//    public State move(int row, int col) {
//        Cell[][] copy = getCells();
//        State nextState = new State(copy);
//        Cell cell = nextState.getCellAt(row, col);
//        if (cell == null) {
//            return nextState;
//        }
//        String dirs = cell.getMoveDirections();
//        if (dirs == null) {
//            return nextState;
//        }
//        if ("push".equalsIgnoreCase(cell.getType())) {
//            if (dirs.contains("L")) {
//                for (int c = 1; c <= col - 1; c++) {
//                    Cell cur = nextState.getCellAt(row, c);
//                    if (isMovable(cur)) {
//                        Cell prev = nextState.getCellAt(row, c - 1);
//                        if (isEmpty(prev)) {
//                            swapCells(prev, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("R")) {
//                int w = nextState.getWidth();
//                for (int c = w - 2; c >= col + 1; c--) {
//                    Cell cur = nextState.getCellAt(row, c);
//                    if (isMovable(cur)) {
//                        Cell nxt = nextState.getCellAt(row, c + 1);
//                        if (isEmpty(nxt)) {
//                            swapCells(nxt, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("U")) {
//                for (int r = 1; r <= row - 1; r++) {
//                    Cell cur = nextState.getCellAt(r, col);
//                    if (isMovable(cur)) {
//                        Cell prev = nextState.getCellAt(r - 1, col);
//                        if (isEmpty(prev)) {
//                            swapCells(prev, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("D")) {
//                int h = nextState.getHeight();
//                for (int r = h - 2; r >= row + 1; r--) {
//                    Cell cur = nextState.getCellAt(r, col);
//                    if (isMovable(cur)) {
//                        Cell nxt = nextState.getCellAt(r + 1, col);
//                        if (isEmpty(nxt)) {
//                            swapCells(nxt, cur);
//                        }
//                    }
//                }
//            }
//        }
//        if ("drag".equalsIgnoreCase(cell.getType())) {
//            if (dirs.contains("L")) {
//                for (int c = col - 2; c >= 0; c--) {
//                    Cell cur = nextState.getCellAt(row, c);
//                    if (isMovable(cur)) {
//                        Cell prev = nextState.getCellAt(row, c + 1);
//                        if (isEmpty(prev)) {
//                            swapCells(prev, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("R")) {
//                int w = nextState.getWidth();
//                for (int c = col + 2; c < w; c++) {
//                    Cell cur = nextState.getCellAt(row, c);
//                    if (isMovable(cur)) {
//                        Cell nxt = nextState.getCellAt(row, c - 1);
//                        if (isEmpty(nxt)) {
//                            swapCells(nxt, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("U")) {
//                for (int r = row - 2; r >= 0; r--) {
//                    Cell cur = nextState.getCellAt(r, col);
//                    if (isMovable(cur)) {
//                        Cell prev = nextState.getCellAt(r + 1, col);
//                        if (isEmpty(prev)) {
//                            swapCells(prev, cur);
//                        }
//                    }
//                }
//            }
//            if (dirs.contains("D")) {
//                int h = nextState.getHeight();
//                for (int r = row + 2; r < h; r++) {
//                    Cell cur = nextState.getCellAt(r, col);
//                    if (isMovable(cur)) {
//                        Cell nxt = nextState.getCellAt(r - 1, col);
//                        if (isEmpty(nxt)) {
//                            swapCells(nxt, cur);
//                        }
//                    }
//                }
//            }
//        }
//        return nextState;
//    }
//
//    private boolean isActorCell(Cell cell) {
//        if (cell == null) return false;
//        String t = cell.getType();
//        return "push".equals(t) || "drag".equals(t);
//    }
//
//    private boolean isMovable(Cell cellValue) {
//        if (cellValue == null) {
//            return false;
//        }
//        String t = cellValue.getType();
//        return t != null && !"empty".equals(t);
//    }
//
//    private boolean isEmpty(Cell cell) {
//        if (cell == null) return false;
//        String t = cell.getType();
//        return t == null || "empty".equals(t);
//    }
//
//    public boolean isFinal() {
//        int h = getHeight();
//        int w = getWidth();
//        for (int r = 0; r < h; r++) {
//            for (int c = 0; c < w; c++) {
//                Cell v = getCellAt(r, c);
//                if (v != null && v.isTarget() && isEmpty(v)) {
//                    return false;
//                }
//            }
//        }
//        return true;
//    }
//
//    private void swapCells(Cell a, Cell b) {
//        String ta = a.getType();
//        String mv = a.getMoveDirections();
//        a.setType(b.getType());
//        a.setMoveDirections(b.getMoveDirections());
//        b.setType(ta);
//        b.setMoveDirections(mv);
//    }
//}

package game;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;


public class State {
    private final int width;
    private final int height;
    private final Cell[][] cells;

    // جديد: parent لتعقب المسار عند البحث (BFS/DFS)
    private State parent;

    public State(Cell[][] cells) {
        if (cells == null || cells.length == 0 || cells[0] == null) {
            throw new IllegalArgumentException("cells must be a non-empty 2D array");
        }
        this.width = cells[0].length;
        this.height = cells.length;
        for (int r = 0; r < height; r++) {
            if (cells[r] == null || cells[r].length != width) {
                throw new IllegalArgumentException("each row length must equal width");
            }
        }
        this.cells = cells;
    }

    // getter/setter للحقل parent
    public State getParent() {
        return parent;
    }

    public void setParent(State parent) {
        this.parent = parent;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    /**
     * يُرجع نسخة (shallow copy of Cell references) من مصفوفة الخلايا كـ 2D array.
     * تم تهيئة الصفوف لتتفادى NullPointerException عند النسخ.
     * ملحوظة: هذا ينسخ المصفوفة نفسها لكن الخلايا داخلها تظل نفس الكائنات (shallow).
     * إذا كنت تريد deep copy للخلايا أقدر أعدلها لاحقاً.
     */
   public Cell[][] getCells() {
    Cell[][] copy = new Cell[height][width];
    for (int r = 0; r < height; r++) {
        for (int c = 0; c < width; c++) {
            Cell original = cells[r][c];
            if (original == null) {
                copy[r][c] = null;
            } else {
                // انشئ كائن جديد بنفس القيم (deep copy)
                copy[r][c] = new Cell(
                    original.getType(),
                    original.isTarget(),
                    original.getMoveDirections()
                );
            }
        }
    }
    return copy;
}


    public Cell getCellAt(int row, int col) {
        validateBounds(row, col);
        return cells[row][col];
    }

    public void setCellAt(int row, int col, Cell value) {
        validateBounds(row, col);
        cells[row][col] = value;
    }

    private void validateBounds(int row, int col) {
        if (row < 0 || row >= height || col < 0 || col >= width) {
            throw new IndexOutOfBoundsException("row or col out of bounds");
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                Cell cell = getCellAt(r, c);
                if (cell == null) {
                    sb.append(" ");
                } else {
                    String t = cell.getType() == null ? "" : cell.getType();
                    String dirs = cell.getMoveDirections() == null ? "" : cell.getMoveDirections();
                    sb.append((cell.isTarget() ? "T" : ""))
                      .append(t.isEmpty() ? "E" : t.charAt(0))
                      .append(dirs.isEmpty() ? "" : "_" + dirs);
                }
                if (c < width - 1) {
                    sb.append("\t\t");
                }
            }
            if (r < height - 1) {
                sb.append(System.lineSeparator());
            }
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        State other = (State) obj;
        if (this.width != other.width || this.height != other.height) {
            return false;
        }
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                Cell a = this.cells[r][c];
                Cell b = other.cells[r][c];
                if (a == null) {
                    if (b != null) {
                        return false;
                    }
                } else {
                    if (b == null) return false;
                    String at = a.getType();
                    String bt = b.getType();
                    String ad = a.getMoveDirections();
                    String bd = b.getMoveDirections();
                    if (a.isTarget() != b.isTarget()) return false;
                    if (!Objects.equals(at, bt)) return false;
                    if (!Objects.equals(ad, bd)) return false;
                }
            }
        }
        return true;
    }

    @Override
    public int hashCode() {
        int result = 1;
        result = 31 * result + width;
        result = 31 * result + height;
        for (int r = 0; r < height; r++) {
            for (int c = 0; c < width; c++) {
                Cell v = cells[r][c];
                if (v == null) continue;
                String t = v.getType();
                String d = v.getMoveDirections();
                result = 31 * result + (v.isTarget() ? 1 : 0);
                result = 31 * result + (t == null ? 0 : t.hashCode());
                result = 31 * result + (d == null ? 0 : d.hashCode());
            }
        }
        return result;
    }

    public List<State> getNextStates() {
        List<State> next = new ArrayList<State>();
        int h = this.getHeight();
        int w = this.getWidth();
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                Cell cell = this.getCellAt(r, c);
                if (cell == null || isEmpty(cell)) {
                    continue;
                }
                if (isActorCell(cell)) {
                    State moved = move(r, c);
                    if (moved != null) {
                        next.add(new State(moved.getCells()));
                    }
                }
            }
        }
        return next;
    }

    public List<int[]> getNextMoves() {
        List<int[]> moves = new ArrayList<int[]>();
        int h = this.getHeight();
        int w = this.getWidth();
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                Cell cell = this.getCellAt(r, c);
                if (isActorCell(cell)) {
                    moves.add(new int[]{r, c});
                }
            }
        }
        return moves;
    }

    /**
     * يحرك اللاعب/الكتلة الموجودة في (row,col) وفقًا لنظام push/drag الموجود في الخلية.
     * يعيد حالة جديدة (نسخة) بعد تطبيق الحركة.
     */
    public State move(int row, int col) {
        Cell[][] copy = getCells();
        State nextState = new State(copy);
        Cell cell = nextState.getCellAt(row, col);
        if (cell == null) {
            return nextState;
        }
        String dirs = cell.getMoveDirections();
        if (dirs == null) {
            return nextState;
        }
        if ("push".equalsIgnoreCase(cell.getType())) {
            if (dirs.contains("L")) {
                for (int c = 1; c <= col - 1; c++) {
                    Cell cur = nextState.getCellAt(row, c);
                    if (isMovable(cur)) {
                        Cell prev = nextState.getCellAt(row, c - 1);
                        if (isEmpty(prev)) {
                            swapCells(prev, cur);
                        }
                    }
                }
            }
            if (dirs.contains("R")) {
                int w = nextState.getWidth();
                for (int c = w - 2; c >= col + 1; c--) {
                    Cell cur = nextState.getCellAt(row, c);
                    if (isMovable(cur)) {
                        Cell nxt = nextState.getCellAt(row, c + 1);
                        if (isEmpty(nxt)) {
                            swapCells(nxt, cur);
                        }
                    }
                }
            }
            if (dirs.contains("U")) {
                for (int r = 1; r <= row - 1; r++) {
                    Cell cur = nextState.getCellAt(r, col);
                    if (isMovable(cur)) {
                        Cell prev = nextState.getCellAt(r - 1, col);
                        if (isEmpty(prev)) {
                            swapCells(prev, cur);
                        }
                    }
                }
            }
            if (dirs.contains("D")) {
                int h = nextState.getHeight();
                for (int r = h - 2; r >= row + 1; r--) {
                    Cell cur = nextState.getCellAt(r, col);
                    if (isMovable(cur)) {
                        Cell nxt = nextState.getCellAt(r + 1, col);
                        if (isEmpty(nxt)) {
                            swapCells(nxt, cur);
                        }
                    }
                }
            }
        }
        if ("drag".equalsIgnoreCase(cell.getType())) {
            if (dirs.contains("L")) {
                for (int c = col - 2; c >= 0; c--) {
                    Cell cur = nextState.getCellAt(row, c);
                    if (isMovable(cur)) {
                        Cell prev = nextState.getCellAt(row, c + 1);
                        if (isEmpty(prev)) {
                            swapCells(prev, cur);
                        }
                    }
                }
            }
            if (dirs.contains("R")) {
                int w = nextState.getWidth();
                for (int c = col + 2; c < w; c++) {
                    Cell cur = nextState.getCellAt(row, c);
                    if (isMovable(cur)) {
                        Cell nxt = nextState.getCellAt(row, c - 1);
                        if (isEmpty(nxt)) {
                            swapCells(nxt, cur);
                        }
                    }
                }
            }
            if (dirs.contains("U")) {
                for (int r = row - 2; r >= 0; r--) {
                    Cell cur = nextState.getCellAt(r, col);
                    if (isMovable(cur)) {
                        Cell prev = nextState.getCellAt(r + 1, col);
                        if (isEmpty(prev)) {
                            swapCells(prev, cur);
                        }
                    }
                }
            }
            if (dirs.contains("D")) {
                int h = nextState.getHeight();
                for (int r = row + 2; r < h; r++) {
                    Cell cur = nextState.getCellAt(r, col);
                    if (isMovable(cur)) {
                        Cell nxt = nextState.getCellAt(r - 1, col);
                        if (isEmpty(nxt)) {
                            swapCells(nxt, cur);
                        }
                    }
                }
            }
        }
        return nextState;
    }

    private boolean isActorCell(Cell cell) {
        if (cell == null) return false;
        String t = cell.getType();
        return "push".equals(t) || "drag".equals(t);
    }

    private boolean isMovable(Cell cellValue) {
        if (cellValue == null) {
            return false;
        }
        String t = cellValue.getType();
        return t != null && !"empty".equals(t);
    }

    private boolean isEmpty(Cell cell) {
        if (cell == null) return false;
        String t = cell.getType();
        return t == null || "empty".equals(t);
    }

    public boolean isFinal() {
        int h = getHeight();
        int w = getWidth();
        for (int r = 0; r < h; r++) {
            for (int c = 0; c < w; c++) {
                Cell v = getCellAt(r, c);
                if (v != null && v.isTarget() && isEmpty(v)) {
                    return false;
                }
            }
        }
        return true;
    }

    private void swapCells(Cell a, Cell b) {
        String ta = a.getType();
        String mv = a.getMoveDirections();
        a.setType(b.getType());
        a.setMoveDirections(b.getMoveDirections());
        b.setType(ta);
        b.setMoveDirections(mv);
    }

    State move(String move) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}
