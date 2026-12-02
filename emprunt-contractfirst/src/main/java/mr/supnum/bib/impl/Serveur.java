
package mr.supnum.bib.impl;

import jakarta.xml.ws.Endpoint;

public class Serveur {

    public static void main(String[] args) {

        String adresse = "http://localhost:8080/bib/EmpruntService";

        Endpoint.publish(adresse, new EmpruntServiceImpl());

        System.out.println("Serveur SOAP démarré !");
        System.out.println("WSDL : " + adresse + "?wsdl");
    }
}
