package by.mcsaltine.dorohin_is44;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;

public class ZakazController implements Initializable {

    @FXML private VBox cardContainer;
    @FXML private Button addButton;
    @FXML private Label fio;

    private User currentUser;
    private List<Zakaz> allZakazs;
    private ObservableList<Zakaz> observableZakazs;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        if (addButton != null) {
            addButton.setOnAction(e -> openAddWindow());
        }
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        fio.setText(user.getName());
        loadZakazs();
        setupInterface();
    }

    private void setupInterface() {
        if (currentUser == null) return;
        boolean canEdit = currentUser.canEditProducts();

        if (addButton != null) {
            addButton.setVisible(canEdit);
            addButton.setManaged(canEdit);
        }
    }

    private void loadZakazs() {
        allZakazs = ZakazDAO.all();
        observableZakazs = FXCollections.observableArrayList(allZakazs);
        displayZakazs();
    }

    private void displayZakazs() {
        Platform.runLater(() -> {
            cardContainer.getChildren().clear();

            if (observableZakazs == null || observableZakazs.isEmpty()) {
                Label noResultsLabel = new Label("Заказы не найдены");
                noResultsLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: gray;");
                noResultsLabel.setAlignment(Pos.CENTER);
                cardContainer.getChildren().add(noResultsLabel);
            } else {
                boolean canEdit = currentUser != null && currentUser.canEditProducts();
                for (Zakaz z : observableZakazs) {
                    cardContainer.getChildren().add(createCard(z, canEdit));
                }
            }
        });
    }

    private HBox createCard(Zakaz z, boolean canEdit) {
        HBox cardContainer = new HBox(10);
        cardContainer.setAlignment(Pos.CENTER_LEFT);
        cardContainer.setStyle("-fx-padding:10; -fx-border-color: #B8860B; -fx-border-radius: 10; -fx-background-color: #FFFFFF;");

        HBox cardContent = new HBox(20);
        cardContent.setStyle("-fx-padding:15");

        final Zakaz currentZakaz = z;

        if (canEdit) {
            cardContent.setOnMouseClicked(event -> openEditWindow(currentZakaz));
            cardContent.setOnMouseEntered(e -> {
                cardContent.setStyle("-fx-padding:15; -fx-background-color: #F5F5DC; -fx-cursor: hand;");
            });
            cardContent.setOnMouseExited(e -> {
                cardContent.setStyle("-fx-padding:15; -fx-background-color: #FFFFFF;");
            });
        }

        // Левая часть с информацией
        VBox infoBox = new VBox(8);
        infoBox.setStyle("-fx-padding:10;");

        Label articulLabel = new Label("Артикул: " + z.getArticul());
        articulLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        Label statusLabel = new Label("Статус: " + z.getStatus());
        statusLabel.setStyle("-fx-text-fill: " + ("Новый".equals(z.getStatus()) ? "#4CAF50" : "#2196F3"));

        Label pvzLabel = new Label("Пункт выдачи: " + z.getPvzAddress());
        Label dateLabel = new Label("Дата заказа: " + z.getZakazDate());
        Label clientLabel = new Label("Клиент: " + z.getClientName());

        infoBox.getChildren().addAll(articulLabel, statusLabel, pvzLabel, dateLabel, clientLabel);

        // Правая часть с датой доставки
        VBox deliveryBox = new VBox(5);
        deliveryBox.setAlignment(Pos.CENTER);
        deliveryBox.setStyle("-fx-padding:10; -fx-border-color: #DAA520; -fx-border-radius: 5; -fx-min-width: 150;");

        Label deliveryTitle = new Label("Дата доставки:");
        deliveryTitle.setStyle("-fx-font-weight: bold;");
        Label deliveryDate = new Label(z.getDostavkaDate());
        deliveryDate.setStyle("-fx-font-size: 16px; -fx-text-fill: #B8860B;");

        deliveryBox.getChildren().addAll(deliveryTitle, deliveryDate);

        cardContent.getChildren().addAll(infoBox, deliveryBox);
        cardContainer.getChildren().add(cardContent);

        // Кнопка удаления (только для админа)
        if (canEdit) {
            Button deleteButton = new Button("✖ Удалить");
            deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 12px; -fx-cursor: hand; -fx-padding: 5 10;");
            deleteButton.setOnAction(e -> deleteZakaz(currentZakaz));
            cardContainer.getChildren().add(deleteButton);
        }

        return cardContainer;
    }

    @FXML
    void openAddWindow() {
        if (!currentUser.canEditProducts()) {
            showAlert("Ошибка", "У вас нет прав для добавления заказов", Alert.AlertType.ERROR);
            return;
        }

        if (EditZakazController.currentStage != null && EditZakazController.currentStage.isShowing()) {
            EditZakazController.currentStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/editZakaz.fxml"));
            Parent root = loader.load();

            EditZakazController controller = loader.getController();
            controller.setMode(EditZakazController.MODE_ADD);
            controller.setOnSaveCallback(() -> {
                loadZakazs();
            });

            Stage stage = new Stage();
            EditZakazController.currentStage = stage;

            stage.setTitle("Добавление заказа");
            stage.setScene(new Scene(root, 500, 500));

            stage.setOnCloseRequest(e -> {
                EditZakazController.currentStage = null;
            });

            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка", "Не удалось открыть окно добавления", Alert.AlertType.ERROR);
        }
    }

    void openEditWindow(Zakaz zakaz) {
        if (!currentUser.canEditProducts()) {
            showAlert("Ошибка", "У вас нет прав для редактирования заказов", Alert.AlertType.ERROR);
            return;
        }

        if (EditZakazController.currentStage != null && EditZakazController.currentStage.isShowing()) {
            EditZakazController.currentStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/editZakaz.fxml"));
            Parent root = loader.load();

            EditZakazController controller = loader.getController();
            controller.setMode(EditZakazController.MODE_EDIT);
            controller.setZakaz(zakaz);
            controller.setOnSaveCallback(() -> {
                loadZakazs();
            });

            Stage stage = new Stage();
            EditZakazController.currentStage = stage;

            stage.setTitle("Редактирование заказа - " + zakaz.getArticul());
            stage.setScene(new Scene(root, 500, 500));

            stage.setOnCloseRequest(e -> {
                EditZakazController.currentStage = null;
            });

            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка", "Не удалось открыть окно редактирования", Alert.AlertType.ERROR);
        }
    }

    private void deleteZakaz(Zakaz zakaz) {
        if (!currentUser.canEditProducts()) {
            showAlert("Ошибка", "У вас нет прав для удаления заказов", Alert.AlertType.ERROR);
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Подтверждение удаления");
        confirmAlert.setHeaderText("Удаление заказа");
        confirmAlert.setContentText("Вы действительно хотите удалить заказ \"" + zakaz.getArticul() + "\"?\n\nЭто действие нельзя отменить!");

        ButtonType buttonYes = new ButtonType("Да, удалить");
        ButtonType buttonNo = new ButtonType("Нет, отмена", ButtonBar.ButtonData.CANCEL_CLOSE);
        confirmAlert.getButtonTypes().setAll(buttonYes, buttonNo);

        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == buttonYes) {
            if (ZakazDAO.delete(zakaz.getId())) {
                showAlert("Успех", "Заказ успешно удален", Alert.AlertType.INFORMATION);
                loadZakazs();
            } else {
                showAlert("Ошибка", "Не удалось удалить заказ", Alert.AlertType.ERROR);
            }
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    void backToTovar() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/tovarList.fxml"));
            Parent parent = loader.load();

            TovarListController controller = loader.getController();
            controller.setCurrentUser(currentUser);

            Stage stage = (Stage) cardContainer.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.setTitle("Список товаров");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}