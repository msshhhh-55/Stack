public class Main {
    public static void main(String[] args) {
    ArrayStack<Integer> stack = new ArrayStack<Integer>(4);

    System.out.println(stack.IsEmpty());
    stack.push(1);
    stack.push(2);
    stack.push(3);
    System.out.println(stack.size());
    stack.push(4);
    System.out.println(stack.size());
    stack.push(5);
    System.out.println(stack.ShrinkisNeeded());
    stack.push(6);
    stack.push(7);
    stack.push(8);
    System.out.println(stack.pop());
    System.out.println(stack.IsEmpty());
    stack.push(100);
    System.out.println(stack.toString());
    System.out.println(stack.ShrinkisNeeded());
    System.out.println(stack.peek());
    stack.clear();
    System.out.println(stack.size());
    System.out.println(stack.IsEmpty());

}
}
