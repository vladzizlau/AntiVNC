package org.antivnc;

import java.util.LinkedList;

public class TransferData {
    private static final TransferData Instance = new TransferData();
    private TransferData() { }
    public static TransferData getInstance() {
        return Instance;
    }

    private LinkedList<String> listWindowToMin = new LinkedList<>();
    private int minimizeWin = 0;
    private boolean selRedWindow = false;
    private boolean selSound = false;

    public LinkedList<String> getListWindowToMin() {
        return listWindowToMin;
    }
    public void setListWindowToMin(LinkedList<String> temp) {
        listWindowToMin = temp;
    }


    public int getMinimizeWin() {
        return minimizeWin;
    }

    public void setMinimizeWin(int selMinimizeWin) {
        this.minimizeWin = selMinimizeWin;
    }

    public boolean isSelRedWindow() {
        return selRedWindow;
    }

    public void setSelRedWindow(boolean selRedWindow) {
        this.selRedWindow = selRedWindow;
    }

    public boolean isSelSound() {
        return selSound;
    }

    public void setSelSound(boolean selSound) {
        this.selSound = selSound;
    }
}
