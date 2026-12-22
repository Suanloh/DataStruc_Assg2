public class Node {
    private double value;
    private String variable;
    private String operator;
    private Node left;
    private Node right;

    // Constructors
    public Node() {}

    public Node(double value) {
        this.value = value; // Create a value leaf (eg. 3, 2.5), child is null
    }

    public Node(String variable) {
        this.variable = variable; // Create a variable leaf (eg. x), child is null
    }

    public Node(String operator, Node left, Node right) {
        this.operator = operator; // Create an operator node (eg. +, -, *, /)
        this.left = left;
        this.right = right;
    }

    public boolean isLeaf() {
        return (left == null && right == null); // if both children are null, then it is a leaf node
    }

    public Node getLeft() {
        return left;
    }

    public Node getRight() {
        return right;
    }

    public void setLeft(Node left) {
        this.left = left;
    }

    public void setRight(Node right) {
        this.right = right;
    }

    public double getValue() {
        return value;
    }

    public String getVariable() {
        return variable;
    }

    public String getOperator() {
        return operator;
    }

    public boolean isNumber() {
        // Works when value is 0.0
        return this.variable == null && this.operator == null;
    }

    public boolean isVariable() {
        return this.variable != null;
    }

    public boolean isOperator() {
        return this.operator != null;
    }
}