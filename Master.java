import java.io.*;
import java.net.*;
import java.util.*;

public class Master {
    public static void main(String[] args) throws Exception {

        int[] data = {9, 3, 7, 1, 8, 2};

        // divide o array
        int mid = data.length / 2;
        int[] part1 = Arrays.copyOfRange(data, 0, mid);
        int[] part2 = Arrays.copyOfRange(data, mid, data.length);

        // ordena localmente
        bubbleSort(part1);

        // envia para o worker
        Socket socket = new Socket("127.0.0.1", 5000); 
        
        ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream in = new ObjectInputStream(socket.getInputStream());

        out.writeObject(part2);

        int[] sortedPart2 = (int[]) in.readObject();

        socket.close();

        // merge final
        int[] result = merge(part1, sortedPart2);

        System.out.println(Arrays.toString(result));
    }

    public static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n-i-1; j++) {
                if (arr[j] > arr[j+1]) {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i=0, j=0, k=0;

        while (i < a.length && j < b.length) {
            if (a[i] < b[j]) result[k++] = a[i++];
            else result[k++] = b[j++];
        }

        while (i < a.length) result[k++] = a[i++];
        while (j < b.length) result[k++] = b[j++];

        return result;
    }
}