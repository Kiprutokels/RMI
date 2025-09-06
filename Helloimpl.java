import java.rmi.*;
import java.rmi.server.*;
public class Helloimpl extends UnicastRemoteObject
        implements Hello
{
    Helloimpl() throws RemoteException
    {
        super();
    }

    public String getGreeting() throws RemoteException
    {
        return("Hello theree");
    }
}
