import java.util.Stack;

public class ExpressionTree {
    private Node root;
    private ExpressionTree(Node root) {
        if (root == null) {
            throw new IllegalArgumentException("Tree Root can't be null");
        }
        this.root = root;
    }

    public ExpressionTree(String postfix){
        this.root = buildTree(postfix); //our input is as Postfix Expression
    }

    
    private boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }
    private boolean isNumber(String token) {
        try {
            double number = Double.parseDouble(token);
            return Double.isFinite(number); // Check if the number is finite (not NaN or Infinity)
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isValidVariable(String token) {
    return token.matches("[a-zA-Z_][a-zA-Z0-9_]*");
}

    private Node buildTree(String postfix){
        if (postfix == null || postfix.isEmpty()) {
            throw new IllegalArgumentException("Postfix expression can't be null or empty");
        }
        String[] token = postfix.trim().split("\\s+"); // \\s+ here is to remove empty space, include "double space & tab"
        Stack<Node> stack = new Stack<>();

        for (String t : token) {
            if (isOperator(t)) { //if the node/token is operator, pop the right and left child from stack

                if (stack.size() < 2) {
                    throw new IllegalArgumentException("Invalid postfix expression: not enough operands for operator '" + t + "'.");
                }

                Node right = stack.pop();
                Node left = stack.pop();

                Node operatorNode = new Node(t, left, right);
                stack.push(operatorNode);}
                
            else if (isNumber(t)) {
                Node numberNode = new Node(Double.parseDouble(t));
                stack.push(numberNode);}

            else if (isValidVariable(t)) {
                Node variableNode = new Node(t);
                stack.push(variableNode);}

            else {
                throw new IllegalArgumentException("Invalid token in postfix expression: " + t);
            };
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression " + stack.size() +
            " operand remain. Expected exactly one final operand (the root of the expression tree).");
        }
        return stack.pop();
    }

// C: Recursive evaluation/simplification (40 marks)
// Evaluation
    public double evaluate(String[] varName, double[] varValues) {
        if (varName == null||varValues == null || varName.length !=varValues.length)
            throw new IllegalArgumentException("Variable names & values arrays must be non-null and the same length.");

        StringBuilder step = new StringBuilder(); //I use stringbuilder here for efficiency
        double resultEva = evaluateHelper(root, varName, varValues, step);
        if (step.length() > 0) 
            System.out.println("Evaluation: "+step.toString());

        return resultEva;
    }

    private double lookupVariable(String name, String[] varName, double[] varValues) {
        for (int i = 0; i < varName.length; i++) {
            if (name.equals(varName[i])) {
                return varValues[i];
            }
        }
        throw new IllegalArgumentException("Missing value for variable: '" + name + "'.");
    }

    private double applyOperator(String op, double left, double right) {
        switch (op) {
            case "+":
                return left + right;
            case "-":
                return left - right;
            case "*":
                return left * right;
            case "/":
                if (right == 0.0) throw new ArithmeticException("Division by zero.");
                return left / right;
            default:
                throw new IllegalArgumentException("Unknown operator: " + op);
        }
    }
    private String formatNum(double val) {
        if (val == Math.rint(val)) { //round the value eg from 5.0 to 5
            return String.valueOf((long) val);
        }
        return String.valueOf(val);
    }


private double evaluateHelper(Node node, String[] varName, double[] varValues, StringBuilder step){
    if (node == null) 
        throw new IllegalStateException("Tree is empty.");

    if (node.isNumber())
        return node.getValue();

    if (node.isVariable()) 
        return lookupVariable(node.getVariable(), varName, varValues);
        
    double leftVal = evaluateHelper(node.getLeft(), varName, varValues, step);
    double rightVal = evaluateHelper(node.getRight(), varName, varValues, step);
    double result = applyOperator(node.getOperator(), leftVal, rightVal);

    if (step.length() > 0) step.append("; ");
        step.append(formatNum(leftVal)) //1
             .append(" ")
             .append(node.getOperator()) //+
             .append(" ")
             .append(formatNum(rightVal)) //2
             .append(" = ")               //=
             .append(formatNum(result));  // 3

    return result;
}

//Simplification
    public ExpressionTree simplify() {
        Node simplifiedRoot = simplifyHelper(root);
        return new ExpressionTree(simplifiedRoot);
    }
    private Node simplifyHelper(Node node) {    
        if (node ==null || node.isLeaf())
            return cloneNode(node);

        Node leftSimp = simplifyHelper(node.getLeft());
        Node rightSimp = simplifyHelper(node.getRight());
        if (leftSimp.isNumber() && rightSimp.isNumber()){
            double foldup = applyOperator(node.getOperator(), leftSimp.getValue(), rightSimp.getValue());
            return new Node(foldup); //simplified subtree
        }
        return new Node(node.getOperator(), leftSimp, rightSimp); //no change
    }

    private Node cloneNode(Node node) {
        if (node == null) return null;
        if (node.isNumber()) return new Node(node.getValue());
        if (node.isVariable()) return new Node(node.getVariable());
        return new Node(node.getOperator(), cloneNode(node.getLeft()), cloneNode(node.getRight()));
    }

//D. Tree traversals
    private String nodeLabel(Node node) {
        if (node.isNumber()) 
            return formatNum(node.getValue());
        else if (node.isVariable()) 
            return node.getVariable();
        else 
            return node.getOperator();
    }

    public String prefixTraversal() {
        StringBuilder sb = new StringBuilder();
        prefixHelper(root, sb);
        return sb.toString().trim();
    }

    private void prefixHelper(Node node, StringBuilder sb) {
        if (node == null) return;
        // operator, left, right
        sb.append(nodeLabel(node)).append(" ");
        prefixHelper(node.getLeft(), sb);
        prefixHelper(node.getRight(), sb);
    }

    public String postfixTraversal() {
        StringBuilder sb = new StringBuilder();
        postfixHelper(root, sb);
        return sb.toString().trim();
    }
    private void postfixHelper(Node node, StringBuilder sb) {

        //left, right, operator
        if (node == null) return;
        postfixHelper(node.getLeft(), sb);
        postfixHelper(node.getRight(), sb);
        sb.append(nodeLabel(node)).append(" ");
    }

    public String infixTraversal() {
        StringBuilder sb = new StringBuilder();
        infixHelper(root, sb);
        return sb.toString();
    }

    private void infixHelper(Node node, StringBuilder sb) {
        if (node == null) return;
        if (node.isLeaf()) 
            sb.append(nodeLabel(node));
        else {          // (left operator right) 
            sb.append("(");
            infixHelper(node.getLeft(), sb);
            sb.append(" ").append(node.getOperator()).append(" ");
            infixHelper(node.getRight(), sb);
            sb.append(")");
        }
    }
}
