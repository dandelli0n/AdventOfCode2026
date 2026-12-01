package day1;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.List;

public class Packages {
    /* IDEA FOR SOLUTION:
    // 1. read the lines of the input
    // 2a create a list for the numbers
    // 2b create a list for the counts
    // 3a if the read number is not on the list, add it to the list
    // 3b if it is, add to the corrersponding count in the count list
    // 4. after reading it all, repeat 3 times:
    //      - look for the largest number in the counts list
    //      - multiply the solution with the largest number (index is corresponding to the counts list)
    //      - set the largest number in the counts list to 0
    // BETTER SOLUTION:
    // Sort the members of the count list in an index array in ascending order,
    // get the first 3 element of the number list by the index list
     */

    protected static List<Integer> inputList = new ArrayList<>();
    protected static List<Integer> counts = new ArrayList<>();
    protected static int[] indices;


    public static long readInput(String filename, int MODE) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = br.readLine()) != null) {
            int num = Integer.parseInt(line);
            if (inputList.contains(num)) {
                counts.set(inputList.indexOf(num), counts.get(inputList.indexOf(num)) + 1);
            } else {
                inputList.add(num);
                counts.add(1);
            }
        }

        indices = new int[counts.size()];
        for (int i = 0; i < counts.size(); i++) {
            indices[i] = i;
        }

        indexBubbleSort();

        long solution = 1;
        for (int i = 0; i < 3; i++)
        {
            switch (MODE)
            {
                case 1:
                    solution *= inputList.get(indices[i]);
                    break;
                case 2:
                    solution *= inputList.get(indices[indices.length-1-i]);
                    break;
                default:
                    throw new InvalidParameterException("MODE must be either 1 or 2");
            }

        }

        return solution;
    }

    private static void indexBubbleSort()
    {
        boolean swapped;
        for(int i = 0; i < indices.length-1; i++)
        {
            swapped = false;
            for(int j = 0; j < indices.length-i-1; j++)
            {
                if(counts.get(indices[j]) < counts.get(indices[j+1]))
                {
                    int temp = indices[j];
                    indices[j] = indices[j+1];
                    indices[j+1] = temp;
                    swapped = true;
                }
            }
            if(!swapped)
                break;
        }
    }


}
