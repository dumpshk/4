import java.net.*;
import java.io.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.util.Base64;

class Receiver {
    public static void main(String[] args) throws Exception {
        ServerSocket ss = new ServerSocket(5000);
        Socket s = ss.accept();
        SecretKeySpec key = new SecretKeySpec("1234567890123456".getBytes(), "AES");
        DataInputStream in = new DataInputStream(s.getInputStream());
        String encMsg = in.readUTF();
        byte[] enc = Base64.getDecoder().decode(encMsg);
        Cipher c = Cipher.getInstance("AES");
        c.init(Cipher.DECRYPT_MODE, key);
        byte[] dec = c.doFinal(enc);
        System.out.println("Message = " + new String(dec));
        s.close();
        ss.close();
    }
}