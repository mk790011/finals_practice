package midterm3.part2;

import java.io.IOException;
import java.net.Socket;

public class KnockKnockClient extends Duplexer{

    public KnockKnockClient(Socket socket) throws IOException {
        super(socket);
    }

    public void knockknock(){
        String in1 = receive(); 
        System.out.println(in1); 
        String response1 = "who's there?"; 
        send(response1); 
        System.out.println(response1); 

        String setupString = receive(); 
        System.out.println(setupString); 
        String res2 = setupString + " who?"; 
        send(res2); 
        System.out.println(res2); 

        String punch = receive(); 
        System.out.println(punch); 
    }

    @Override 
    public void close() throws IOException{
        super.close();
    }

    public static void main(String[] args) {
        try{
            Socket socket = new Socket("localhost",8080); 
            KnockKnockClient client = new KnockKnockClient(socket); 
            try {
                client.knockknock(); 
            } finally {
                client.close(); 
            }
        }catch (IOException e) {
            e.printStackTrace(); 
        }
    }

}
