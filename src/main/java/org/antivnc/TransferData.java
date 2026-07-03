package org.antivnc;

import java.math.BigInteger;
import java.util.LinkedList;

public class TransferData {
    private static final TransferData Instance = new TransferData();

    private TransferData() {
    }

    public static TransferData getInstance() {
        return Instance;
    }

    private LinkedList<String> listWindowToMin = new LinkedList<>();
    private int selector = 1; //Default

    public int getSelector() {
        return selector;
    }

    public void setSelector(int selector) {
        this.selector = selector;
    }

    public LinkedList<String> getListWindowToMin() {
        return listWindowToMin;
    }

    public void setListWindowToMin(LinkedList<String> temp) {
        listWindowToMin = temp;
    }
}
