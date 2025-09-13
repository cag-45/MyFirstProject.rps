import java.util.*;
public class rps
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        Random rn= new Random();
        
       
        int n=0;int comp=0;
          int hum=0;
        while(n==0)
        {System.out.println("------------------------");
          System.out.println("Welcome to rps");
          System.out.println("-----------------------");
          System.out.println("enter your choice");
          System.out.println("-----------------------");
          System.out.println("1.rock");
          System.out.println("2.paper");
          System.out.println("3.scissor");
          System.out.println("4.exit");
          
          int c=sc.nextInt();
          switch(c)
          {
              case 1->
              {
                  int r=rn.nextInt(1,4);
                  if(r==1)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen rock");
                      System.out.println("Game drawn!");
                      System.out.println("-----------------------");
                  }
                  
                  else if(r==2)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen paper");
                      System.out.println("Computer has won the game");
                      System.out.println("-----------------------");
                      comp=comp+1;
                  }
                  
                  else if(r==3)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen scissor");
                      System.out.println("You have won the game");
                      System.out.println("-----------------------");
                      hum+=1;
                  }
                  System.out.println("Number of points user:computer= "+hum+":"+comp);
                  System.out.println("-----------------------");
                  
              }
              
              case 2->
              {
                  int r=rn.nextInt(1,4);
                  if(r==2)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen paper");
                      System.out.println("Game drawn!");
                      System.out.println("-----------------------");
                  }
                  
                  else if(r==3)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen scissor");
                      System.out.println("Computer has won the game");
                      System.out.println("-----------------------");
                      comp=comp+1;
                  }
                  
                  else if(r==1)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen rock");
                      System.out.println("You have won the game");
                      System.out.println("-----------------------");
                      hum+=1;
                  }
                  System.out.println("Number of points user:computer= "+hum+":"+comp);
                  System.out.println("-----------------------");
                  
              }
              
              case 3->
              {
                  int r=rn.nextInt(1,4);
                  if(r==3)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen scissor");
                      System.out.println("Game drawn!");
                      System.out.println("-----------------------");
                  }
                  
                  else if(r==1)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen rock");
                      System.out.println("Computer has won the game");
                      System.out.println("-----------------------");
                      comp=comp+1;
                  }
                  
                  else if(r==3)
                  {
                      System.out.println("-----------------------");
                      System.out.println("Computer has choosen paper");
                      System.out.println("You have won the game");
                      System.out.println("-----------------------");
                      hum+=1;
                  }
                  System.out.println("Number of points user:computer= "+hum+":"+comp);
                  System.out.println("-----------------------");
                  
              }
              
              case 4->
              {
                  System.exit(0);
                  
              }
              default->System.out.println("Enter choices from 1-4");
            }
        }
    }
}
