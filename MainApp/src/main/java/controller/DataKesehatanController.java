package com.example.project.controller;

import com.example.project.model.DataKesehatan;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.time.LocalDate;

public class DataKesehatanController {

    @FXML
    private TableView<DataKesehatan> tableView;
    @FXML
    private TableColumn<DataKesehatan, String> colNama;
    @FXML
    private TableColumn<DataKesehatan, LocalDate> colTanggal;
    @FXML
    private TableColumn<DataKesehatan, Double> colSuhu;
    @FXML
    private TableColumn<DataKesehatan, String> colKeterangan;

    @FXML
    private TextField txtNama;
    @FXML
    private DatePicker datePicker;
    @FXML
    private Slider sliderSuhu;
    @FXML
    private TextArea txtKeterangan;

    @FXML
    private Button btnTambah, btnUpdate, btnHapus, btnClear;

    private final ObservableList<DataKesehatan> dataList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNama.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getNama()));
        colTanggal.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getTanggal()));
        colSuhu.setCellValueFactory(c -> new javafx.beans.property.SimpleObjectProperty<>(c.getValue().getSuhuTubuh()));
        colKeterangan.setCellValueFactory(c -> new javafx.beans.property.SimpleStringProperty(c.getValue().getKeterangan()));

        tableView.setItems(dataList);

        sliderSuhu.setMin(35);
        sliderSuhu.setMax(42);
        sliderSuhu.setValue(36.5);
        sliderSuhu.setShowTickLabels(true);
        sliderSuhu.setShowTickMarks(true);
    }

    @FXML
    private void handleTambah() {
        String nama = txtNama.getText();
        LocalDate tanggal = datePicker.getValue();
        double suhu = sliderSuhu.getValue();
        String ket = txtKeterangan.getText();

        if (!nama.isEmpty() && tanggal != null && !ket.isEmpty()) {
            dataList.add(new DataKesehatan(nama, tanggal, suhu, ket));
            clearForm();
        } else {
            showAlert("Input tidak lengkap!");
        }
    }

    @FXML
    private void handleUpdate() {
        DataKesehatan selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            selected.setNama(txtNama.getText());
            selected.setTanggal(datePicker.getValue());
            selected.setSuhuTubuh(sliderSuhu.getValue());
            selected.setKeterangan(txtKeterangan.getText());
            tableView.refresh();
        } else {
            showAlert("Pilih data yang ingin diubah!");
        }
    }

    @FXML
    private void handleHapus() {
        DataKesehatan selected = tableView.getSelectionModel().getSelectedItem();
        if (selected != null) {
            dataList.remove(selected);
        } else {
            showAlert("Pilih data yang ingin dihapus!");
        }
    }

    @FXML
    private void handleClear() {
        clearForm();
    }

    private void clearForm() {
        txtNama.clear();
        datePicker.setValue(null);
        sliderSuhu.setValue(36.5);
        txtKeterangan.clear();
    }

    private void showAlert(String msg) {
        new Alert(Alert.AlertType.WARNING, msg, ButtonType.OK).showAndWait();
    }
}