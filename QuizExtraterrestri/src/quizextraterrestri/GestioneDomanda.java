/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package quizextraterrestri;
import java.nio.file.*;
import java.util.*;

/**
 *
 * @author samue
 */
public class GestioneDomanda {
    private List<String> righeFile ;
    private String[] risposte ;

    public GestioneDomanda(List<String> domande) {
        try {
    righeFile = Files.readAllLines(Path.of("sport.txt"));

    // numero domande = righe / 5
    risposte = new String[4];

    // prima domanda
    jTXT_domanda.setText(righeFile.get(0));

} catch (IOException e) {
    e.printStackTrace();
}
    }
    
    
}
