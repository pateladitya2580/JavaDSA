package DSA.Bit_Manupulation;

/*
 * ============================================================
 *                    BIT MANIPULATION
 *                    COMPLETE JAVA NOTES
 * ============================================================
 *
 * Bit Manipulation ka matlab hai:
 * Numbers ke individual bits (0 aur 1) par operations perform karna.
 *
 * Computer internally data ko binary form mein represent karta hai.
 *
 * Example:
 * Decimal 5 = Binary 101
 *
 * Is topic mein hum seekhenge:
 *
 * 1. Decimal and Binary Conversion
 * 2. Bits, Bytes and Java Data Types
 * 3. Bitwise Operators
 * 4. AND Operator (&)
 * 5. OR Operator (|)
 * 6. XOR Operator (^)
 * 7. 1's and 2's Complement
 * 8. NOT Operator (~)
 * 9. Left Shift and Right Shift
 * 10. Swap using XOR
 * 11. Single Number Problem
 * 12. Bitmasking
 *
 * ============================================================
 */


/*
 * ============================================================
 * 1. NUMBER SYSTEM: BINARY AND DECIMAL
 * ============================================================
 *
 * DECIMAL:
 * - Base 10 number system.
 * - Digits: 0 to 9.
 *
 * BINARY:
 * - Base 2 number system.
 * - Digits: Only 0 and 1.
 *
 * Computer internally binary representation use karta hai.
 */


/*
 * ------------------------------------------------------------
 * 1.1 DECIMAL TO BINARY CONVERSION
 * ------------------------------------------------------------
 *
 * Decimal number ko binary mein convert karne ke liye:
 *
 * Step 1: Number ko repeatedly 2 se divide karo.
 * Step 2: Har division ka remainder note karo.
 * Step 3: Remainders ko bottom-to-top read karo.
 *
 * Example:
 *
 * Decimal = 7
 *
 * 7 / 2 = 3  remainder 1
 * 3 / 2 = 1  remainder 1
 * 1 / 2 = 0  remainder 1
 *
 * Bottom-to-top:
 *
 * Binary = 111
 *
 * Therefore:
 * 7 (Decimal) = 111 (Binary)
 *
 *
 * Another Example:
 *
 * Decimal = 10
 *
 * 10 / 2 = 5  remainder 0
 *  5 / 2 = 2  remainder 1
 *  2 / 2 = 1  remainder 0
 *  1 / 2 = 0  remainder 1
 *
 * Binary = 1010
 *
 * Therefore:
 * 10 (Decimal) = 1010 (Binary)
 */


/*
 * ------------------------------------------------------------
 * 1.2 BINARY TO DECIMAL CONVERSION
 * ------------------------------------------------------------
 *
 * Binary number ke har bit ki ek position hoti hai.
 *
 * Position right side se 0 start hoti hai.
 *
 * Har bit ko uski position ki power of 2 se multiply karte hain.
 *
 * Example:
 *
 * Binary = 1011
 *
 * Position:  3  2  1  0
 * Bits:      1  0  1  1
 *
 * Decimal =
 *
 * 1 * 2^3 = 8
 * 0 * 2^2 = 0
 * 1 * 2^1 = 2
 * 1 * 2^0 = 1
 *
 * Total = 8 + 0 + 2 + 1 = 11
 *
 * Therefore:
 * 1011 (Binary) = 11 (Decimal)
 */


/*
 * ------------------------------------------------------------
 * 1.3 IMPORTANT POWERS OF 2
 * ------------------------------------------------------------
 *
 * 2^0 = 1      Binary = 1
 * 2^1 = 2      Binary = 10
 * 2^2 = 4      Binary = 100
 * 2^3 = 8      Binary = 1000
 * 2^4 = 16     Binary = 10000
 * 2^5 = 32     Binary = 100000
 * 2^6 = 64     Binary = 1000000
 * 2^7 = 128    Binary = 10000000
 *
 * OBSERVATION:
 *
 * Har next power of 2 mein ek zero add hota hai.
 *
 * Iska use aage Left Shift operation mein hoga.
 */


/*
 * ------------------------------------------------------------
 * 1.4 BINARY ADDITION
 * ------------------------------------------------------------
 *
 * Binary addition ke rules:
 *
 * 0 + 0 = 0
 * 0 + 1 = 1
 * 1 + 0 = 1
 * 1 + 1 = 10       (Sum 0, Carry 1)
 * 1 + 1 + 1 = 11   (Sum 1, Carry 1)
 *
 *
 * Example:
 *
 *       101
 *     + 011
 *     -----
 *      1000
 *
 * Decimal check:
 * 5 + 3 = 8
 *
 * Binary 1000 = Decimal 8
 */


