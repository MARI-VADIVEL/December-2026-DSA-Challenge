import java.util.*;

class PropertyTest {
    static void check(boolean ok) {
        if (!ok) throw new AssertionError("insertion order and key preservation");
    }

    public static void main(String[] args) {
        Solution s = new Solution();
        List<Integer> keys=new ArrayList<>();
        for (int i=1; i<=40; i++) keys.add(i);
        Collections.shuffle(keys,new Random(31));
        TreeNode root=null;
        TreeSet<Integer> seen=new TreeSet<>();
        for (int key:keys) {
            root=s.insertIntoBST(root,key);
            seen.add(key);
            Iterator<Integer> it=seen.iterator();
            Deque<TreeNode> stack=new ArrayDeque<>();
            TreeNode p=root;
            while (p!=null || !stack.isEmpty()) {
                while (p!=null) { stack.push(p); p=p.left; }
                p=stack.pop();
                check(it.hasNext() && it.next()==p.val);
                p=p.right;
            }
            check(!it.hasNext());
        }
    }
}
