
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;
import javafx.event.*;
import javafx.scene.control.*;

import javafx.scene.image.*;

public class Controller {

    Warteliste warteliste;

    @FXML
    private Label lblMeldung;
    
    @FXML
    private ImageView bildanzeige;

    public Controller()
    {
        warteliste = new Warteliste();
    }

    // Aufruf eines weiteren Patienten
    // Meldung im entspeichenden Feld
    @FXML
    public void aufruf(ActionEvent event) {
        
        Bild bild = warteliste.entfernen();
        if (bild != null)
        {  
            lblMeldung.setText(bild.getName());
            Image image = new Image(bild.getName());
            bildanzeige.setImage(image);
        }
        else { 
            lblMeldung.setText("Kein neues Bild");
        }

    }     

   

}