/*
 * ============================================================
 * 2. BITS, BYTES AND JAVA DATA TYPES
 * ============================================================
 *
 * BIT:
 * - Bit ka full form Binary Digit hai.
 * - Ek bit ki value 0 ya 1 hoti hai.
 *
 * Agar n bits hain, toh total possible combinations:
 *
 * 2^n
 *
 * Examples:
 *
 * 1 bit  = 2 combinations
 * 2 bits = 4 combinations
 * 3 bits = 8 combinations
 * 8 bits = 256 combinations
 *
 *
 * BYTE:
 *
 * 1 Byte = 8 Bits
 *
 * Other units:
 *
 * Nibble = 4 bits
 * Byte   = 8 bits
 * Short  = 16 bits
 * Int    = 32 bits
 * Long   = 64 bits
 */


/*
 * ------------------------------------------------------------
 * 2.1 JAVA INTEGER DATA TYPES
 * ------------------------------------------------------------
 *
 * Java ke integer data types fixed number of bits use karte hain.
 *
 * byte  = 8 bits
 * short = 16 bits
 * int   = 32 bits
 * long  = 64 bits
 *
 * Signed integer ranges:
 *
 * byte:
 * -128 to 127
 *
 * short:
 * -32768 to 32767
 *
 * int:
 * -2^31 to 2^31 - 1
 *
 * long:
 * -2^63 to 2^63 - 1
 *
 * IMPORTANT:
 * Java mein ye integer types signed hote hain.
 *
 * Signed ka matlab:
 * Positive aur negative dono numbers store kar sakte hain.
 */


/*
 * ------------------------------------------------------------
 * 2.2 SIGN BIT
 * ------------------------------------------------------------
 *
 * Signed integer representation mein leftmost bit
 * ko sign bit kaha jata hai.
 *
 * 0 = Positive number
 * 1 = Negative number
 *
 * Example (8-bit representation):
 *
 * 00000101 = +5
 * 11111011 = -5
 *
 * Negative number ki representation ko samajhne ke liye
 * 2's Complement section dekho.
 */


/*
 * ============================================================
 * 3. BITWISE OPERATORS - INTRODUCTION
 * ============================================================
 *
 * Bitwise operators individual bits par operation perform karte hain.
 *
 * Java ke important operators:
 *
 * &    = Bitwise AND
 * |    = Bitwise OR
 * ^    = Bitwise XOR
 * ~    = Bitwise NOT
 * <<   = Left Shift
 * >>   = Signed Right Shift
 * >>>  = Unsigned Right Shift
 *
 *
 * LOGICAL vs BITWISE:
 *
 * Logical:
 * &&  = Logical AND
 * ||  = Logical OR
 *
 * Bitwise:
 * &   = Bitwise AND
 * |   = Bitwise OR
 *
 * Logical operators mainly boolean conditions ke liye hote hain.
 * Bitwise operators integer ke individual bits par kaam karte hain.
 */


/*
 * ============================================================
 * 4. BITWISE AND (&)
 * ============================================================
 *
 * RULE:
 *
 * Dono bits 1 hongi tabhi output 1 aayega.
 *
 * Truth Table:
 *
 * A   B   A & B
 * 0   0     0
 * 0   1     0
 * 1   0     0
 * 1   1     1
 *
 *
 * EXAMPLE:
 *
 *       0101
 *     & 0011
 *     ------
 *       0001
 *
 * Explanation:
 *
 * 0 & 0 = 0
 * 1 & 0 = 0
 * 0 & 1 = 0
 * 1 & 1 = 1
 *
 * Result = 0001
 *
 *
 * IMPORTANT PROPERTIES:
 *
 * x & 0        = 0
 * x & x        = x
 * x & allOnes  = x
 *
 *
 * MAIN USES:
 *
 * 1. Check whether a bit is set or not.
 * 2. Check even or odd number.
 * 3. Clear bits using a mask.
 */


