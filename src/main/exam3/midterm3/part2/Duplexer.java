package midterm3.part2;

import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

/**
 * Duplexer provides a simple interface for two-way communication
 * over a network socket. It allows messages to be sent and received
 * using text-based streams.
 */
public class Duplexer {

    /** The socket used for network communication. */
    private final Socket socket;

    /** Reads incoming text from the socket. */
    private final Scanner in;

    /** Sends outgoing text through the socket. */
    private final PrintWriter out;

    /**
     * Creates a Duplexer using an existing socket connection.
     *
     * @param socket the connected socket
     * @throws IOException if an I/O error occurs while obtaining streams
     */
    public Duplexer(Socket socket) throws IOException {
        this.socket = socket;
        in = new Scanner(socket.getInputStream());
        out = new PrintWriter(socket.getOutputStream());
    }

    /**
     * Closes the socket and all associated input/output streams.
     *
     * @throws IOException if an error occurs while closing the socket
     */
    public void close() throws IOException {
        socket.close();
        out.close();
        in.close();
    }

    /**
     * Sends a single line of text through the socket.
     *
     * @param message the message to send
     */
    public void send(String message) {
        out.println(message);
        out.flush(); // Ensure the message is sent immediately
    }

    /**
     * Returns the socket associated with this Duplexer.
     *
     * @return the underlying socket
     */
    public Socket getSocket() {
        return socket;
    }

    /**
     * Waits for and returns the next line of text received.
     * This method blocks until a line is available.
     *
     * @return the received message
     */
    public String receive() {
        return in.nextLine();
    }

}