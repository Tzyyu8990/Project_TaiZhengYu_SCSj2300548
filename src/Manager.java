import com.sun.net.httpserver.*;import java.net.*;
public class Manager {
 public static void main(String[] args)throws Exception{TeamList list=new TeamList();FileHandler.load(list);HttpServer server=HttpServer.create(new InetSocketAddress("127.0.0.1",8080),0);server.createContext("/",new Controller(list));server.start();Runtime.getRuntime().addShutdownHook(new Thread(()->{try{FileHandler.report(list);}catch(Exception e){e.printStackTrace();}}));System.out.println("Open http://localhost:8080 in your browser. Stop in IntelliJ to close.");try{if(java.awt.Desktop.isDesktopSupported())java.awt.Desktop.getDesktop().browse(URI.create("http://localhost:8080"));}catch(Exception e){System.out.println("Open the browser manually.");}}
}
