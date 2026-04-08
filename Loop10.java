package Lessons.Loops;

/*
	Demonstrates nested loop
*/
public class Loop10
{
    public static void main (String args[ ])
    {
        double array[ ] [ ] = {{1, 2, 3}, {3, 2, 1}, {1, 2, 3}};
        int sum = 0, total = 0;

        for (int i = 0; i < array.length; i++)
        {
            for(int j = 0; j < array[i].length; j++)
            {
                sum += array[j][i];
                total++;
            }
        }

        System.out.println("Average array value = " + (sum / total));
    }
}
