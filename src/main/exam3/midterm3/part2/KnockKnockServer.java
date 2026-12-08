package midterm3.part2;

import java.io.IOException;
import java.io.PrintWriter; //helper class for Output Streams
import java.net.ServerSocket; //server will work through this socket, so listens for requests on this port  
import java.net.Socket;
import java.util.ArrayList; //dynamic resizeable array interface subtype of list
import java.util.List; //abstract class type 
import java.util.Random;
import java.util.Scanner; //helper class for input streams 

public class KnockKnockServer {
    private static final List<String[]> jokes = new ArrayList<>(); 
    static { 
        jokes.add(new String[] {"Goliath", "Goliath down, you looketh tired!"}); 
        jokes.add(new String[] {"Broccoli","Broccoli doesn't have a last name, silly!"}); 
        jokes.add(new String[] {"Wooden shoe","Wooden shoe like to hear another joke?"});
        jokes.add(new String[] {"Amish","Really? You don't look like a shoe!"});
        jokes.add(new String[] {"Boo","Why are you crying?"});
        jokes.add(new String[] {"Atch","Bless you!"});
        jokes.add(new String[] {"A little old lady","I didn't know you could yodel!"});
        jokes.add(new String[] {"Cows go","No, silly, cows go MOO!"});
        jokes.add(new String[] {"Harry","Harry up and answer the door!"});
        jokes.add(new String[] {"Cash","No thanks, but I'll take a peanut!"});
    }

    public static boolean tellJoke(PrintWriter out, Scanner in){//needs input and output streams
        Random random = new Random();
        int index = random.nextInt(jokes.size());
        String setup = jokes.get(index)[0];
        String punchline = jokes.get(index)[1]; 
    //^^ set up to get random joke 
        
        out.println("Knock, knock"); 
        String next = in.nextLine(); //in.nextLine() - returns type chars 
        System.out.println(next); 

        if(!next.equalsIgnoreCase("who's there?")){ //only triggers to WRONG response
            out.println("now we have to restart..."); //sending to client 
            return false;
        }
        
        out.println(setup);
        next = in.nextLine(); 
        System.out.println(next); 
        String expected = setup + " who?"; 
        if(!next.equalsIgnoreCase(expected)){ //only triggers to WRONG response
            out.println("thats not the right response!"); //sending to client 
            return false;
        }
         
        out.println(punchline);
        return true; 
    }
    
    public static void main(String[] args) throws IOException{
        try(ServerSocket server = new ServerSocket(8080)){
            System.out.println("waiting for client...");
            Socket socket = server.accept(); 
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true); 
            Scanner in = new Scanner(socket.getInputStream()); 
            System.out.println("client connected"); 
            
            try {
                boolean keepgoing = true; 
                while(keepgoing){
                    keepgoing = tellJoke(out, in); //if tellJoke returns false, will stop telling jokes
                }
            } catch (Exception e) {
                e.printStackTrace();
            } finally{
                socket.close();
            } 

        } 
    }
}
