package org.antivnc;

import com.sun.jna.platform.win32.User32;
import com.sun.jna.platform.win32.WinDef;
import com.sun.jna.platform.win32.WinUser;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;


public class LoadWindowsToList {
    private static User32 user32 = User32.INSTANCE;

    @FXML
    private ListView<CheckBox> listView;
    @FXML
    private Button buttRefresh;

    @FXML
    private void initialize() {
        try {
            Image image = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/images/refresh.png")));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(16);
            imageView.setFitHeight(16);
            buttRefresh.setGraphic(imageView);
        } catch (NullPointerException e) {
            System.out.println("Отсутствует файл " + e.getMessage());
        }
        addList();
    }

    private void addList() {

        for (Map.Entry<WinDef.HWND, String> i : getAllWindows().entrySet()) {
            CheckBox checkBox = new CheckBox(i.getValue() + " (" + i.getKey() + ")");
            checkBox.setId(i.getKey().toString());
            if(TransferData.getInstance().getListWindowToMin().contains(i.getKey().toString())) {
                checkBox.setSelected(true);
            }
            listView.getItems().add(checkBox);
        }
    }

    private void clearList() {
        listView.getItems().clear();
    }

    private LinkedHashMap<WinDef.HWND, String> getAllWindows() {
        LinkedHashMap<WinDef.HWND, String> list = new LinkedHashMap<>();
        user32.EnumWindows((hwnd, data) -> {

            // Проверяем, видно ли окно
            if (user32.IsWindowVisible(hwnd)) {
                char[] windowText = new char[512];
                user32.GetWindowText(hwnd, windowText, 512);
                String title = new String(windowText).trim();

                // Проверяем, что у окна есть заголовок и оно не свернуто
                if (!title.isEmpty()) {
                    WinUser.WINDOWPLACEMENT placement = new WinUser.WINDOWPLACEMENT();
                    user32.GetWindowPlacement(hwnd, placement);

                    // SW_SHOWMINIMIZED = 2 (свернуто). Если не равно 2 — окно развернуто
                    if (placement.showCmd != 2) {
                        list.put(hwnd, title);
                    }
                }
            }
            return true; // Продолжить перебор
        }, null);
        return list;
    }

    @FXML
    private void refreshList() {
        clearList();
        addList();
    }

    @FXML
    private void okChoice() {
        LinkedList<String> idList = new LinkedList<>();
        for (CheckBox i : listView.getItems()) {
            if (i.isSelected()) {
                idList.add(i.getId());
            }
            TransferData.getInstance().setListWindowToMin(idList);
        }
        Stage stage = (Stage) listView.getScene().getWindow();
        stage.close();
    }


}
