import java.rmi.*;
import java.rmi.registry.*;
public class Helloserver
{
    public static final String HOST="localhost";
    public static void main(String args[]) throws Exception
    {
        Helloimpl temp = new Helloimpl();
        int port = 2100;
        String registryURL = "rmi://" + HOST + ":" + port + "/-hello";
        LocateRegistry.createRegistry(port);
        Naming.rebind(registryURL, temp);

        System.out.println("Binding complete");
               }
    }

