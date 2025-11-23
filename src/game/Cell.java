package game;

public class Cell {
    private String type; // "push", "drag", "empty", "stone"
    private boolean target;
    private String moveDirections; // combination of 'L','R','U','D' or null

    public Cell(String type, boolean target, String moveDirections) {
        this.type = type;
        this.target = target;
        this.moveDirections = moveDirections;
    }

    public Cell(String encoded) {
        this.target = encoded.contains("T");
        String[] parts = encoded.split("_", 2);
        String prefix = parts[0];
        String resolvedType = "empty";
        for (int i = 0; i < prefix.length(); i++) {
            char ch = Character.toUpperCase(prefix.charAt(i));
            if (ch == 'P') { resolvedType = "push"; break; }
            if (ch == 'D') { resolvedType = "drag"; break; }
            if (ch == 'S') { resolvedType = "stone"; break; }
            if (ch == 'E') { resolvedType = "empty"; break; }
        }
        this.type = resolvedType;
        if (parts.length > 1 && parts[1] != null && !parts[1].isEmpty()) {
            this.moveDirections = parts[1].toUpperCase();
        }
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public boolean isTarget() {
        return target;
    }

    public void setTarget(boolean target) {
        this.target = target;
    }

    public String getMoveDirections() {
        return moveDirections;
    }

    public void setMoveDirections(String moveDirections) {
        this.moveDirections = moveDirections;
    }
}

