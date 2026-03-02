import java.util.Scanner;

interface TechnicalSkills{
  void  setTechnicalScore(int score);
}
interface Communicationskills{
    void setCommunicationScore(int score);
}

class JobApplicant implements TechnicalSkills, Communicationskills{

    private String name;
    private int AppId;
int score1;
int score2;
    JobApplicant(String name, int AppId){
        this.name = name;
        this.AppId = AppId;
    }
    public void setTechnicalScore(int score){
        this.score1 = score;
    }
    public void setCommunicationScore(int score){
        this.score2 = score;
    }
    public int Add(){
       return score1 + score2;
    }
    public void display(){
        System.out.println("Name: "+name);
        System.out.println("Applicant ID: "+AppId);
        System.out.println("TechnicalScore: "+score1);
        System.out.println("CommunicationScore: "+score2);
        System.out.println("Total: "+Add());
        
    }
}
public class AddTechandCommscore{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
          
       
    System.out.println("Enter name: ");
    String name = sc.nextLine();
      System.out.println("Enter Applicant ID: ");
    int AppId = sc.nextInt();
     JobApplicant ja = new JobApplicant( name,  AppId);
    System.out.println("Enter Tech score: ");
    int score1 = sc.nextInt();
        ja.setTechnicalScore(score1);
          System.out.println("Enter Communication score: ");
    int score2 = sc.nextInt();
        ja.setCommunicationScore(score2);
        ja.Add();
        ja.display();
    }
}