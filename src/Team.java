import java.util.*;
public abstract class Team {
    final int id; String name, university, category, leader, email, dob, members, status;
    final Map<String,int[]> evaluations = new LinkedHashMap<>();
    Team(int id,String name,String university,String category,String leader,String email,String dob,String members,String status){this.id=id;this.name=name;this.university=university;this.category=category;this.leader=leader;this.email=email;this.dob=dob;this.members=members;this.status=status;}
    public int getTeamNumber(){return id;}
    public String getTeamName(){return name;}
    public void setTeamName(String name){this.name=name;}
    public int[] getScoreArray(){return evaluations.values().stream().flatMapToInt(Arrays::stream).toArray();}
    public abstract double getOverallScore();
    protected double average(){return Arrays.stream(getScoreArray()).average().orElse(0);}
    public abstract String getTeamType();
    public String getShortDetails(){String initials="";for(String word:name.split("\\s+")) initials+=Character.toUpperCase(word.charAt(0));return String.format(Locale.ROOT,"TID %d (%s) has an overall score of %.2f.",id,initials,getOverallScore());}
    public String getFullDetails(){return id+" | "+name+" | "+university+" | "+category+" | "+status+" | "+Arrays.toString(getScoreArray())+" | "+getShortDetails();}
}
class DevelopmentTeam extends Team {
    DevelopmentTeam(int i,String n,String u,String c,String l,String e,String d,String m,String s){super(i,n,u,c,l,e,d,m,s);}
    public double getOverallScore(){return average();} public String getTeamType(){return "Development";}
}
class ResearchTeam extends Team {
    ResearchTeam(int i,String n,String u,String c,String l,String e,String d,String m,String s){super(i,n,u,c,l,e,d,m,s);}
    public double getOverallScore(){return average();} public String getTeamType(){return "Research";}
}
