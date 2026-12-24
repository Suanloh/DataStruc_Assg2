public class ExpressionTreeDemo{
    public static void main(String []args){
        
        String postfix1 = " 3 4 + x 2 - * ";
        ExpressionTree tree1 = new ExpressionTree(postfix1);
        String[] varName1 = {"x"};
        double[] varValue1 = {5.0};

        System.out.println("\nThe postfix input is 3 4 + x 2 - *, \nwith x = 5.0.\n");
        System.out.println("Original infix: "+ tree1.infixTraversal());
        System.out.println("Prefix: "+tree1.prefixTraversal());
        System.out.println("Postfix is (same with input): "+ tree1.postfixTraversal());

        double result1= tree1.evaluate(varName1, varValue1);
        System.out.println("Final result: "+result1);

        //Simplified infix: (7 * (x - 2))
        ExpressionTree simpTree = tree1.simplify();
        System.out.println("Simplified infix: "+simpTree.infixTraversal());
        double simpResult = simpTree.evaluate(varName1, varValue1);
        System.out.println("Simplified value "+ simpResult);

        //Equivalent numeric formatting, such as 7 or 7.0, is accepted or not?
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Checking equivalent numeric formatting");
        String postfix2 = " -3 4 + test1 test2 - * ";
        ExpressionTree tree2 = new ExpressionTree(postfix2);
        String[] varName2 = {"test1", "test2"};
        double[] varValue2 = {5.0 , 2}; 

        System.out.println("\nThe postfix input is -3 4 + test1 test2 - *, \nwith test1 = 5.0 \t test2 = 2\n");
        System.out.println("Original infix: "+ tree2.infixTraversal());
        System.out.println("Prefix: "+tree2.prefixTraversal());
        System.out.println("Postfix is (same with input): "+ tree2.postfixTraversal());

        double result2= tree2.evaluate(varName2, varValue2);
        System.out.println("Final result: "+result2);

        //Simplified infix: (7 * (x - 2))
        ExpressionTree simpTree2 = tree2.simplify();
        System.out.println("Simplified infix: "+simpTree2.infixTraversal());
        double simpResultTest = simpTree2.evaluate(varName2, varValue2);
        System.out.println("Simplified value "+ simpResultTest);

        //Invalid expression testing
        System.out.println("\n-----------------------------------------------------");
        System.out.println("Checking equivalent numeric formatting");
        String []invalidInput={"", 
            "3 4 5 +" , "3 4 ^", "3 0 /" //no wrong input, exponential, division with 0
            ,"3 +", };      // put this at last cuz will broke the invalid test loop
        
        for (String badinput: invalidInput){
            try {
                System.out.println("Testing input: \"" + badinput + "\"");
                ExpressionTree badTree = new ExpressionTree(badinput);
                badTree.evaluate(varName1, varValue1);

            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println(" Caught expected exception: " + e.getMessage());
            }
        }
    }

    
}