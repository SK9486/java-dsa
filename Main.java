import java.util.*;

import javax.print.DocFlavor.READER;

class Main {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int m = sc.nextInt();
      int[] inps = new int[n];
      for (int i = 0; i < n; i++) {
         inps[i] = sc.nextInt();
      }
      System.out.println("Input : ");
      System.out.println(Arrays.toString(inps));
      int[] segmentTree = segmentTreeGenerator(inps, n);
      int size = segmentTree.length / 2;
      int node = 1;
      int nl = 0;
      int nr = size - 1;
      while (m > 0) {
         int ql = sc.nextInt();
         int qr = sc.nextInt();
         // for zero based boudaries
         int ans = find(segmentTree, node, nl, nr, --ql, --qr);
         System.out.println("ans : " + ans);
         m--;
      }
   }

   public static int find(int[] tree, int node, int nl, int nr, int ql, int qr) {
      if (nr < ql || nl > qr) {
         // no overlap => infinite
         return Integer.MAX_VALUE;
      } else if (nl >= ql && nr <= qr) {
         // fully overlap => node value
         return tree[node];
      } else {
         // splited up into childs
         int mid = (nl + nr) / 2;
         int left = find(tree, 2 * node, nl, mid, ql, qr);
         int rght = find(tree, 2 * node + 1, mid + 1, nr, ql, qr);
         return Math.min(left, rght);
      }

   }

   public static int[] segmentTreeGenerator(int[] inps, int n) {
      int m = 1;
      while (m < n) {
         m *= 2;
      }
      System.out.println("m : " + m);
      int[] segmentTree = new int[2 * m];
      Arrays.fill(segmentTree, Integer.MAX_VALUE);
      // filling the last leaf values
      for (int i = 0; i < n; i++) {
         segmentTree[m + i] = inps[i];
      }
      // remaing values filling up using the leaf values
      for (int i = m - 1; i > 0; i--) {
         int left = segmentTree[2 * i];
         int rght = segmentTree[2 * i + 1];
         segmentTree[i] = Math.min(left, rght);
      }
      System.out.println("segmentTree : ");
      System.out.println(Arrays.toString(segmentTree));
      System.out.println("m : " + m);
      return segmentTree;
   }

}