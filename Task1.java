import java.util.Scanner;
import java.util.Random;
public class Task1 {
    public static void main(String args[]){
        int secret=0,usernum=0;
        int low=0,high=100;
        int maxAttempt=7;
        String ch="y";
        int score=0;
        Scanner sc=new Scanner(System.in);
        System.out.println("Let's play a game, guess a number from 1-100");
        System.out.println("You have  7 attempts per round!");
        System.out.println();
        System.out.println("Enter Y or y to start the game:");
       ch= sc.next();
    
Random rand=new Random();
while(ch.equalsIgnoreCase("y")){
    int attempt=0;
    boolean win=false;
secret=rand.nextInt(high-low+1)+low;
int left=0;
while(attempt<maxAttempt){
    left=maxAttempt-attempt;
    System.err.println();
    System.out.print("You have "+left+" left,");
    System.out.println("Enter a number from 1-100:");
   


   while(!sc.hasNextInt()){

    System.out.println("Invalid choice! Enter again...");
    sc.next(); //discards wrong input from buffer
   }


   usernum= sc.nextInt(); 
   sc.nextLine();
   attempt++;
    if(secret==usernum){
        System.out.println("Congratulations , your guess is right!");
  score++;
win=true;
        break;
    }
    else if(secret>usernum){
System.out.println("Too low!");
    }
    else{
        System.out.println("Too high!");
    }
    
}
if(!win){
    System.out.println("you lose!, you are out of attemps, the number was"+secret);

}
System.out.println("Current Score:"+ score);
System.out.println("Do you wanna play another round?, press y otherwise any key");
ch=sc.next();

}
System.out.println("thank you for playing , final score:"+score);
sc.close();


      
    }
}
