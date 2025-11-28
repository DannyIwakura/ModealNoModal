package joptionpane.modalnomodal;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class PrimaryController {

    @FXML
    private Button abreirMenu;

    @FXML
    private void onAbrirDialogo(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("secondary.fxml"));
        Parent rootSec = fxmlLoader.load();
        
        Stage dialogo = new Stage();
        
        dialogo.setTitle("Abrir-Opciones");
        Scene escena = new Scene(rootSec);
        dialogo.setScene(escena);
        dialogo.initStyle(StageStyle.UTILITY);
        dialogo.initOwner(abreirMenu.getScene().getWindow());
        dialogo.initModality(Modality.WINDOW_MODAL);
        
        dialogo.show();
    }
}
