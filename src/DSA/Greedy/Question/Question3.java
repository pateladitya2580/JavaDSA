package DSA.Greedy.Question;

import java.util.Arrays;

//LeetCode 1710. Maximum Units on a Truck
public class Question3 {
    class Solution {
        public int maximumUnits(int[][] boxTypes, int truckSize) {
            int totalUnits = 0;
            Arrays.sort(boxTypes,(a,b)-> Integer.compare(b[1],a[1]));
            for(int j = 0;j<boxTypes.length;j++){

                int availableBoxes = boxTypes[j][0];
                int unitPerBox = boxTypes[j][1];
                int boxTaken = Math.min(availableBoxes,truckSize);
                totalUnits += boxTaken*unitPerBox;
                truckSize -= boxTaken;
                if(truckSize == 0) break;
            }
            return totalUnits;
        }
    }
    static void main(String[] args) {

    }
}
// ============================================================
// JAVA DSA NOTES: COMPARABLE VS COMPARATOR
// ============================================================


// 1. INTRODUCTION
//
// Java mein Comparable aur Comparator dono interfaces ka use
// objects ko compare karke sorting karne ke liye hota hai.
//
// Dono ka main purpose decide karna hai ki sorting ke time
// kaunsa element pehle aur kaunsa baad mein aayega.
//
// MAIN DIFFERENCE:
//
// Comparable  -> Comparison logic class ke andar define hota hai.
// Comparator  -> Comparison logic class ke bahar define hota hai.


// ============================================================
// 2. COMPARABLE INTERFACE
// ============================================================
//
// Comparable ek interface hai jo java.lang package mein available hai.
//
// Iska use tab karte hain jab hume apni class ke objects ke liye
// ek default/natural sorting order define karna ho.
//
// SYNTAX:
//
// class Student implements Comparable<Student> {
//
//     int rollNo;
//
//     public int compareTo(Student s) {
//         return Integer.compare(this.rollNo, s.rollNo);
//     }
// }
//
// EXPLANATION:
//
// 1. implements Comparable<Student> se Student class Comparable
//    interface implement karti hai.
//
// 2. compareTo(Student s) method override karna hota hai.
//
// 3. this current object ko represent karta hai.
//
// 4. s doosre object ko represent karta hai.
//
// 5. Integer.compare() dono roll numbers compare karta hai.
//
// COMPLETE EXAMPLE:
//
// import java.util.Arrays;
//
// class Student implements Comparable<Student> {
//
//     int rollNo;
//     String name;
//
//     Student(int rollNo, String name) {
//         this.rollNo = rollNo;
//         this.name = name;
//     }
//
//     @Override
//     public int compareTo(Student s) {
//         return Integer.compare(this.rollNo, s.rollNo);
//     }
// }
//
// public class Main {
//
//     public static void main(String[] args) {
//
//         Student[] arr = {
//             new Student(30, "A"),
//             new Student(10, "B"),
//             new Student(20, "C")
//         };
//
//         Arrays.sort(arr);
//
//         for (Student s : arr) {
//             System.out.println(s.rollNo + " " + s.name);
//         }
//     }
// }
//
// OUTPUT:
//
// 10 B
// 20 C
// 30 A
//
// IMPORTANT:
//
// Arrays.sort(arr) automatically compareTo() method ka use karta hai,
// kyunki Student class Comparable implement kar rahi hai.


// ============================================================
// 3. COMPARATOR INTERFACE
// ============================================================
//
// Comparator ek interface hai jo java.util package mein available hai.
//
// Iska use tab karte hain jab hume class ke bahar comparison
// logic define karna ho.
//
// Isse hum ek hi class ke objects ko different conditions
// ke according sort kar sakte hain.
//
// SYNTAX USING COMPARATOR:
//
// Arrays.sort(arr, new Comparator<Student>() {
//
//     @Override
//     public int compare(Student a, Student b) {
//         return Integer.compare(a.rollNo, b.rollNo);
//     }
// });
//
// EXPLANATION:
//
// 1. Comparator alag comparison rule provide karta hai.
//
// 2. compare(Student a, Student b) do objects receive karta hai.
//
// 3. a aur b ko compare karke result return karta hai.
//
// 4. Arrays.sort() Comparator ke according array sort karta hai.
//
// SAME COMPARATOR USING LAMBDA EXPRESSION:
//
// Arrays.sort(arr, (a, b) ->
//     Integer.compare(a.rollNo, b.rollNo)
// );
//
// LAMBDA EXPLANATION:
//
// Arrays.sort()       -> Sorting method.
// (a, b)              -> Two elements to compare.
// ->                  -> Lambda operator.
// Integer.compare()   -> Comparison logic.
//
// Pura lambda expression Comparator ka implementation hai.


// ============================================================
// 4. COMPARABLE VS COMPARATOR
// ============================================================
//
// Comparable:
//
// 1. java.lang package.
// 2. compareTo() method.
// 3. Class khud implement karti hai.
// 4. Natural/default ordering.
// 5. Arrays.sort(arr).
// 6. Generally one default sorting order.
//
// Comparator:
//
// 1. java.util package.
// 2. compare() method.
// 3. Separate comparison rule.
// 4. Custom ordering.
// 5. Arrays.sort(arr, comparator).
// 6. Multiple sorting orders possible.


