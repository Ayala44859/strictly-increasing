
public class Main {
    public static void main(String[] args) {

        int [] arr = {2,1,3,2,1};
        int length= arr.length;
        int [] newArr = new int[length];

//      ---  Creating a new array without duplicates  ---

        for (int i = 0; i < length; i++) {
            int num= arr[i];
            newArr[num]=num;
        }

//      ---     Go over the array to check for any rising sequences and print them.  ---

        for (int i = 0; i < length; i++) {
            if (newArr[i]+1==newArr[i+1] && newArr[i]!=0&&newArr[i+1]!=0){
                System.out.println(newArr[i]+", "+newArr[i+1]);
                for (int j = i + 1; j < newArr.length; j++) {
                    if (newArr [i + 1] + 1 == newArr[i + 2] && newArr[i + 1] != 0 && newArr[i + 2] != 0)
                        System.out.println(newArr[i] + ", " + newArr[i + 1] + ", " + newArr[i + 2]);
                }

        }

    }
}}