/*
 * ------------------------------------------------------------
 * 4.1 EVEN OR ODD USING AND
 * ------------------------------------------------------------
 *
 * Number ka last bit check karke even/odd pata kar sakte hain.
 *
 * Even number:
 * Last bit = 0
 *
 * Odd number:
 * Last bit = 1
 *
 * Example:
 *
 * 10 = 1010
 *
 *       1010
 *     & 0001
 *     ------
 *       0000
 *
 * Result = 0
 * Therefore, 10 is Even.
 *
 *
 * Java Code:
 */

class EvenOddExample {

    public static void checkEvenOdd(int n) {

        // AND with 1 checks the last bit.
        if ((n & 1) == 0) {

            // Last bit 0 means number is even.
            System.out.println("Even");

        } else {

            // Last bit 1 means number is odd.
            System.out.println("Odd");
        }
    }
}


/*
 * ============================================================
 * 5. BITWISE OR (|)
 * ============================================================
 *
 * RULE:
 *
 * Dono bits mein se koi ek bhi 1 ho,
 * toh output 1 aayega.
 *
 * Truth Table:
 *
 * A   B   A | B
 * 0   0     0
 * 0   1     1
 * 1   0     1
 * 1   1     1
 *
 *
 * EXAMPLE:
 *
 *       0101
 *     | 0011
 *     ------
 *       0111
 *
 *
 * IMPORTANT PROPERTIES:
 *
 * x | 0       = x
 * x | x       = x
 * x | allOnes = allOnes
 *
 *
 * MAIN USE:
 *
 * Kisi particular bit ko ON / SET karna.
 *
 * Example:
 *
 * a    = 1010
 * mask = 0100
 *
 *       1010
 *     | 0100
 *     ------
 *       1110
 *
 * Mask ki jis position par 1 hai,
 * OR operation us bit ko ON kar deta hai.
 *
 *
 * Java:
 *
 * a = a | mask;
 *
 * Short form:
 * a |= mask;
 */


/*
 * ============================================================
 * 6. BITWISE XOR (^)
 * ============================================================
 *
 * XOR = Exclusive OR
 *
 * RULE:
 *
 * Dono bits different hongi toh output 1.
 * Dono bits same hongi toh output 0.
 *
 * Truth Table:
 *
 * A   B   A ^ B
 * 0   0     0
 * 0   1     1
 * 1   0     1
 * 1   1     0
 *
 *
 * EXAMPLE:
 *
 *       0101
 *     ^ 0011
 *     ------
 *       0110
 *
 *
 * IMPORTANT XOR PROPERTIES:
 *
 * 1. a ^ a = 0
 *
 *    Same number XOR karne par zero milta hai.
 *
 * 2. a ^ 0 = a
 *
 *    Zero ke saath XOR karne par same number milta hai.
 *
 * 3. a ^ b = b ^ a
 *
 *    Commutative property:
 *    Order change kar sakte hain.
 *
 * 4. (a ^ b) ^ c = a ^ (b ^ c)
 *
 *    Associative property:
 *    Grouping change kar sakte hain.
 *
 *
 * MAIN USES:
 *
 * 1. Duplicate numbers cancel karna.
 * 2. Unique number find karna.
 * 3. Bit toggle karna.
 * 4. XOR swap concept.
 */


/*
 * ------------------------------------------------------------
 * 6.1 XOR - SINGLE NUMBER CONCEPT
 * ------------------------------------------------------------
 *
 * Suppose array:
 *
 * nums = {4, 1, 2, 1, 2}
 *
 * Har number twice present hai,
 * except one number.
 *
 * XOR operation:
 *
 * 4 ^ 1 ^ 2 ^ 1 ^ 2
 *
 * XOR properties use karke rearrange:
 *
 * 4 ^ (1 ^ 1) ^ (2 ^ 2)
 *
 * 4 ^ 0 ^ 0
 *
 * Result = 4
 *
 * Reason:
 * Duplicate pairs XOR karke zero ban jaate hain.
 */


/*
 * ============================================================
 * 7. 1's COMPLEMENT AND 2's COMPLEMENT
 * ============================================================
 *
 * Computer negative numbers ko represent karne ke liye
 * Two's Complement representation use karta hai.
 */


/*
 * ------------------------------------------------------------
 * 7.1 1's COMPLEMENT
 * ------------------------------------------------------------
 *
 * 1's Complement mein saare bits flip kar dete hain.
 *
 * 0 becomes 1
 * 1 becomes 0
 *
 * Example:
 *
 * Original:
 * 1011001
 *
 * 1's Complement:
 * 0100110
 *
 */


