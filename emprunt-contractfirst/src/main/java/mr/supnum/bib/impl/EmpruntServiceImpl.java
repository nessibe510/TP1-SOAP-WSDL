
package mr.supnum.bib.impl;

import mr.supnum.bib.contrat.*;
import jakarta.jws.WebService;
import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.GregorianCalendar;

@WebService(
    endpointInterface = "mr.supnum.bib.contrat.EmpruntPortType",
    targetNamespace = "http://supnum.mr/bib",
    serviceName = "EmpruntService",
    portName = "EmpruntPort"
   
)
@com.sun.xml.ws.developer.SchemaValidation
public class EmpruntServiceImpl implements EmpruntPortType {

    @Override
    public EmpruntType emprunterLivre(String idAdherent, String isbn)
            throws LivreIndisponibleFault {

        // Vérifier si le livre est indisponible
        if ("978-2-10-074444-4".equals(isbn)) {

            try {
                LivreIndisponible info = new LivreIndisponible();
                info.setIsbn(isbn);

                GregorianCalendar calendrier = GregorianCalendar.from(
                    LocalDate.now().plusDays(14)
                        .atStartOfDay(ZoneId.systemDefault())
                );

                XMLGregorianCalendar retourPrevu =
                    DatatypeFactory.newInstance()
                        .newXMLGregorianCalendar(calendrier);

                info.setRetourPrevu(retourPrevu);

                throw new LivreIndisponibleFault(
                    "Livre indisponible", info
                );

            } catch (LivreIndisponibleFault e) {
                throw e;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        try {
            EmpruntType emprunt = new EmpruntType();

            emprunt.setNumero("E-2026-0812");

            GregorianCalendar calendrier = GregorianCalendar.from(
                LocalDate.now().plusDays(14)
                    .atStartOfDay(ZoneId.systemDefault())
            );

            XMLGregorianCalendar dateRetour =
                DatatypeFactory.newInstance()
                    .newXMLGregorianCalendar(calendrier);

            emprunt.setDateRetour(dateRetour);

            return emprunt;

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
