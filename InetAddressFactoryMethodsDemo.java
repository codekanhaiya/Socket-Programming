import java.net.InetAddress;
import java.net.UnknownHostException;
public class InetAddressFactoryMethodsDemo {
public static void main(String[] args) throws UnknownHostException {
InetAddress address = InetAddress.getLocalHost();
System.out.println(address);
address = InetAddress.getByName("courses.gatewayclasses.in");
System.out.println(address);
InetAddress[] addresses = InetAddress.getAllByName("courses.gatewayclasses.in");
for (InetAddress add: addresses) {
System.out.println(add);
}
}
}