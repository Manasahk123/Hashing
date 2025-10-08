 import java.util.*;
 public class findItineraryforTickets {

    public static String getStart(HashMap<String,String> tickets){

        HashSet<String> revMap=new HashSet<>(tickets.values());
        
        for(String key:tickets.keySet()){
            if(!revMap.contains(key)){
                return key;
            }
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<String,String> tickets=new HashMap<>();
   tickets.put("chennai","Bengaluru");
    tickets.put("Mumbai","Delhi");
     tickets.put("Goa","chennai");
      tickets.put("Delhi","Goa");
      String start= getStart(tickets);
      System.out.print(start);
      for(String key:tickets.keySet()){
        System.out.print("=>"+tickets.get(start));
        start=tickets.get(start);
      }

   System.out.println();
    }
}


