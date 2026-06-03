package by.mcsaltine.dorohin_is44;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Paint;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.*;

public class TovarListController implements Initializable {

    @FXML private Label fio;
    @FXML private VBox cardContainer2;
    @FXML private ComboBox<String> proizvoditeli;
    @FXML private ComboBox<String> type;
    @FXML private ComboBox<String> filter;
    @FXML private TextField poisk;
    @FXML private Button addButton;
    @FXML private Button openZakaz;

    private User currentUser;
    private List<Tovar> allTovars;
    private ObservableList<Tovar> observableTovars;
    private FilteredList<Tovar> filteredTovars;

    // Текущие параметры
    private String currentManufacturer = "Все производители";
    private String currentSearchText = "";
    private String currentSortType = "price";
    private boolean sortAscending = true;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("TovarListController initialized");

        initComboBoxes();
        initSearchAndFilters();

        if (addButton != null) {
            addButton.setOnAction(e -> openAddWindow());
            addButton.setVisible(false);
            addButton.setManaged(false);
        }
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        System.out.println("User set: " + user.getName() + ", Role: " + user.getRole());

        setupInterfaceByRole();
        fio.setText(user.getName());
        loadTovars();
        if(!user.canSortAndFilter()){
            openZakaz.setVisible(false);
        }else  openZakaz.setVisible(true);
    }

    private void setupInterfaceByRole() {
        if (currentUser == null) return;
        boolean canSortAndFilter = currentUser.canSortAndFilter();
        boolean canEdit = currentUser.canEditProducts();

        proizvoditeli.setVisible(canSortAndFilter);
        proizvoditeli.setManaged(canSortAndFilter);
        type.setVisible(canSortAndFilter);
        type.setManaged(canSortAndFilter);
        filter.setVisible(canSortAndFilter);
        filter.setManaged(canSortAndFilter);
        poisk.setVisible(canSortAndFilter);
        poisk.setManaged(canSortAndFilter);

        if (addButton != null) {
            addButton.setVisible(canEdit);
            addButton.setManaged(canEdit);
        }
    }

    private void loadTovars() {
        allTovars = TovarDAO.all();
        observableTovars = FXCollections.observableArrayList(allTovars);
        filteredTovars = new FilteredList<>(observableTovars, p -> true);
        refreshTovarList();
    }

    private void initComboBoxes() {
        proizvoditeli.getItems().clear();
        proizvoditeli.getItems().add("Все производители");

        if (allTovars != null && !allTovars.isEmpty()) {
            allTovars.stream()
                    .map(Tovar::getProizvoditel)
                    .filter(Objects::nonNull)
                    .distinct()
                    .sorted()
                    .forEach(proizvoditeli.getItems()::add);
        }

        proizvoditeli.setValue("Все производители");

        type.getItems().clear();
        type.getItems().addAll("По цене", "По количеству", "По скидке");
        type.setValue("По цене");

        filter.getItems().clear();
        filter.getItems().addAll("По возрастанию", "По убыванию");
        filter.setValue("По возрастанию");

        proizvoditeli.valueProperty().addListener((obs, old, val) -> {
            if (val != null && currentUser != null && currentUser.canSortAndFilter()) {
                currentManufacturer = val;
                applyFilterAndSort();
            }
        });

        type.valueProperty().addListener((obs, old, val) -> {
            if (val != null && currentUser != null && currentUser.canSortAndFilter()) {
                if (val.equals("По цене")) currentSortType = "price";
                else if (val.equals("По количеству")) currentSortType = "count";
                else if (val.equals("По скидке")) currentSortType = "sale";
                applyFilterAndSort();
            }
        });

        filter.valueProperty().addListener((obs, old, val) -> {
            if (val != null && currentUser != null && currentUser.canSortAndFilter()) {
                sortAscending = val.equals("По возрастанию");
                applyFilterAndSort();
            }
        });
    }

    private void initSearchAndFilters() {
        if (poisk != null) {
            poisk.textProperty().addListener((obs, old, val) -> {
                if (currentUser != null && currentUser.canSortAndFilter()) {
                    currentSearchText = val != null ? val.toLowerCase().trim() : "";
                    applyFilterAndSort();
                }
            });
        }
    }

    private void applyFilterAndSort() {
        if (filteredTovars == null) return;

        if (currentUser != null && currentUser.canSortAndFilter()) {
            filteredTovars.setPredicate(this::filterPredicate);

            List<Tovar> filteredList = new ArrayList<>(filteredTovars);
            sortTovarList(filteredList);
            displayTovars(filteredList);
        } else {
            displayTovars(new ArrayList<>(observableTovars));
        }
    }

    private boolean filterPredicate(Tovar tovar) {
        if (currentManufacturer != null && !currentManufacturer.equals("Все производители") &&
                !currentManufacturer.equals(tovar.getProizvoditel())) {
            return false;
        }

        if (currentSearchText != null && !currentSearchText.isEmpty()) {
            return searchInTovar(tovar);
        }

        return true;
    }

    private boolean searchInTovar(Tovar tovar) {
        return (tovar.getArticul() != null && tovar.getArticul().toLowerCase().contains(currentSearchText)) ||
                (tovar.getName() != null && tovar.getName().toLowerCase().contains(currentSearchText)) ||
                (tovar.getCategori() != null && tovar.getCategori().toLowerCase().contains(currentSearchText)) ||
                (tovar.getProizvoditel() != null && tovar.getProizvoditel().toLowerCase().contains(currentSearchText)) ||
                (tovar.getPostavsik() != null && tovar.getPostavsik().toLowerCase().contains(currentSearchText)) ||
                (tovar.getIe() != null && tovar.getIe().toLowerCase().contains(currentSearchText)) ||
                (tovar.getDescription() != null && tovar.getDescription().toLowerCase().contains(currentSearchText));
    }

    private void sortTovarList(List<Tovar> list) {
        if (currentUser == null || !currentUser.canSortAndFilter()) return;

        Comparator<Tovar> comparator = null;

        switch (currentSortType) {
            case "price":
                comparator = Comparator.comparingDouble(Tovar::getPrice);
                break;
            case "count":
                comparator = Comparator.comparingInt(Tovar::getCount);
                break;
            case "sale":
                comparator = Comparator.comparingInt(Tovar::getSale);
                break;
        }

        if (comparator != null) {
            if (!sortAscending) {
                comparator = comparator.reversed();
            }
            list.sort(comparator);
        }
    }

    private void displayTovars(List<Tovar> tovars) {
        Platform.runLater(() -> {
            cardContainer2.getChildren().clear();

            if (tovars == null || tovars.isEmpty()) {
                Label noResultsLabel = new Label("Товары не найдены");
                noResultsLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: gray;");
                noResultsLabel.setAlignment(Pos.CENTER);
                cardContainer2.getChildren().add(noResultsLabel);
            } else {
                boolean canEdit = currentUser != null && currentUser.canEditProducts();
                for (Tovar t : tovars) {
                    cardContainer2.getChildren().add(createCard(t, canEdit));
                }
            }
        });
    }

    private void refreshTovarList() {
        applyFilterAndSort();
    }

    @FXML
    void openAddWindow() {
        if (currentUser == null || !currentUser.canEditProducts()) {
            showErrorAlert("Ошибка", "У вас нет прав для добавления товаров");
            return;
        }

        if (EditTovarController.currentStage != null && EditTovarController.currentStage.isShowing()) {
            EditTovarController.currentStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/editTovar.fxml"));
            Parent root = loader.load();

            EditTovarController controller = loader.getController();
            controller.setMode(EditTovarController.MODE_ADD);
            controller.setOnSaveCallback(() -> {
                loadTovars();
                initComboBoxes();
                applyFilterAndSort();
            });

            Stage stage = new Stage();
            EditTovarController.currentStage = stage;

            stage.setTitle("Добавление нового товара");
            stage.setScene(new Scene(root, 600, 800));

            stage.setOnCloseRequest(e -> {
                EditTovarController.currentStage = null;
            });

            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showErrorAlert("Ошибка", "Не удалось открыть окно добавления: " + e.getMessage());
        }
    }

    void openEdit(Tovar tovar) {
        if (currentUser == null || !currentUser.canEditProducts()) {
            showErrorAlert("Ошибка", "У вас нет прав для редактирования товаров");
            return;
        }

        if (EditTovarController.currentStage != null && EditTovarController.currentStage.isShowing()) {
            EditTovarController.currentStage.toFront();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/editTovar.fxml"));
            Parent root = loader.load();

            EditTovarController controller = loader.getController();
            controller.setMode(EditTovarController.MODE_EDIT);
            controller.setTovar(tovar);
            controller.setOnSaveCallback(() -> {
                loadTovars();
                initComboBoxes();
                applyFilterAndSort();
            });

            Stage stage = new Stage();
            EditTovarController.currentStage = stage;

            stage.setTitle("Редактирование товара - " + tovar.getName());
            stage.setScene(new Scene(root, 600, 800));

            stage.setOnCloseRequest(e -> {
                EditTovarController.currentStage = null;
            });

            stage.show();

        } catch (IOException e) {
            e.printStackTrace();
            showErrorAlert("Ошибка", "Не удалось открыть окно редактирования: " + e.getMessage());
        }
    }

    private void deleteTovar(Tovar tovar) {
        if (currentUser == null || !currentUser.canEditProducts()) {
            showErrorAlert("Ошибка", "У вас нет прав для удаления товаров");
            return;
        }

        Alert confirmAlert = new Alert(Alert.AlertType.CONFIRMATION);
        confirmAlert.setTitle("Подтверждение удаления");
        confirmAlert.setHeaderText("Удаление товара");
        confirmAlert.setContentText("Вы действительно хотите удалить товар \"" + tovar.getName() + "\"?\n\nЭто действие нельзя отменить!");

        ButtonType buttonYes = new ButtonType("Да, удалить");
        ButtonType buttonNo = new ButtonType("Нет, отмена", ButtonBar.ButtonData.CANCEL_CLOSE);
        confirmAlert.getButtonTypes().setAll(buttonYes, buttonNo);

        Optional<ButtonType> result = confirmAlert.showAndWait();

        if (result.isPresent() && result.get() == buttonYes) {
            if (deleteTovarFromDatabase(tovar)) {
                deleteTovarImage(tovar.getPhoto());
                showAlert("Успех", "Товар \"" + tovar.getName() + "\" успешно удален", Alert.AlertType.INFORMATION);
                loadTovars();
                initComboBoxes();
                applyFilterAndSort();
            } else {
                showAlert("Ошибка", "Не удалось удалить товар \"" + tovar.getName() + "\"", Alert.AlertType.ERROR);
            }
        }
    }

    private boolean deleteTovarFromDatabase(Tovar tovar) {
        String sql = "DELETE FROM tovar WHERE tovar_id = ?";

        try (java.sql.Connection conn = DatabaseConnection.getConn();
             java.sql.PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, tovar.getId());
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (java.sql.SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void deleteTovarImage(String imageName) {
        if (imageName == null || imageName.isEmpty() || imageName.equals("picture.png")) {
            return;
        }

        try {
            String projectPath = System.getProperty("user.dir");
            String imagePath = projectPath + "/src/main/resources/image/" + imageName;
            File imageFile = new File(imagePath);
            if (imageFile.exists()) {
                imageFile.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ОСНОВНОЙ МЕТОД createCard с двумя параметрами
    HBox createCard(Tovar t, boolean canEdit) {
        HBox cardContainer = new HBox(10);
        cardContainer.setAlignment(Pos.CENTER_LEFT);

        HBox cardContent = new HBox(40);
        cardContent.setStyle("-fx-padding:20");

        final Tovar currentTovar = t;

        if (canEdit) {
            cardContent.setOnMouseClicked(event -> openEdit(currentTovar));
            cardContent.setOnMouseEntered(e -> {
                cardContent.setStyle("-fx-padding:20; -fx-background-color: #F5F5DC; -fx-cursor: hand;");
            });
            cardContent.setOnMouseExited(e -> {
                cardContent.setStyle("-fx-padding:20");
            });
        }

        ImageView imageView = loadImageSafely(t.getPhoto());
        imageView.setFitHeight(200);
        imageView.setFitWidth(300);
        imageView.setPreserveRatio(true);

        VBox mainInfo = new VBox(3);
        mainInfo.setStyle("-fx-max-width: 550; -fx-min-width: 550;-fx-padding:20; -fx-border-color: #B8860B; -fx-border-radius: 10");
        HBox titleCard = new HBox(20);
        Label type = new Label(t.getCategori() + " | ");
        type.setStyle("-fx-font-weight: bold; -fx-text-fill:#B8860B ");
        Label name = new Label(t.getName());
        name.setStyle("-fx-font-weight: bold; -fx-text-fill:#B8860B");
        titleCard.getChildren().addAll(type, name);

        Label descriptionTitle = new Label("Описание товара: ");
        Label description = new Label(t.getDescription() != null ? t.getDescription() : "");
        description.setWrapText(true);

        Label proizvod = new Label("Производитель: " + (t.getProizvoditel() != null ? t.getProizvoditel() : ""));
        Label postavsik = new Label("Поставщик: " + (t.getPostavsik() != null ? t.getPostavsik() : ""));

        HBox priceContainer = new HBox(3);
        Label priceName = new Label("Цена: ");
        Text price = new Text(String.format("%.2f", t.getPrice()) + " р ");

        if(t.getSale() > 0){
            price.setStrikethrough(true);
            price.setFill(Paint.valueOf("red"));
            double salePrice = t.getPrice() - (t.getPrice() * t.getSale() / 100);
            Text price2 = new Text(String.format(" %.2f р", salePrice));
            priceContainer.getChildren().addAll(priceName, price, price2);
        } else {
            priceContainer.getChildren().addAll(priceName, price);
        }

        Label ei = new Label("Единица измерения: " + (t.getIe() != null ? t.getIe() : ""));
        Label kolNaSklade = new Label("Количество на складе: " + t.getCount());

        mainInfo.getChildren().addAll(titleCard, descriptionTitle, description,
                proizvod, postavsik, priceContainer, ei, kolNaSklade);

        VBox saleContainer = new VBox(3);
        Label saleTitle = new Label("Действующая скидка:");
        Label sale = new Label(t.getSale() + "%");
        saleContainer.getChildren().addAll(saleTitle, sale);
        saleContainer.setAlignment(Pos.CENTER);
        if(t.getSale() > 12){
            saleContainer.setStyle("-fx-padding:20; -fx-background-color: #F4A460");
        } else {
            saleContainer.setStyle("-fx-border-color: #B8860B; -fx-border-radius: 10; -fx-padding:20;");
        }

        cardContent.getChildren().addAll(imageView, mainInfo, saleContainer);
        cardContainer.getChildren().add(cardContent);

        if (canEdit) {
            Button deleteButton = new Button("✖ Удалить");
            deleteButton.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-size: 14px; -fx-cursor: hand; -fx-padding: 10 20;");
            deleteButton.setOnAction(e -> deleteTovar(currentTovar));
            cardContainer.getChildren().add(deleteButton);
        }

        return cardContainer;
    }

    private ImageView loadImageSafely(String photoName) {
        ImageView imageView = new ImageView();
        imageView.setFitHeight(200);
        imageView.setFitWidth(300);
        imageView.setPreserveRatio(true);

        if (photoName == null || photoName.isEmpty()) {
            setDefaultImage(imageView);
            return imageView;
        }

        try {
            java.net.URL imageUrl = getClass().getResource("/image/" + photoName);
            if (imageUrl != null) {
                Image image = new Image(imageUrl.toExternalForm());
                imageView.setImage(image);
            } else {
                String projectPath = System.getProperty("user.dir");
                String imagePath = projectPath + "/src/main/resources/image/" + photoName;
                File imageFile = new File(imagePath);
                if (imageFile.exists()) {
                    Image image = new Image(imageFile.toURI().toString());
                    imageView.setImage(image);
                } else {
                    setDefaultImage(imageView);
                }
            }
        } catch (Exception e) {
            setDefaultImage(imageView);
        }

        return imageView;
    }

    private void setDefaultImage(ImageView imageView) {
        try {
            java.net.URL defaultUrl = getClass().getResource("/image/picture.png");
            if (defaultUrl != null) {
                Image defaultImage = new Image(defaultUrl.toExternalForm());
                imageView.setImage(defaultImage);
            }
        } catch (Exception e) {
            System.out.println("Could not load default image picture.png");
        }
    }

    private void showAlert(String title, String content, Alert.AlertType type) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    private void showErrorAlert(String title, String content) {
        showAlert(title, content, Alert.AlertType.ERROR);
    }

    @FXML
    void exit(){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/hello-view.fxml"));
            Parent parent = loader.load();
            Scene scene = new Scene(parent);
            Stage stage = (Stage) fio.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Авторизация");
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void openZakaz() {
        if (currentUser == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/zakazList.fxml"));
            Parent parent = loader.load();

            ZakazController controller = loader.getController();
            controller.setCurrentUser(currentUser);

            Stage stage = (Stage) fio.getScene().getWindow();
            stage.setScene(new Scene(parent));
            stage.setTitle("Список заказов");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}