import java.util.*;

public class Main {
   public static void main(String[] args) {
      // inputs
      Scanner sc = new Scanner(System.in);
      int r = sc.nextInt();
      int c = sc.nextInt();
      int q = sc.nextInt();

      // intialisation and value propagation

      HashMap<Integer, ArrayList<Integer>> mapRows = new HashMap<>();
      HashMap<Integer, ArrayList<Integer>> mapCols = new HashMap<>();

      // System.out.println("row : ");
      // System.out.println(row);
      // System.out.println("col : ");
      // System.out.println(col);

      // !IMP 1 based index mapping key

      for (int i = 1; i <= r; i++) {
         ArrayList<Integer> row = new ArrayList<>();
         for (int j = 1; j <= c; j++) {
            row.add(j);
         }
         mapRows.put(i, row);
      }

      for (int i = 1; i <= c; i++) {
         ArrayList<Integer> col = new ArrayList<>();
         for (int j = 1; j <= r; j++) {
            col.add(j);
         }
         mapCols.put(i, col);
      }
      System.out.println("row map");
      mapPrinter(mapRows);
      System.out.println("col map");
      mapPrinter(mapCols);

      // qury inputing

      while (q >= 0) {
         if (q == 0) {
            System.out.println("Final : ");
            mapPrinter(mapCols);
            mapPrinter(mapRows);
         } else {
            int inpR = sc.nextInt();
            int inpC = sc.nextInt();
            System.out.println("query : " + inpR + "   " + inpC);
            crossExplosion(mapRows, mapCols, inpR, inpC, r, c);
         }

         q--;
         // break;
      }

   }

   public static void mapPrinter(HashMap<Integer, ArrayList<Integer>> map) {
      for (int key : map.keySet()) {
         System.out.println("key : " + key);
         System.out.println(map.get(key));
      }
   }

   public static void crossExplosion(HashMap<Integer, ArrayList<Integer>> mapRows,
         HashMap<Integer, ArrayList<Integer>> mapCols, int inpR, int inpC, int nRow, int nCol) {
      {
         int rowKey = inpR;
         int colKey = inpC;
         int rowVal = inpC;
         int colVal = inpR;
         System.out.println("row " + rowKey + " : " + rowVal);
         System.out.println("col " + colKey + " : " + colVal);

         // checing walls
         System.out.println("row LB : ");
         ArrayList<Integer> rowMapVal = mapRows.get(rowKey);
         System.out.println(rowMapVal);
         int rowLBidx = LowerBoundBS(rowMapVal, rowVal);
         System.out.println("rowLBidx : " + rowLBidx);

         System.out.println("col LB : ");
         ArrayList<Integer> colMapVal = mapCols.get(colKey);
         int colLBidx = LowerBoundBS(colMapVal, colVal);
         System.out.println(colMapVal);
         System.out.println("colBidx : " + colLBidx);

         // if wall exists
         // checking if the lb idx inside the arr => if val exits or not in the value map
         if (rowLBidx >= 0 && rowLBidx < nCol || colLBidx >= 0 && colLBidx < nRow) {
            if (rowLBidx >= 0 && rowLBidx < nCol && rowMapVal.get(rowLBidx) == rowVal) {
               int removedRowValue = rowMapVal.get(rowLBidx);
               rowMapVal.remove(rowLBidx);
            } else if (colLBidx >= 0 && colLBidx < nRow && colMapVal.get(colLBidx) == colVal) {
               int removedColValue = colMapVal.get(colLBidx);
               colMapVal.remove(colLBidx);
            } else {
               System.out.println("wall does not exists");
               // remove the walls nearby left right top bottom
               // bottom
               int bottomIdx = colLBidx;
               int rightIdx = rowLBidx;
               int topIdx = colLBidx - 1;
               int leftIdx = rowLBidx - 1;

               if (bottomIdx >= 0 && bottomIdx < colMapVal.size()) {
                  colMapVal.remove(bottomIdx);
               }
               if (topIdx >= 0 && topIdx < colMapVal.size()) {
                  colMapVal.remove(topIdx);
               }
               if (rightIdx >= 0 && rightIdx < rowMapVal.size()) {
                  rowMapVal.remove(rightIdx);
               }
               if (leftIdx >= 0 && leftIdx < rowMapVal.size()) {
                  rowMapVal.remove(leftIdx);
               }
            }
         }
      }
   }

   public static int LowerBoundBS(ArrayList<Integer> arr, int tar) {
      System.out.println(arr);
      int st = -1;
      int ed = arr.size();
      int mid = st + (ed - st) / 2;
      while (st + 1 < ed) {
         mid = st + (ed - st) / 2;
         int midEle = arr.get(mid);
         if (tar <= midEle) {
            ed = mid;
         } else {
            st = mid;
         }
      }
      return ed;
   }
}