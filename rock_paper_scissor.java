import java.util.Scanner;

public class rock_paper_scissor {
    public static void main(String[] args){

        Scanner Sc = new Scanner(System.in);
        String[] choices={"rock","paper","scissor"};

        System.out.println("---welcome to Rock Paper Scissor Game---\n");
        
        while (true){
        System.out.print("Enter your Choice: ");
        String UserChoice = Sc.nextLine().toLowerCase();

            if (UserChoice.equals("exit") || UserChoice.equals("quit")) {
                System.out.println("Thanks for playing!");
             break;
             }
        while (!UserChoice.equals("rock")&&(!UserChoice.equals("paper"))&&(!UserChoice.equals("scissor"))){
            System.out.print("Entered choice is not valid. Please enter the Valid Choice: ");
            UserChoice = Sc.nextLine().toLowerCase();
        }

        String computer=choices[(int)(Math.random()*3)];
        System.out.println("computer choices "+ computer);

        if(UserChoice.equals(computer)){
            System.out.println("It's a Tie!");
        }else if((UserChoice.equals("rock") && computer.equals("scissor"))||
                 (UserChoice.equals("paper") && computer.equals("rock"))||
                 (UserChoice.equals("scissor") && computer.equals("paper"))
                ){
                    System.out.println("You Win");
                }else{
                    System.out.println("computer Win");
                }            
    }
      Sc.close();
  }
}
