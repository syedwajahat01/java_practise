public class LinearSearch{
    public static void main(String[] args) {
        int[] arr = new int[]{2,4,5,2,1,5,6,7,8,9};

        for(int i=0; i<arr.length; i++){
            if(arr[i] == 5){
                System.out.println("Element found at index: " + i);
                return;
            }
        }
        System.out.println("Element not found");
    }
}