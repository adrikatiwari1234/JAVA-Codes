
// import java.util.ArrayList;
// import java.util.Collections;
// public class ArrayLists {
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();

//         //add elements
        // list.add(0);
        // list.add(1);
        // list.add(9);
        // list.add(2);
        // list.add(7);
        // System.out.println(list);

//         //get elements
//         int element = list.get(2);
//         System.out.println(element);


//         //add element in between
//         list.add(1,4);
//         System.out.println(list);

//         //set elemnt
//         list.set(0,5);
//         System.out.println(list);
        
//         //delete element
//         list.remove(3);
//         System.out.println(list);
        
//         //size
//         int size = list.size();
//         System.out.println(size);
        
        //loops
        // for (int i = 0; i < list.size(); i++) {
        //     System.out.println(list.get(i));
        // }
        // System.out.println();
        
//         //sorting
//         Collections.sort(list);
//         System.out.println(list);

//     }
// }


// import java.util.ArrayList;
// public class ArrayLists{
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(2);
//         list.add(8);
//         list.add(3);
//         list.add(5);
//         list.add(1);
//         System.out.println(list);

//         //reverse of an arraylist
//         for(int i = list.size()-1; i >= 0; i--){
//             System.out.print(list.get(i)+" ");
//         }
//     }
// }


// import java.util.ArrayList;
// public class ArrayLists{
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(2);
//         list.add(5);
//         list.add(9);
//         list.add(6);
//         list.add(8);
//         System.out.println(list);
//         //to find max element in arraylist
//         int max = Integer.MIN_VALUE;

//         for(int i = 0; i < list.size(); i++){
//             // if(max < list.get(i)){
//             //     max = list.get(i);
//             // }
//             max = Math.max(max , list.get(i));
//         }
//         System.out.println("maximum element is: " +max);
       
//     }
// }


// import java.util.ArrayList;
// public class ArrayLists{
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(8);
//         list.add(5);
//         list.add(1);
//         list.add(6);
//         list.add(3);
//         System.out.println(list);

//         //SWAPPING OF TWO ELEMENTS
//         int idx1 = 1;
//         int idx2 = 3;

//         int temp = list.get(idx1);
//        list.set(idx1 , list.get(idx2));
//        list.set(idx2 , temp);
//        System.out.println(list);

//     }
// }


// import java.util.ArrayList;
// import java.util.Collections;
// public class ArrayLists{
//     public static void main(String[] args) {
//         ArrayList<Integer> list = new ArrayList<>();

//         list.add(0);
//         list.add(6);
//         list.add(3);
//         list.add(8);
//         list.add(1);
//         System.out.println(list);
        
// //         //SORTING
// //         Collections.sort(list);  //ASCENDING ORDER
// //         System.out.println(list);

//             Collections.sort(list , Collections.reverseOrder());  //DESCENDING ORDER
//             System.out.println(list);

//     }
// }

