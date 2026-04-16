import java.net.*;
import java.io.*;
import javax.crypto.*;
import javax.crypto.spec.*;
import java.util.Base64;

class Sender {
    public static void main(String[] args) throws Exception {
        Socket s = new Socket("localhost", 5000);
        String msg = "HELLO";
        SecretKeySpec key = new SecretKeySpec("1234567890123456".getBytes(), "AES");
        Cipher c = Cipher.getInstance("AES");
        c.init(Cipher.ENCRYPT_MODE, key);
        byte[] enc = c.doFinal(msg.getBytes());
        String encMsg = Base64.getEncoder().encodeToString(enc);
        DataOutputStream out = new DataOutputStream(s.getOutputStream());
        out.writeUTF(encMsg);
        s.close();
    }
}