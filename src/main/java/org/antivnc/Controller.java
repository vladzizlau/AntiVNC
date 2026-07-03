package org.antivnc;

import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.StackPane;
import javafx.scene.media.MediaPlayer;
import javafx.stage.*;
import javafx.scene.media.Media;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.*;

public class Controller {
    private Timer timer;
    private static User32 user32 = User32.INSTANCE;

    @FXML
    private ListView<String> listConnection;

    @FXML
    private Button startStopButt;

    @FXML
    private Button buttSetting = new Button();

    @FXML
    private Button exclamationbutt = new Button();

    @FXML
    private Label versionLabel = new Label();

    @FXML
    private void initialize() {
        initSetting();
        versionLabel.setText("1.0");
    }

    private void initSetting() {
        try {
            Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/gear.png")));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(16);
            imageView.setFitHeight(16);
            buttSetting.setGraphic(imageView);
        } catch (NullPointerException e) {
            e.fillInStackTrace();
        }

        try {
            Image image2 = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/exclamation.png")));
            ImageView imageView2 = new ImageView(image2);
            imageView2.setFitWidth(16);
            imageView2.setFitHeight(16);
            exclamationbutt.setGraphic(imageView2);
        } catch (NullPointerException e) {
            e.fillInStackTrace();
        }


    }


    @FXML
    private void onPress() {
        changeTitleButton();
    }

    @FXML
    private void onOpenSetting() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("SettingForm.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setTitle("Настройки");
        stage.setScene(new Scene(root));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setResizable(false);
        stage.showAndWait();
    }

    private void refresh() {
        ProcessBuilder processBuilder = new ProcessBuilder();
        processBuilder.command("cmd.exe", "/c", "netstat -an | find \"ESTABLISHED\" | find \":5900\"");

        try {
            Process process = processBuilder.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line = reader.readLine();
            if (line != null) {
                addListConnection(line);
            }

            int exitCode = process.waitFor();
            if (exitCode == 1 && !listConnection.getItems().isEmpty()) {
                delete();
            }
        } catch (Exception e) {
            e.fillInStackTrace();
        }
    }


    private void changeTitleButton() {
        if (Objects.equals(startStopButt.getText(), "Start")) {
            timer = new Timer();
            timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    Platform.runLater(() -> {
                        refresh();
                    });
                }
            }, 0, 1000L);
            startStopButt.setText("Stop");
            startStopButt.setStyle("-fx-base: #ff0000;");
        } else if (Objects.equals(startStopButt.getText(), "Stop")) {
            timer.cancel();
            startStopButt.setText("Start");
            startStopButt.setStyle("-fx-base: #00FF00;");
            delete();
        }
    }

    private void addListConnection(String s) {
        if (!listConnection.getItems().contains(s)) {
            listConnection.getItems().add(s);
            playSound();
            sosWindow(new Stage());
            minimazeWindow();
        }
    }

    private void delete() {
        listConnection.getItems().clear();
        closeWindow();
    }

//    private MediaPlayer mediaPlayer;

    private void playSound() {
        try {
            URL musicFile = getClass().getResource("/media/ringtone.mp3");


            Media media = new Media(musicFile.toExternalForm());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            mediaPlayer.play();
        } catch (NullPointerException m) {
            m.fillInStackTrace();
        }
    }

    private Stage stageSOSwindow;

    private void sosWindow(Stage stage) {
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: #FF0000;");
        Scene scene = new Scene(root, 27, 25);
        stage.initStyle(StageStyle.UTILITY);
        stage.setX(screenBounds.getWidth() - 40);
        stage.setY(screenBounds.getHeight() / 2);
        stage.setScene(scene);
        stage.setTitle("SOS");
        stage.setResizable(false);
        stageSOSwindow = stage;
        stage.show();
    }

    private void minimazeWindow() {
        if (TransferData.getInstance().getSelector() == 1) {
            try {
                Robot robot = new Robot();
                robot.keyPress(KeyEvent.VK_WINDOWS);
                robot.keyPress(KeyEvent.VK_D);
                robot.keyRelease(KeyEvent.VK_D);
                robot.keyRelease(KeyEvent.VK_WINDOWS);
            } catch (AWTException e) {
                System.out.println(e);
            }
        } else if (TransferData.getInstance().getSelector() == 2) {
            LinkedList<String> list = TransferData.getInstance().getListWindowToMin();
            if (!list.isEmpty()) {
                for (String i : list) {
                    WinDef.HWND hwnd = new WinDef.HWND(new Pointer(Long.decode(i.substring(7))));
                    user32.ShowWindow(hwnd, WinUser.SW_MINIMIZE);
                }
            }
        }
    }

    private void closeWindow() {
        if (!(stageSOSwindow == null)) {
            stageSOSwindow.close();
        }
    }

    @FXML
    private void exclamationClck() throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("Feedback.fxml"));
        Parent root = loader.load();
        Stage stage = new Stage();
        stage.setScene(new Scene(root));
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.showAndWait();
    }

}
