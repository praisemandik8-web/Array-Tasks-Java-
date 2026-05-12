import java.util.Scanner;
public class TaskOne{
    

     public static void main(String[]args){
      int arr [] = {1,2,3,2,3,4,5,3,2,4};
     System.out.println(displayArray(arr));
    }

        
    public static int displayArray(int [] arrayStores ){
    Scanner inputCollector = new Scanner(System.in);

    arrayStores = new int[11];
    for(int userInput= 1; userInput<=10; userInput++){
    System.out.println("Enter " + userInput + " number");
    
    
     
     int arrayStore = inputCollector.nextInt();
     arrayStores[userInput] = arrayStore;
    
     for ( userInput = 1; userInput<=10; userInput++){
     System.out.print(arrayStores[userInput] + " ");
     
     }  
      //return displayArray(arrayStores) ;
    
}
   return displayArray(arrayStores) ;
}
     
   

}


  //  for (int userInput = 1; userInput<=10; userInput++){
  //   System.out.print(arrayStores[userInput] + " ");
  //  }

  //   return displayArray[arrayStores];




