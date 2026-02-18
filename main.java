public class main{
    public static void main(String[] args) {
        
        int arr[]={2,4,6,8,10};
        int max=0;
        for(int i=0;i<arr.length;i++){
           max= Math.max(max,arr[i]);
            
        }
        System.out.println(max);
    }
}