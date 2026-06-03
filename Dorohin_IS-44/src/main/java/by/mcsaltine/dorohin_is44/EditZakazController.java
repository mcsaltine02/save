package by.mcsaltine.dorohin_is44;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;
import java.time.LocalDate;
import java.util.List;

public class EditZakazController {

    public static final int MODE_EDIT = 0;
    public static final int MODE_ADD = 1;

    @FXML private ComboBox<String> statusCombo;
    @FXML private ComboBox<String> pvzCombo;
    @FXML private ComboBox<String> clientCombo;
    @FXML private DatePicker zakazDatePicker;
    @FXML private DatePicker dostavkaDatePicker;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;

    private Zakaz currentZakaz;
    private Runnable onSaveCallback;
    private int mode = MODE_EDIT;
    public static Stage currentStage = null;

    @FXML
    void initialize() {
        loadComboBoxData();

        saveButton.setOnAction(e -> saveZakaz());
        cancelButton.setOnAction(e -> closeWindow());

        // Устанавливаем даты по умолчанию
        zakazDatePicker.setValue(LocalDate.now());
        dostavkaDatePicker.setValue(LocalDate.now().plusDays(7));
    }

    private void loadComboBoxData() {
        // Загружаем статусы
        List<String> statuses = ZakazDAO.getAllStatuses();
        statusCombo.getItems().addAll(statuses);

        // Загружаем адреса ПВЗ
        List<String> pvzAddresses = ZakazDAO.getAllPvzAddresses();
        pvzCombo.getItems().addAll(pvzAddresses);

        // Загружаем клиентов
        List<User> clients = ZakazDAO.getAllClients();
        for (User client : clients) {
            clientCombo.getItems().add(client.getName());
        }
    }

    public void setMode(int mode) {
        this.mode = mode;
        if (mode == MODE_ADD) {
            // Очищаем поля для нового заказа
            statusCombo.setValue(null);
            pvzCombo.setValue(null);
            clientCombo.setValue(null);
            zakazDatePicker.setValue(LocalDate.now());
            dostavkaDatePicker.setValue(LocalDate.now().plusDays(7));
        }
    }

    public void setZakaz(Zakaz zakaz) {
        this.currentZakaz = zakaz;
        this.mode = MODE_EDIT;

        statusCombo.setValue(zakaz.getStatus());
        pvzCombo.setValue(zakaz.getPvzAddress());
        clientCombo.setValue(zakaz.getClientName());
        zakazDatePicker.setValue(LocalDate.parse(zakaz.getZakazDate()));
        dostavkaDatePicker.setValue(LocalDate.parse(zakaz.getDostavkaDate()));
    }

    public void setOnSaveCallback(Runnable callback) {
        this.onSaveCallback = callback;
    }

    private void saveZakaz() {
        if (!validateFields()) {
            return;
        }

        try {
            if (mode == MODE_ADD) {
                // Находим ID клиента по имени
                List<User> clients = ZakazDAO.getAllClients();
                int clientId = -1;
                for (User client : clients) {
                    if (client.getName().equals(clientCombo.getValue())) {
                        clientId = client.getId();
                        break;
                    }
                }

                Zakaz newZakaz = new Zakaz(
                        0,
                        "",
                        statusCombo.getValue(),
                        pvzCombo.getValue(),
                        zakazDatePicker.getValue().toString(),
                        dostavkaDatePicker.getValue().toString(),
                        clientId,
                        clientCombo.getValue(),
                        ZakazDAO.generateCode()
                );

                if (ZakazDAO.insert(newZakaz)) {
                    showAlert("Успех", "Заказ успешно добавлен", Alert.AlertType.INFORMATION);
                    if (onSaveCallback != null) {
                        onSaveCallback.run();
                    }
                    closeWindow();
                } else {
                    showAlert("Ошибка", "Не удалось добавить заказ", Alert.AlertType.ERROR);
                }
            } else {
                // Обновляем существующий заказ
                List<User> clients = ZakazDAO.getAllClients();
                int clientId = -1;
                for (User client : clients) {
                    if (client.getName().equals(clientCombo.getValue())) {
                        clientId = client.getId();
                        break;
                    }
                }

                currentZakaz.setStatus(statusCombo.getValue());
                currentZakaz.setPvzAddress(pvzCombo.getValue());
                currentZakaz.setClientId(clientId);
                currentZakaz.setClientName(clientCombo.getValue());
                currentZakaz.setZakazDate(zakazDatePicker.getValue().toString());
                currentZakaz.setDostavkaDate(dostavkaDatePicker.getValue().toString());

                if (ZakazDAO.update(currentZakaz)) {
                    showAlert("Успех", "Заказ успешно обновлен", Alert.AlertType.INFORMATION);
                    if (onSaveCallback != null) {
                        onSaveCallback.run();
                    }
                    closeWindow();
                } else {
                    showAlert("Ошибка", "Не удалось обновить заказ", Alert.AlertType.ERROR);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Ошибка", "Произошла ошибка при сохранении", Alert.AlertType.ERROR);
        }
    }

    private boolean validateFields() {
        if (statusCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите статус заказа", Alert.AlertType.WARNING);
            return false;
        }
        if (pvzCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите пункт выдачи", Alert.AlertType.WARNING);
            return false;
        }
        if (clientCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите клиента", Alert.AlertType.WARNING);
            return false;
        }
        if (zakazDatePicker.getValue() == null) {
            showAlert("Ошибка", "Выберите дату заказа", Alert.AlertType.WARNING);
            return false;
        }
        if (dostavkaDatePicker.getValue() == null) {
            showAlert("Ошибка", "Выберите дату доставки", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }

    private void closeWindow() {
        Stage stage = (Stage) saveButton.getScene().getWindow();
        currentStage = null;
        stage.close();
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}