/*
 * ------------------------------------------------------------
 * 7.2 2's COMPLEMENT
 * ------------------------------------------------------------
 *
 * 2's Complement nikalne ke steps:
 *
 * Step 1: 1's Complement nikalo.
 * Step 2: Usmein 1 add kar do.
 *
 * Formula:
 *
 * 2's Complement = 1's Complement + 1
 *
 *
 * EXAMPLE: -5 ko 8 bits mein represent karna.
 *
 * Positive 5:
 * 00000101
 *
 * Step 1: Bits flip karo.
 *
 * 11111010
 *
 * Step 2: Add 1.
 *
 *   11111010
 * + 00000001
 * -----------
 *   11111011
 *
 * Therefore:
 * -5 = 11111011 (8-bit representation)
 *
 *
 * Signed n-bit range:
 *
 * -2^(n-1) to 2^(n-1)-1
 *
 * Example:
 *
 * 4-bit range = -8 to 7
 * 8-bit range = -128 to 127
 */


/*
 * ============================================================
 * 8. BITWISE NOT (~)
 * ============================================================
 *
 * NOT operator har bit ko flip karta hai.
 *
 * 0 becomes 1
 * 1 becomes 0
 *
 * Example:
 *
 * Original:
 *  0101
 *
 * NOT:
 *  1010
 *
 *
 * Java mein int 32-bit signed hota hai.
 *
 * Important identity:
 *
 * ~x = -x - 1
 *
 * Example:
 *
 * x = 5
 *
 * ~5 = -5 - 1
 *    = -6
 *
 *
 * Java Code:
 */

class NotOperatorExample {

    public static void main(String[] args) {

        int x = 5;

        // NOT operator flips all bits of x.
        System.out.println(~x); // Output: -6
    }
}


/*
 * ============================================================
 * 9. LEFT SHIFT (<<)
 * ============================================================
 *
 * Left Shift mein bits left side move hoti hain.
 *
 * Right side ke empty positions mein zero fill hota hai.
 *
 * Example:
 *
 * a = 5
 *
 * Binary:
 * 00000101
 *
 * a << 1:
 *
 * 00001010
 *
 * Decimal = 10
 *
 * Therefore:
 * 5 << 1 = 10
 *
 *
 * Another Example:
 *
 * 5 << 2
 *
 * 00000101
 * 00010100
 *
 * Decimal = 20
 *
 *
 * GENERAL FORMULA:
 *
 * a << n = a * 2^n
 *
 * Ye relation tab straightforward hai jab signed int overflow na ho.
 *
 *
 * IMPORTANT:
 *
 * Left shift mein bits left move hoti hain
 * aur fixed-width representation mein leftmost bits discard ho sakti hain.
 */


/*
 * ============================================================
 * 10. RIGHT SHIFT (>>)
 * ============================================================
 *
 * Right Shift mein bits right side move hoti hain.
 *
 * Java ka >> operator arithmetic right shift hai.
 *
 * Positive numbers mein left side zero fill hota hai.
 * Negative numbers mein sign bit preserve hoti hai.
 *
 * Example:
 *
 * a = 22
 *
 * Binary:
 * 00010110
 *
 * a >> 1:
 *
 * 00001011
 *
 * Decimal = 11
 *
 * Therefore:
 * 22 >> 1 = 11
 *
 *
 * Positive numbers ke liye:
 *
 * a >> n = floor(a / 2^n)
 */


/*
 * ------------------------------------------------------------
 * 10.1 UNSIGNED RIGHT SHIFT (>>>)
 * ------------------------------------------------------------
 *
 * Java mein >>> unsigned right shift operator hai.
 *
 * Difference:
 *
 * >>  = Sign bit preserve karta hai.
 *
 * >>> = Left side empty positions mein zero fill karta hai.
 *
 * Negative numbers ke case mein dono ka result different ho sakta hai.
 *
 * IMPORTANT:
 * byte aur short shift operations mein int mein promote hote hain.
 */


/*
 * ============================================================
 * 11. POWER OF 2 USING LEFT SHIFT
 * ============================================================
 *
 * Powers of 2 ka binary pattern:
 *
 * 2^0 = 1      = 1
 * 2^1 = 2      = 10
 * 2^2 = 4      = 100
 * 2^3 = 8      = 1000
 * 2^4 = 16     = 10000
 *
 * Observation:
 *
 * 1 ke baad n zeros add karne se 2^n milta hai.
 *
 * Java:
 *
 * int ans = 1 << n;
 *
 * Example:
 *
 * int ans = 1 << 3;
 *
 * 1 << 3 = 1000 (Binary)
 *         = 8 (Decimal)
 *
 * Therefore:
 * 1 << n = 2^n
 *
 * NOTE:
 * int shift distance aur overflow ke rules ko dhyan mein rakho.
 */


