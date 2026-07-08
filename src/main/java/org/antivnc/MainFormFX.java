package org.antivnc;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import javax.imageio.ImageIO;
import java.awt.*;
import java.io.IOException;
import java.util.Objects;

public class MainFormFX extends Application {

    @Override
    public void stop() {
        Platform.exit();
        System.exit(0);
    }

    @Override
    public void start(Stage stage) {
        FXMLLoader fxmlLoader = new FXMLLoader(MainFormFX.class.getResource("Form.fxml"));
        try {
            Scene scene = new Scene(fxmlLoader.load(), 320, 120);
            stage.setScene(scene);
            stage.getIcons().add(new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/tray-shirt.png"))));
        } catch (NullPointerException | IOException e) {
            e.fillInStackTrace();
        }

        Platform.setImplicitExit(true);
        stage.setResizable(false);
        stage.setTitle("AntiVNC");
        tray(stage);

        stage.setOnCloseRequest(windowEvent -> {
            stop();
        });
        stage.show();
    }

    private void tray(Stage stage) {

        if (!SystemTray.isSupported()) {
            return;
        }
        Platform.setImplicitExit(false);
        stage.iconifiedProperty().addListener((obs, oldValue, iconified) -> {
            if (iconified) {
                Platform.runLater(() -> {
                    stage.hide();
                    stage.setIconified(false);
                });
            }
        });
        try {
            SystemTray tray = SystemTray.getSystemTray();//
            java.net.URL imageUrl = MainFormFX.class.getResource("/images/tray-shirt.png");
            assert imageUrl != null;
            java.awt.Image image = ImageIO.read(imageUrl);
            TrayIcon trayIcon = getTrayIcon(stage, image, tray);
            tray.add(trayIcon);
            stage.setOnCloseRequest(event -> {
                event.consume();
                stage.hide();
            });
            stage.show();

        } catch (AWTException | IOException | IllegalArgumentException e) {
            e.fillInStackTrace();
        }
    }

    private static TrayIcon getTrayIcon(Stage stage, java.awt.Image image, SystemTray tray) {
        TrayIcon trayIcon = new TrayIcon(image, "AntiVNC");

        PopupMenu menu = new PopupMenu();

        MenuItem openItem = new MenuItem("Развернуть");
        openItem.addActionListener(e -> Platform.runLater(() -> {
            if (!stage.isShowing()) {
                stage.show();
            }

            stage.setIconified(false);
            stage.toFront();
            stage.requestFocus();
        }));

        MenuItem exitItem = new MenuItem("Выход");
        exitItem.addActionListener(e -> {
            tray.remove(trayIcon);
            Platform.exit();
        });

        menu.add(openItem);
        menu.add(exitItem);

        trayIcon.setPopupMenu(menu);
        return trayIcon;
    }
}