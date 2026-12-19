package DSA.Graph.Questions.Algorithm.Dijkstra_s_Algo;
//Dijkstra's Algorithm (shortest path )
public class Dijkstra_s_Algorithm {
    static void main(String[] args) {

    }
}
/*
Definition: Dijkstra's Algorithm ek shortest path algorithm hai,
jo kisi source node se graph ke baaki sabhi nodes tak ka shortest distance
find karta hai.

Important Points:
- Directed aur Undirected dono weighted graphs par work karta hai.
- Negative edge weights allowed nahi hain.

// Dijkstra's Algorithm – Basic Logic

// Sabhi nodes ka distance Integer.MAX_VALUE (infinity) initialize karo.

// Source node ka distance 0 set karo.

// Minimum distance wala node nikalne ke liye Priority Queue banao.

// Source node ko Priority Queue mein add karo.

// Priority Queue se minimum distance wala node nikalo.

// Current node ke saare neighbours par traverse karo.

// Current node ka distance aur edge weight add karke newDistance calculate karo.

// Agar newDistance < neighbourDistance ho:
//     Neighbour ka distance update karo.
//     Updated distance ke saath neighbour ko Priority Queue mein add karo.

// Priority Queue empty hone tak process repeat karo.

// Finally, distance array mein source se sabhi nodes tak ka shortest distance mil jayega.


// Important:
// Dijkstra negative edge weights wale graph par work nahi karta.
 */