/*
 * ============================================================
 * 12. SWAP TWO NUMBERS USING XOR
 * ============================================================
 *
 * Normal swapping mein temporary variable use hota hai.
 *
 * Example:
 *
 * int temp = a;
 * a = b;
 * b = temp;
 *
 *
 * XOR se bhi swapping possible hai.
 *
 * Initial:
 * a = 5
 * b = 7
 *
 * STEP 1:
 * a = a ^ b;
 *
 * STEP 2:
 * b = a ^ b;
 *
 * STEP 3:
 * a = a ^ b;
 *
 *
 * LOGIC:
 *
 * Step 1:
 * a = old_a ^ old_b
 *
 * Step 2:
 * b = (old_a ^ old_b) ^ old_b
 *   = old_a ^ 0
 *   = old_a
 *
 * Step 3:
 * a = (old_a ^ old_b) ^ old_a
 *   = old_b
 *
 * Final:
 * a = 7
 * b = 5
 *
 *
 * PRACTICAL NOTE:
 * Real Java code mein temporary variable use karna better hai.
 * XOR swap ko sirf concept samajhne ke liye yaad rakho.
 */


/*
 * ============================================================
 * 13. LEETCODE 136 - SINGLE NUMBER
 * ============================================================
 *
 * PROBLEM:
 *
 * Given an integer array.
 * Every element appears twice except one element.
 * Find that single element.
 *
 * Example:
 *
 * nums = {4, 1, 2, 1, 2}
 *
 * Answer = 4
 *
 *
 * METHOD 1: BRUTE FORCE
 *
 * Har element ko baaki elements ke saath compare karna.
 *
 * Time Complexity = O(n^2)
 * Extra Space = O(1)
 *
 *
 * METHOD 2: SORTING
 *
 * Array sort karne ke baad duplicate numbers adjacent aa jaate hain.
 *
 * Time Complexity = O(n log n)
 *
 *
 * METHOD 3: HASHMAP
 *
 * Har number ki frequency store karna.
 *
 * Time Complexity = O(n) expected
 * Extra Space = O(n)
 *
 *
 * METHOD 4: XOR
 *
 * Duplicate elements XOR karke cancel ho jaate hain.
 *
 * Time Complexity = O(n)
 * Extra Space = O(1)
 *
 * XOR method given constraints ke liye best approach hai.
 */


/*
 * ------------------------------------------------------------
 * 13.1 JAVA CODE - SINGLE NUMBER
 * ------------------------------------------------------------
 */

class SingleNumberSolution {

    public int singleNumber(int[] nums) {

        // Initially answer 0 rakha hai.
        // XOR with 0 se number unchanged rehta hai.
        int ans = 0;

        // Array ke har element par loop chalega.
        for (int num : nums) {

            // Duplicate numbers XOR karke cancel ho jaayenge.
            ans = ans ^ num;
        }

        // Last mein sirf unique number bachega.
        return ans;
    }
}


/*
 * ============================================================
 * 14. BITMASKING - INTRODUCTION
 * ============================================================
 *
 * Bitmasking ka matlab hai:
 * Bitwise operations ki help se particular bits ko control karna.
 *
 * Mask ek binary number hota hai jiska use hum
 * kisi specific bit ko check, set, clear ya toggle karne ke liye karte hain.
 *
 *
 * IMPORTANT:
 *
 * Bit positions right side se count hoti hain.
 *
 * Example:
 *
 * Binary = 101110
 *
 * Position:
 *           5 4 3 2 1 0
 *
 * Bits:
 *           1 0 1 1 1 0
 *
 * Rightmost bit ki position 0 hoti hai.
 */


