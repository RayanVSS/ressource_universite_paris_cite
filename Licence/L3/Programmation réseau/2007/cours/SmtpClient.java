// package test;

import java.io.*;
import java.net.*;

public class SmtpClient {
 public static void main(String argv[]) throws Exception {
 sendmail("aaa","balat@pps.jussieu.fr");
 }
 static void sendmail(String message, String to) throws Exception {
 Socket s = new Socket(InetAddress.getByName("smtp.pps.jussieu.fr"),25);
 PrintStream output = new PrintStream(s.getOutputStream());
 output.print("HELO smtp.pps.jussieu.fr\r\n");
 output.print("MAIL FROM: balat@pps.jussieu.fr\r\n");
 output.print("RCPT TO:" + to + "\r\n");
 output.print("DATA\r\n");
 output.print(message + "\r\n");
 output.print("\r\n.\r\n");
 }
}

