package serveur;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:9999/ws/calculatrice";
        Endpoint.publish(url, new Calculatrice());
        System.out.println("✅ Service CalculatriceWS publié avec succès !");
        System.out.println("👉 Accédez au WSDL : " + url + "?wsdl");
    }
}