/*
 * ============================================================
 * 15. CHECK WHETHER kth BIT IS SET OR NOT
 * ============================================================
 *
 * QUESTION:
 *
 * Given number a.
 * Check karo ki kth bit ON hai ya OFF.
 *
 *
 * MASK BANANE KA FORMULA:
 *
 * mask = 1 << k
 *
 * CHECK KARNE KA FORMULA:
 *
 * a & mask
 *
 *
 * LOGIC:
 *
 * AND operation mein:
 *
 * 1 & 1 = 1
 * 0 & 1 = 0
 *
 * Isliye agar kth bit ON hai,
 * toh AND ka result zero nahi hoga.
 *
 *
 * EXAMPLE:
 *
 * a = 101110
 * k = 3
 *
 * mask = 1 << 3
 *      = 001000
 *
 *       101110
 *     & 001000
 *     --------
 *       001000
 *
 * Result non-zero hai.
 * Therefore kth bit SET hai.
 */


/*
 * JAVA CODE:
 */

class CheckBit {

    public static boolean isSet(int a, int k) {

        // 1 ko k positions left shift karke mask banaya.
        int mask = 1 << k;

        // AND result non-zero hai toh kth bit set hai.
        return (a & mask) != 0;
    }
}


/*
 * ============================================================
 * 16. TURN ON / SET THE kth BIT
 * ============================================================
 *
 * QUESTION:
 *
 * Kisi number ki kth bit ko 1 karna hai.
 *
 * FORMULA:
 *
 * a = a | (1 << k)
 *
 *
 * LOGIC:
 *
 * OR operation mein agar kisi position par 1 aata hai,
 * toh output 1 hota hai.
 *
 * Isliye mask ki kth position par 1 rakhne se
 * original number ki kth bit ON ho jaati hai.
 *
 *
 * EXAMPLE:
 *
 * a = 101100
 * k = 3
 *
 * mask = 001000
 *
 *       101100
 *     | 001000
 *     --------
 *       101100
 *
 * Yahan bit already ON thi.
 * Isliye number unchanged raha.
 *
 *
 * JAVA:
 *
 * a = a | (1 << k);
 *
 * SHORT FORM:
 *
 * a |= (1 << k);
 */


/*
 * JAVA CODE:
 */

class SetBit {

    public static int setKthBit(int a, int k) {

        // Mask mein sirf kth position par 1 hoga.
        int mask = 1 << k;

        // OR operation kth bit ko ON kar dega.
        return a | mask;
    }
}


/*
 * ============================================================
 * 17. TURN OFF / CLEAR THE kth BIT
 * ============================================================
 *
 * QUESTION:
 *
 * Kisi number ki kth bit ko 0 karna hai.
 *
 * FORMULA:
 *
 * a = a & ~(1 << k)
 *
 *
 * LOGIC:
 *
 * Step 1:
 * 1 << k se mask banao.
 *
 * Step 2:
 * NOT operator se mask ko flip karo.
 *
 * Step 3:
 * Original number ke saath AND operation lagao.
 *
 * NOT mask ki kth position par 0 hoga.
 * AND with 0 result ko 0 kar deta hai.
 *
 *
 * EXAMPLE:
 *
 * a = 101110
 * k = 3
 *
 * Mask:
 * 1 << 3 = 001000
 *
 * NOT mask:
 *           110111
 *
 *       101110
 *     & 110111
 *     --------
 *       100110
 *
 * kth bit OFF ho gayi.
 *
 *
 * JAVA:
 *
 * a = a & ~(1 << k);
 *
 * SHORT FORM:
 *
 * a &= ~(1 << k);
 */


/*
 * JAVA CODE:
 */

class ClearBit {

    public static int clearKthBit(int a, int k) {

        // Pehle kth bit ka mask create karo.
        int mask = 1 << k;

        // NOT mask se kth position par 0 milta hai.
        // AND operation us bit ko clear kar deta hai.
        return a & ~mask;
    }
}


/*
 * ============================================================
 * 18. TOGGLE THE kth BIT USING XOR
 * ============================================================
 *
 * QUESTION:
 *
 * Kisi number ki kth bit ko toggle karna hai.
 *
 * Toggle ka matlab:
 *
 * Agar bit 0 hai toh 1 kar do.
 * Agar bit 1 hai toh 0 kar do.
 *
 *
 * FORMULA:
 *
 * a = a ^ (1 << k)
 *
 *
 * LOGIC:
 *
 * XOR mein different bits ka output 1 hota hai.
 *
 * 0 ^ 1 = 1
 * 1 ^ 1 = 0
 *
 * Isliye mask ki kth position par 1 rakhkar
 * XOR karne se wahi bit flip ho jaati hai.
 *
 *
 * EXAMPLE:
 *
 * a = 101110000
 * k = 5
 *
 * mask = 000100000
 *
 *       101110000
 *     ^ 000100000
 *     -----------
 *       101010000
 *
 * Bit 1 se 0 ho gayi.
 *
 *
 * JAVA:
 *
 * a = a ^ (1 << k);
 *
 * SHORT FORM:
 *
 * a ^= (1 << k);
 *
 *
 * IMPORTANT:
 *
 * Same bit ko dobara toggle karoge,
 * toh original bit wapas aa jaayegi.
 */


