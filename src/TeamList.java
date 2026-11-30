import java.util.*;
public class TeamList {
    final ArrayList<Team> teams=new ArrayList<>();
    final Set<String> categories=new LinkedHashSet<>(List.of("Web Development","Mobile Applications","Artificial Intelligence","Cybersecurity"));
    final Map<String,Set<String>> assignments=new LinkedHashMap<>();
    boolean published=false;
    TeamList(){for(String j:List.of("judge1","judge2","judge3")) assignments.put(j,new LinkedHashSet<>(categories));}
    Team find(int id){return teams.stream().filter(t->t.id==id).findFirst().orElseThrow(()->new IllegalArgumentException("Team not found"));}
    static Team create(int i,String n,String u,String c,String l,String e,String d,String m,String s){return c.equals("Artificial Intelligence")||c.equals("Cybersecurity")?new ResearchTeam(i,n,u,c,l,e,d,m,s):new DevelopmentTeam(i,n,u,c,l,e,d,m,s);}
    List<Team> ranking(String category){return teams.stream().filter(t->category.isEmpty()||t.category.equals(category)).sorted(Comparator.comparing((Team t)->t.evaluations.isEmpty()).thenComparing(Comparator.comparingDouble(Team::getOverallScore).reversed()).thenComparingInt(t->t.id)).toList();}
    String report(){StringBuilder b=new StringBuilder("HACKATHON REPORT\n");teams.forEach(t->b.append(t.getFullDetails()).append('\n'));List<Team> scored=ranking("").stream().filter(t->!t.evaluations.isEmpty()).toList();b.append("\nTop team: ").append(scored.isEmpty()?"None":scored.get(0).name).append("\nTotal teams: ").append(teams.size()).append("\nEvaluated teams: ").append(scored.size()).append("\nAverage: ").append(scored.stream().mapToDouble(Team::getOverallScore).average().orElse(0)).append("\nMinimum: ").append(scored.stream().mapToDouble(Team::getOverallScore).min().orElse(0));int[] f=new int[6];teams.forEach(t->{for(int x:t.getScoreArray())f[x]++;});return b.append("\nFrequency (0-5): ").append(Arrays.toString(f)).append('\n').toString();}
}
