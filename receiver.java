import java.net.*;
public class receiver{
    public static void main(String arg[]) throws Exception{
        DatagramSocket ds = new DatagramSocket(3000);
        byte[] bf = new byte[1024];
        DatagramPacket dp = new DatagramPacket(bf, 1024);
        ds.receive(dp);
        String str = new String(dp.getData(), 0, dp.getLength());
        System.out.println(str);
        ds.close();
    }
}