public class Pen {

    private boolean capped = true;
    private Color color = Color.RED;

    public Pen() {
    }

    public Pen(Color color) {
        this.color = color;
    }

    public String draw() {
        if (capped) {
            return "";
        }
        return "Drawing " + color.toString();
    }

    public void capOff() {
        capped = false;
    }

    public void capOn() {
        capped = true;
    }

    public void changeColor(Color color) {
        this.color = color;
    }

    public enum Color {
        RED("red"), GREEN("green"), BLUE("blue");
        private final String color;
        Color(String color) { this.color = color; };
        @Override public String toString() { return color; }
    }



}