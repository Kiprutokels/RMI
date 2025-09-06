import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Helloclient
{
    private static final String HOST="localhost";
    public static void main(String args[])
    {
        try
        {
            int port = 2100;

            String registryURL = "rmi://" + HOST + ":" + port + "/-hello";
            Hello remoteObject = (Hello) Naming.lookup(registryURL);

            String message = remoteObject.getGreeting();
            System.out.println("Message from server: " + message);
        }
        catch(Exception e)
        {
            System.out.println("Unable to connect to the server");
            System.exit(0);
        }

    }
}