// ============================================================
// 5. UNDERSTANDING RETURN VALUES
// ============================================================
//
// Dono interfaces ke comparison methods integer return karte hain.
//
// RETURN VALUE MEANING:
//
// Negative -> First element comes before second.
// Zero     -> Both elements are equal for comparison.
// Positive -> First element comes after second.
//
// EXAMPLE:
//
// Integer.compare(10, 20);  // Negative
// Integer.compare(20, 10);  // Positive
// Integer.compare(10, 10);  // Zero
//
// ASCENDING ORDER:
//
// Integer.compare(a, b);
//
// Example: 10, 20, 30, 40
//
// DESCENDING ORDER:
//
// Integer.compare(b, a);
//
// Example: 40, 30, 20, 10
//
// IMPORTANT:
//
// Comparable aur Comparator dono mein return value ka meaning same hai.


// ============================================================
// 6. LAMBDA EXPRESSION WITH COMPARATOR
// ============================================================
//
// Lambda expression ka use karke Comparator ko short form mein
// likh sakte hain.
//
// WITHOUT LAMBDA:
//
// Arrays.sort(arr, new Comparator<Integer>() {
//
//     @Override
//     public int compare(Integer a, Integer b) {
//         return Integer.compare(a, b);
//     }
// });
//
// WITH LAMBDA:
//
// Arrays.sort(arr, (a, b) ->
//     Integer.compare(a, b)
// );
//
// Dono ka result same hai.
//
// Comparator ek Functional Interface hai, kyunki ismein ek
// abstract method compare() hota hai.
//
// Isi wajah se Lambda Expression use kar sakte hain.


// ============================================================
// 7. FRACTIONAL KNAPSACK EXAMPLE
// ============================================================
//
// Fractional Knapsack mein hume profit/weight ratio ke
// descending order mein items sort karne hote hain.
//
// APPROACH 1: COMPARABLE
//
// class Item implements Comparable<Item> {
//
//     int profit, weight;
//
//     Item(int profit, int weight) {
//         this.profit = profit;
//         this.weight = weight;
//     }
//
//     @Override
//     public int compareTo(Item other) {
//
//         double r1 = (double) this.profit / this.weight;
//         double r2 = (double) other.profit / other.weight;
//
//         return Double.compare(r2, r1);
//     }
// }
//
// SORTING:
//
// Arrays.sort(arr);
//
// APPROACH 2: COMPARATOR + LAMBDA
//
// Arrays.sort(arr, (a, b) -> {
//
//     double r1 = (double) a.profit / a.weight;
//     double r2 = (double) b.profit / b.weight;
//
//     return Double.compare(r2, r1);
// });
//
// Dono approaches same descending sorting perform karengi.


// ============================================================
// 8. LEETCODE 1710 - MAXIMUM UNITS ON A TRUCK
// ============================================================
//
// Yahan input ek 2D integer array hai.
//
// int[][] boxTypes = {
//     {3, 5},
//     {2, 10},
//     {4, 2}
// };
//
// box[0] -> Number of boxes.
// box[1] -> Units per box.
//
// Hume units per box ke descending order mein sorting karni hai.
//
// COMPARATOR + LAMBDA:
//
// Arrays.sort(boxTypes, (a, b) ->
//     Integer.compare(b[1], a[1])
// );
//
// SORTED ARRAY:
//
// [[2, 10], [3, 5], [4, 2]]
//
// WHY COMPARATOR?
//
// int[][] ek array of integer arrays hai.
//
// Hum int[] mein apna Comparable implement nahi kar sakte,
// kyunki int[] Java ki built-in array type hai.
//
// Isliye external Comparator provide karte hain.


// ============================================================
// 9. INTEGER.COMPARE() VS DIRECT SUBTRACTION
// ============================================================
//
// Comparison ke liye ye bhi likh sakte hain:
//
// return a - b;
//
// Lekin ye approach integer overflow ka risk rakh sakti hai.
//
// RECOMMENDED:
//
// return Integer.compare(a, b);
//
// Similarly:
//
// return Double.compare(a, b);
//
// Floating-point values ke comparison ke liye Double.compare()
// use kar sakte hain.


// ============================================================
// 10. WHEN TO USE WHAT?
// ============================================================
//
// USE COMPARABLE WHEN:
//
// 1. Class ka ek default sorting order define karna ho.
//
// 2. Comparison logic class ke andar rakhna ho.
//
// 3. Example: Student objects ko default roll number ke
//    according sort karna.
//
// USE COMPARATOR WHEN:
//
// 1. Multiple sorting conditions chahiye.
//
// 2. Existing class modify nahi kar sakte.
//
// 3. Sorting ka rule externally provide karna ho.
//
// 4. Example: Students ko marks, name ya roll number ke
//    according sort karna.


// ============================================================
// 11. QUICK REVISION
// ============================================================
//
// COMPARABLE:
//
// class Student implements Comparable<Student> {
//
//     public int compareTo(Student s) {
//         return Integer.compare(this.rollNo, s.rollNo);
//     }
// }
//
// Arrays.sort(arr);
//
// COMPARATOR USING LAMBDA:
//
// Arrays.sort(arr, (a, b) ->
//     Integer.compare(a.rollNo, b.rollNo)
// );
//
// REMEMBER:
//
// 1. Comparable = compareTo().
//
// 2. Comparator = compare().
//
// 3. Lambda = Short syntax for implementing a functional interface.
//
// 4. Negative = First element comes before second.
//
// 5. Zero = Equal for comparison.
//
// 6. Positive = First element comes after second.
//
// 7. Integer.compare(a, b) = Ascending order.
//
// 8. Integer.compare(b, a) = Descending order.
//
// 9. Comparable and Comparator both can be used for custom
//    object sorting.
//
// 10. Comparator is useful when different sorting rules
//     are required.
//
// FINAL CONCEPT:
//
// Comparable mein class apna comparison rule define karti hai,
// jabki Comparator mein hum sorting ke waqt comparison rule
// provide karte hain.

