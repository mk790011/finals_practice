# Part 2

**20 Points**

## Background

A knock-knock joke is one that almost always follows the same pattern:

Person 1: Knock, Knock.
Person 2: Who's there?
Person 1: <setup>
Person 2: <setup>, who?
Person 1: <punchline>

The only variation from one joke to the next is the setup and the punchline (which is usually some kind of pun). The second person always responds to the setup in the same way, by repeating what the first person said and adding ", who?" to the end.

For example:
Person 1: Knock, Knock.
Person 2: Who's there?
Person 1: Goliath
Person 2: Goliath, who?
Person 1: Goliath down, you looketh tired!

You will be writing a TCP/IP client that is capable of responding to a knock knock joke sent over a network from a server. You may use your own favorite Knock-Knock joke, or use one of the jokes provided below:

| Setup | Punchline |
| -- | -- |
| Goliath | Goliath down, you looketh tired! |
| Broccoli | Broccoli doesn't have a last name, silly! |
| Wooden shoe | Wooden shoe like to hear another joke? |
| Amish | Really? You don't look like a shoe! |
| Boo | Why are you crying? |
| Atch | Bless you! |
| A little old lady | I didn't know you could yodel! |
| Cows go | No, silly, cows go MOO! |
| Harry | Harry up and answer the door! |
| Cash | No thanks, but I'll take a peanut! |

Personal note: 
Store jokes in some data container that is key:value
list of lists 


## Assignment

Define a new java class named ```KnockKnockClient``` that meets the following requirements:

- You have been provided an optional helper class called the Duplexer, you do not need to use it and you do not need to modify it.
- You must define a method named ```knockKnock``` that, when called, participates in exactly one Knock-Knock joke with the server.
  - Remember, the **SERVER** is telling the joke, and so it is up to the client to respond with ```Who's there?``` and ```<setup>, who?```. The client should print all messages sent to or received from the server.
- You must define a method named ```close``` that closes the socket. If you are using the Duplexer, you can call close() on it to close the socket.
- You must define a main method with the appropriate signature and use it to open a socket to port **54322** on the local host. Call your Knock-Knock method to participate in one joke. Your output should match the example below (it will obviously differ based on the joke that the server tells).
- Make sure to close the client when you are finished.
- You do not need to use threads in your solution.

## Sample Output

The server will send the first, third, and fifth lines., and the client sends the second and fourth.

Knock, Knock.
Who's there?
Harry
Harry, who?
Harry up and open the door!

## Testing

A unit test has been provided to you to test your client. You will need to uncomment the tests after you have implemented your class.  It uses a mock Socket, and so you do not need to worry about starting a server to test it.

The professor will be running a server to test against and will provide the connection information day of class.
