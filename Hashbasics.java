// Question 1: Count Occurrences

// Given an array:                                           Queries:                                                Output:
// arr = [1, 2, 1, 3, 2, 1]                                  [1, 2, 3, 4]                                            [3, 2, 1, 0]






class Hashbasics{

    public static int[] frequency(int[] arr,int[] Queries){
        int resArr[]=new int[arr.length];
        int output[] = new int[Queries.length];
        for(int i=0;i<arr.length;i++ ){
            resArr[arr[i]]+=1;
        }
        for(int i=0;i<Queries.length;i++){
            output[i]=resArr[Queries[i]];
        }
        return output;

    }
    public static void main(String[] args) {
        int[] arr={1, 2, 1, 3, 2, 1};
        int [] Queries={1, 2, 3, 4};
        int[]result = frequency(arr,Queries);

        for(int i=0;i<result.length;i++){
            System.out.print(result[i]);
        }

        


        
    }
}