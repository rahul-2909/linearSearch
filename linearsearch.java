public class linearsearch{
    public static void main(String[] args) {
     int numbers[]={2,3,4,5,6,7,8,9,0,91}; 
     int key = 91; 
     search(numbers, key); 
        System.out.println("the key is "+search(numbers, key));
    }
    public static int search(int numbers[], int key){
        for(int i=0; i<numbers.length; i++){
            if(numbers[i]==key){
                
            }
        }
        return key;
    }
}