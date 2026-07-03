package org.antivnc;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.RadioButton;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.io.IOException;


public class Setting {


    @FXML
    RadioButton rbMinimazeAll = new RadioButton();
    @FXML
    RadioButton rbMinimazeOne = new RadioButton();
    @FXML
    Button buttLoadListWindow = new Button();

   @FXML
    private void checkRadioButton() {
        if (rbMinimazeAll.isSelected()) {
            buttLoadListWindow.setDisable(true);
            TransferData.getInstance().setSelector(1);
        } else if (rbMinimazeOne.isSelected()) {
            buttLoadListWindow.setDisable(false);
            TransferData.getInstance().setSelector(2);
        }
    }

    //Загружает список открытых окон в отдельную форму
    @FXML
    public void openListApp() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("ListOpenWindowsForm.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.setResizable(false);
        stage.setTitle("Выбрать...");
        stage.initModality(Modality.APPLICATION_MODAL);

        stage.showAndWait();
    }

    @FXML
    public void saveSetting() {
        Stage stage = (Stage) rbMinimazeAll.getScene().getWindow();
        stage.close();
    }

}
