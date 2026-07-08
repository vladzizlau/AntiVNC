package org.antivnc;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;


public class Setting {


    @FXML
    Button buttLoadListWindow = new Button();
    @FXML
    CheckBox cbRedWindow = new CheckBox();
    @FXML
    CheckBox cbSound = new CheckBox();
    @FXML
    CheckBox cbMinimizeOne = new CheckBox();
    @FXML
    CheckBox cbMinimizeAll = new CheckBox();


    @FXML
    private void initialize() {
        //Load instance checkbox
        cbRedWindow.setSelected(TransferData.getInstance().isSelRedWindow());
        cbSound.setSelected(TransferData.getInstance().isSelSound());
        if (TransferData.getInstance().getMinimizeWin() == 1) {
            cbMinimizeOne.setSelected(true);
        } else if (TransferData.getInstance().getMinimizeWin() == 2) {
            cbMinimizeAll.setSelected(true);
        }
        cbMinimizeOne.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                cbMinimizeAll.setSelected(false);
            }
        });
        cbMinimizeAll.selectedProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue) {
                cbMinimizeOne.setSelected(false);
            }
        });
    }

    @FXML
    private void selectorRedWindow() {
        TransferData.getInstance().setSelRedWindow(cbRedWindow.isSelected());
    }

    @FXML
    private void selectorSoundWindow() {
        TransferData.getInstance().setSelSound(cbSound.isSelected());
    }


    @FXML
    private void checkSelected() {
        if (cbMinimizeOne.isSelected()) {
            buttLoadListWindow.setDisable(false);
            TransferData.getInstance().setMinimizeWin(1);
        } else if (cbMinimizeAll.isSelected()) {
            buttLoadListWindow.setDisable(true);
            TransferData.getInstance().setMinimizeWin(2);
        } else if (!cbMinimizeOne.isSelected() && !cbMinimizeAll.isSelected()) {
            TransferData.getInstance().setMinimizeWin(0);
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
        Stage stage = (Stage) cbMinimizeAll.getScene().getWindow();
        stage.close();
    }

}