/*
 * JAVA CODE:
 */

class ToggleBit {

    public static int toggleKthBit(int a, int k) {

        // Mask mein kth position par 1 create kiya.
        int mask = 1 << k;

        // XOR kth bit ko flip kar dega.
        return a ^ mask;
    }
}


/*
 * ============================================================
 * 19. BITMASKING - FOUR OPERATIONS REVISION
 * ============================================================
 *
 * CHECK:
 * (a & (1 << k))
 *
 * SET:
 * a | (1 << k)
 *
 * CLEAR:
 * a & ~(1 << k)
 *
 * TOGGLE:
 * a ^ (1 << k)
 *
 *
 * EASY MEMORY TRICK:
 *
 * AND       = CHECK
 * OR        = SET
 * AND + NOT = CLEAR
 * XOR       = TOGGLE
 */


/*
 * ============================================================
 * 20. COMPLETE FORMULA SHEET
 * ============================================================
 *
 * Number of combinations:
 * 2^n
 *
 * 1 Byte:
 * 8 bits
 *
 * 1's Complement:
 * All bits flip
 *
 * 2's Complement:
 * ~x + 1
 *
 * Java NOT:
 * ~x = -x - 1
 *
 * Even Check:
 * (n & 1) == 0
 *
 * Odd Check:
 * (n & 1) == 1
 *
 * Power of 2:
 * 1 << n
 *
 * XOR same values:
 * a ^ a = 0
 *
 * XOR with zero:
 * a ^ 0 = a
 *
 * Check kth bit:
 * a & (1 << k)
 *
 * Set kth bit:
 * a | (1 << k)
 *
 * Clear kth bit:
 * a & ~(1 << k)
 *
 * Toggle kth bit:
 * a ^ (1 << k)
 */


/*
 * ============================================================
 * 21. IMPORTANT DSA APPLICATIONS
 * ============================================================
 *
 * AND:
 * - Check bits.
 * - Even/Odd.
 * - Masking.
 *
 * OR:
 * - Set bits.
 * - Turn ON a bit.
 *
 * XOR:
 * - Single Number.
 * - Duplicate cancellation.
 * - Toggle bit.
 *
 * NOT:
 * - Complement.
 * - Clear bit with AND.
 *
 * SHIFT:
 * - Powers of 2.
 * - Create masks.
 * - Move bits.
 *
 * BITMASKING:
 * - Check, Set, Clear, Toggle.
 * - State representation.
 * - Subset-related problems.
 */


/*
 * ============================================================
 * 22. IMPORTANT LEETCODE PRACTICE
 * ============================================================
 *
 * 1. Single Number                 - LeetCode 136
 * 2. Single Number II              - LeetCode 137
 * 3. Single Number III             - LeetCode 260
 * 4. Number of 1 Bits              - LeetCode 191
 * 5. Counting Bits                 - LeetCode 338
 * 6. Power of Two                  - LeetCode 231
 *
 *
 * ============================================================
 * 23. FINAL REVISION CHECKLIST
 * ============================================================
 *
 * [ ] Decimal to Binary
 * [ ] Binary to Decimal
 * [ ] Binary Addition
 * [ ] Bits and Bytes
 * [ ] Java Integer Data Types
 * [ ] AND Operator
 * [ ] OR Operator
 * [ ] XOR Operator
 * [ ] 1's Complement
 * [ ] 2's Complement
 * [ ] NOT Operator
 * [ ] Left Shift
 * [ ] Right Shift
 * [ ] Unsigned Right Shift
 * [ ] Power of 2 using Shift
 * [ ] XOR Swap
 * [ ] Single Number using XOR
 * [ ] Bitmasking
 * [ ] Check kth Bit
 * [ ] Set kth Bit
 * [ ] Clear kth Bit
 * [ ] Toggle kth Bit
 *
 *
 * ============================================================
 *                    END OF NOTES
 * ============================================================
 */

public class basic {
}
