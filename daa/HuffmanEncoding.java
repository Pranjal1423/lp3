import java.util.*;

class Node {
    char ch;
    int freq;
    Node left, right;

    Node(char ch, int freq) {
        this.ch = ch;
        this.freq = freq;
    }

    Node(int freq, Node left, Node right) {
        this.ch = '-';
        this.freq = freq;
        this.left = left;
        this.right = right;
    }
}

public class HuffmanEncoding {

    // Function to print Huffman Codes
    static void printCodes(Node root, String code) {
        if (root == null)
            return;

        // If it's a leaf node, print character and its code
        if (root.left == null && root.right == null) {
            System.out.println("'" + root.ch + "'" + " : " + code);
            return;
        }

        // Traverse left (add 0) and right (add 1)
        printCodes(root.left, code + "0");
        printCodes(root.right, code + "1");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take input string
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        // Step 2: Count frequency of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        for (char c : text.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c,0) + 1);
        }

        // Step 3: Create a priority queue (min-heap) based on frequency
        PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a.freq));

        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            pq.add(new Node(entry.getKey(), entry.getValue()));
        }

        // Step 4: Build Huffman Tree
        while (pq.size() > 1) {
            Node left = pq.poll();
            Node right = pq.poll();
            Node parent = new Node(left.freq + right.freq, left, right);
            pq.add(parent);
        }

        // Step 5: Root of the Huffman tree
        Node root = pq.peek();

        System.out.println("\nHuffman Codes for the given string:");
        printCodes(root, "");

        sc.close();
    }
}
