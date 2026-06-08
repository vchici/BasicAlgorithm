import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

class BinaryTreeTraversal {
    /**
     * 递归，平均空间复杂度O(logn)，最坏情况O(n)，树退化成链表
     * 每层调用都要占用栈空间，树深了会栈溢出
     * @param root
     */
    public static void preOrder(TreeNode root) {
        if (root == null) return;
        System.out.println(root.val);
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void inOrder(TreeNode root) {
        if (root == null) return;
        inOrder(root.left);
        System.out.println(root.val);
        inOrder(root.right);
    }
    public static void postOrder(TreeNode root) {
        if (root == null) return;
        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.val);
    }
    public static void main(String[] args) {
        /*
         * 构建如下二叉树:
         *        1
         *       / \
         *      2   3
         *     / \
         *    4   5
         */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println("--- 二叉树递归遍历结果 ---");
        
        System.out.print("前序遍历: \n");
        preOrder(root); 
        // 结果说明：先看根1，再进左边看2，再进左边看4，回溯看5，最后回溯看右边3
        
        System.out.print("\n中序遍历: \n");
        inOrder(root);  
        // 结果说明：一路向左到底找到4，回根2，再看右5，最后回大根1，看右3
        
        System.out.print("\n后序遍历: \n");
        postOrder(root); 
        // 结果说明：左右孩子都看完了，才打印自己
        System.out.println("\n-----------------------");
    }
}

class IterativeTraversal {
    public static void preOrder(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.offerFirst(root);
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pollFirst();
            System.out.println(cur.val + " ");
            if(cur.right != null) stack.offerFirst(cur.right);
            if(cur.left != null) stack.offerFirst(cur.left);
        }
    }
    public static void inOrder(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode cur = root;
        while (cur != null || !stack.isEmpty()) {
            while (cur != null) {
                stack.offerFirst(cur);
                cur = cur.left;
            }
            cur = stack.pollFirst();
            System.out.println(cur.val + " ");
            cur = cur.right;
        }
    }
    public static void levelOrder(TreeNode root) {
        if (root == null) return;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while (!queue.isEmpty()) {
            TreeNode cur = queue.poll();
            System.out.println(cur.val + " ");
            if (cur.left != null) queue.offer(cur.left);
            if (cur.right != null) queue.offer(cur.right);
        }
    }
    // 左 右 根 -> 根 右 左
    public static void postOrderDualStack(TreeNode root) {
        if (root == null) return;
        Deque<TreeNode> s1 = new ArrayDeque<>();
        Deque<TreeNode> s2 = new ArrayDeque<>(); // 结果栈
        s1.offerFirst(root);
        while (!s1.isEmpty()) {
            TreeNode node = s1.pollFirst();
            s2.offerFirst(node);
            if(node.left != null) s1.offerFirst(node.left);
            if(node.right != null) s1.offerFirst(node.right);
        }
        while (!s2.isEmpty()) {
            System.out.print(s2.pop().val + " ");
        }
    }
    public static void main(String[] args) {
        /*
         * 构建如下二叉树:
         *        1
         *       / \
         *      2   3
         *     / \
         *    4   5
         */
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        System.out.println("--- 二叉树迭代遍历结果 ---");
        System.out.print("迭代前序: \n"); preOrder(root);
        System.out.print("\n迭代中序: \n"); inOrder(root);
        System.out.print("\n层序遍历: \n"); levelOrder(root);
        System.out.print("\n后序遍历: \n"); postOrderDualStack(root);
        System.out.println("\n-----------------------");
    }
}
public class tree {
    
}
