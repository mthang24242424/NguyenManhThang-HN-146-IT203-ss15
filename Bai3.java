import java.util.Stack;

public class Bai3 {
    static class MedicationProcessChecker{
        private Stack<String> stack = new Stack<>();

        public boolean checkProcess(String[] actions){
            for(String action: actions){
                if(action.equalsIgnoreCase("PUSH")){
                    stack.push(action);
                }else if (action.equalsIgnoreCase("POP")){
                    if(stack.isEmpty()){
                        return false;
                    }
                    stack.pop();
                }
            }
            return stack.isEmpty();
        }
        public void reset(){
            stack.clear();
        }
    }
    static void main() {
        MedicationProcessChecker checker = new MedicationProcessChecker();
        String[] actions1 = {"PUSH", "PUSH", "POP", "POP"};
        String[] actions2 = {"PUSH", "POP", "POP"};
        String[] actions3 = {"PUSH", "PUSH", "POP"};

        System.out.println("Ca trực 1 " + checker.checkProcess(actions1));
        checker.reset();

        System.out.println("Ca trực 2 " + checker.checkProcess(actions2));
        checker.reset();

        System.out.println("Ca trực 3 " + checker.checkProcess(actions3));
    }
}
