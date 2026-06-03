package by.mcsaltine.dorohin_is44;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.sql.*;

public class EditTovarController {

    public static final int MODE_EDIT = 0;
    public static final int MODE_ADD = 1;

    @FXML private TextField articulField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> ieCombo;
    @FXML private TextField priceField;
    @FXML private ComboBox<String> postavshikCombo;
    @FXML private ComboBox<String> proizvoditelCombo;
    @FXML private ComboBox<String> categoryCombo;
    @FXML private TextField saleField;
    @FXML private TextField countField;
    @FXML private TextArea descriptionArea;
    @FXML private TextField photoField;
    @FXML private Button saveButton;
    @FXML private Button cancelButton;
    @FXML private Button chooseImageButton;
    @FXML private ImageView imagePreview;

    private Tovar currentTovar;
    private Runnable onSaveCallback;
    private File selectedImageFile;
    private int mode = MODE_EDIT;
    public static Stage currentStage = null;
    private boolean isInitialized = false;

    @FXML
    void initialize() {
        System.out.println("EditTovarController initialized");

        loadComboBoxData();

        chooseImageButton.setOnAction(e -> chooseImage());
        saveButton.setOnAction(e -> saveTovar());
        cancelButton.setOnAction(e -> closeWindow());

        // Валидация числовых полей
        priceField.textProperty().addListener((obs, old, val) -> {
            if (!val.matches("\\d*(\\.\\d*)?")) {
                priceField.setText(old);
            }
        });

        countField.textProperty().addListener((obs, old, val) -> {
            if (!val.matches("\\d*")) {
                countField.setText(val.replaceAll("[^\\d]", ""));
            }
        });

        saleField.textProperty().addListener((obs, old, val) -> {
            if (!val.matches("\\d*")) {
                saleField.setText(val.replaceAll("[^\\d]", ""));
            }
        });

        isInitialized = true;

        // Применяем режим после инициализации
        applyMode();
    }

    private void applyMode() {
        if (!isInitialized) return;

        if (mode == MODE_ADD) {
            clearFields();
            // Меняем заголовок окна через Platform.runLater
            Platform.runLater(() -> {
                Stage stage = (Stage) saveButton.getScene().getWindow();
                if (stage != null) {
                    stage.setTitle("Добавление нового товара");
                }
            });
        } else {
            if (currentTovar != null) {
                Platform.runLater(() -> {
                    Stage stage = (Stage) saveButton.getScene().getWindow();
                    if (stage != null) {
                        stage.setTitle("Редактирование товара - " + currentTovar.getName());
                    }
                });
            }
        }
    }

    public void setMode(int mode) {
        this.mode = mode;
        applyMode();
    }

    private void clearFields() {
        articulField.clear();
        nameField.clear();
        priceField.clear();
        countField.clear();
        saleField.clear();
        descriptionArea.clear();
        photoField.clear();
        ieCombo.setValue(null);
        postavshikCombo.setValue(null);
        proizvoditelCombo.setValue(null);
        categoryCombo.setValue(null);
        imagePreview.setImage(null);
        selectedImageFile = null;
    }

    private void chooseImage() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Выберите изображение");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );

        File file = fileChooser.showOpenDialog(null);
        if (file != null) {
            selectedImageFile = file;
            photoField.setText(file.getName());

            try {
                Image image = new Image(file.toURI().toString());
                imagePreview.setImage(image);
                imagePreview.setFitHeight(150);
                imagePreview.setFitWidth(150);
                imagePreview.setPreserveRatio(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void loadComboBoxData() {
        loadFromDatabase("SELECT name FROM ed_izmereniya", ieCombo);
        loadFromDatabase("SELECT name FROM postavshik", postavshikCombo);
        loadFromDatabase("SELECT name FROM proizvoditel", proizvoditelCombo);
        loadFromDatabase("SELECT name FROM category", categoryCombo);
    }

    private void loadFromDatabase(String sql, ComboBox<String> comboBox) {
        try (Connection conn = DatabaseConnection.getConn();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            comboBox.getItems().clear();
            while (rs.next()) {
                comboBox.getItems().add(rs.getString("name"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            showAlert("Ошибка", "Не удалось загрузить данные: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    public void setTovar(Tovar tovar) {
        this.currentTovar = tovar;
        this.mode = MODE_EDIT;

        articulField.setText(tovar.getArticul());
        nameField.setText(tovar.getName());
        priceField.setText(String.valueOf(tovar.getPrice()));
        countField.setText(String.valueOf(tovar.getCount()));
        saleField.setText(String.valueOf(tovar.getSale()));
        descriptionArea.setText(tovar.getDescription());
        photoField.setText(tovar.getPhoto());

        ieCombo.setValue(tovar.getIe());
        postavshikCombo.setValue(tovar.getPostavsik());
        proizvoditelCombo.setValue(tovar.getProizvoditel());
        categoryCombo.setValue(tovar.getCategori());

        loadImagePreview(tovar.getPhoto());

        applyMode();
    }

    private void loadImagePreview(String photoName) {
        if (photoName != null && !photoName.isEmpty()) {
            // Пробуем загрузить из ресурсов
            java.net.URL imageUrl = getClass().getResource("/image/" + photoName);
            if (imageUrl != null) {
                try {
                    Image image = new Image(imageUrl.toExternalForm());
                    imagePreview.setImage(image);
                    imagePreview.setFitHeight(150);
                    imagePreview.setFitWidth(150);
                    imagePreview.setPreserveRatio(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                // Пробуем загрузить из файловой системы
                try {
                    String projectPath = System.getProperty("user.dir");
                    String imagePath = projectPath + "/src/main/resources/image/" + photoName;
                    File imageFile = new File(imagePath);
                    if (imageFile.exists()) {
                        Image image = new Image(imageFile.toURI().toString());
                        imagePreview.setImage(image);
                        imagePreview.setFitHeight(150);
                        imagePreview.setFitWidth(150);
                        imagePreview.setPreserveRatio(true);
                    } else {
                        // Если не нашли, загружаем заглушку
                        loadDefaultPreview();
                    }
                } catch (Exception e) {
                    loadDefaultPreview();
                }
            }
        } else {
            loadDefaultPreview();
        }
    }

    private void loadDefaultPreview() {
        try {
            java.net.URL defaultUrl = getClass().getResource("/image/picture.png");
            if (defaultUrl != null) {
                Image defaultImage = new Image(defaultUrl.toExternalForm());
                imagePreview.setImage(defaultImage);
                imagePreview.setFitHeight(150);
                imagePreview.setFitWidth(150);
                imagePreview.setPreserveRatio(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setOnSaveCallback(Runnable callback) {
        this.onSaveCallback = callback;
    }

    private void saveTovar() {
        if (!validateFields()) {
            return;
        }

        // Блокируем кнопку сохранения, чтобы избежать повторных нажатий
        saveButton.setDisable(true);

        try {
            String imageName = saveImageFile();

            if (mode == MODE_ADD) {
                // Создаем новый товар
                Tovar newTovar = new Tovar(
                        0,
                        articulField.getText(),
                        nameField.getText(),
                        ieCombo.getValue(),
                        Double.parseDouble(priceField.getText()),
                        postavshikCombo.getValue(),
                        proizvoditelCombo.getValue(),
                        categoryCombo.getValue(),
                        Integer.parseInt(saleField.getText()),
                        Integer.parseInt(countField.getText()),
                        descriptionArea.getText(),
                        imageName != null ? imageName : "default.png"
                );

                if (insertTovarToDatabase(newTovar)) {
                    showAlert("Успех", "Товар успешно добавлен", Alert.AlertType.INFORMATION);
                    if (onSaveCallback != null) {
                        // Задержка перед обновлением списка
                        new Thread(() -> {
                            try {
                                Thread.sleep(300);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            Platform.runLater(() -> onSaveCallback.run());
                        }).start();
                    }
                    closeWindow();
                } else {
                    showAlert("Ошибка", "Не удалось добавить товар", Alert.AlertType.ERROR);
                    saveButton.setDisable(false);
                }
            } else {
                // Обновляем существующий товар
                if (imageName != null && !imageName.isEmpty()) {
                    if (currentTovar.getPhoto() != null && !currentTovar.getPhoto().equals(imageName)) {
                        deleteOldImage(currentTovar.getPhoto());
                    }
                    currentTovar.setPhoto(imageName);
                }

                currentTovar.setArticul(articulField.getText());
                currentTovar.setName(nameField.getText());
                currentTovar.setIe(ieCombo.getValue());
                currentTovar.setPrice(Double.parseDouble(priceField.getText()));
                currentTovar.setPostavsik(postavshikCombo.getValue());
                currentTovar.setProizvoditel(proizvoditelCombo.getValue());
                currentTovar.setCategori(categoryCombo.getValue());
                currentTovar.setSale(Integer.parseInt(saleField.getText()));
                currentTovar.setCount(Integer.parseInt(countField.getText()));
                currentTovar.setDescription(descriptionArea.getText());

                if (updateTovarInDatabase(currentTovar)) {
                    showAlert("Успех", "Товар успешно обновлен", Alert.AlertType.INFORMATION);
                    if (onSaveCallback != null) {
                        // Задержка перед обновлением списка
                        new Thread(() -> {
                            try {
                                Thread.sleep(300);
                            } catch (InterruptedException e) {
                                e.printStackTrace();
                            }
                            Platform.runLater(() -> onSaveCallback.run());
                        }).start();
                    }
                    closeWindow();
                } else {
                    showAlert("Ошибка", "Не удалось обновить товар", Alert.AlertType.ERROR);
                    saveButton.setDisable(false);
                }
            }
        } catch (NumberFormatException e) {
            showAlert("Ошибка", "Проверьте правильность числовых полей", Alert.AlertType.ERROR);
            saveButton.setDisable(false);
        } catch (Exception e) {
            e.printStackTrace();
            showAlert("Ошибка", "Произошла ошибка: " + e.getMessage(), Alert.AlertType.ERROR);
            saveButton.setDisable(false);
        }
    }

    private boolean insertTovarToDatabase(Tovar tovar) {
        String sql = "INSERT INTO tovar (articul, name, ed_izm, price, post, proizv, category, sale, count, description, image) " +
                "VALUES (?, ?, (SELECT ei_id FROM ed_izmereniya WHERE name=?), ?, " +
                "(SELECT post_id FROM postavshik WHERE name=?), " +
                "(SELECT proizv_id FROM proizvoditel WHERE name=?), " +
                "(SELECT category_id FROM category WHERE name=?), ?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tovar.getArticul());
            pstmt.setString(2, tovar.getName());
            pstmt.setString(3, tovar.getIe());
            pstmt.setDouble(4, tovar.getPrice());
            pstmt.setString(5, tovar.getPostavsik());
            pstmt.setString(6, tovar.getProizvoditel());
            pstmt.setString(7, tovar.getCategori());
            pstmt.setInt(8, tovar.getSale());
            pstmt.setInt(9, tovar.getCount());
            pstmt.setString(10, tovar.getDescription());
            pstmt.setString(11, tovar.getPhoto());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private String saveImageFile() {
        if (selectedImageFile == null) {
            if (mode == MODE_ADD) {
                // Для нового товара используем заглушку
                System.out.println("No image selected, using default picture.png");
                return "picture.png";
            }
            // Для редактирования возвращаем текущее имя файла
            return photoField.getText();
        }

        try {
            String projectPath = System.getProperty("user.dir");
            String targetPath = projectPath + "/src/main/resources/image/";

            File imageDir = new File(targetPath);
            if (!imageDir.exists()) {
                imageDir.mkdirs();
            }

            String extension = "";
            String fileName = selectedImageFile.getName();
            int dotIndex = fileName.lastIndexOf('.');
            if (dotIndex > 0) {
                extension = fileName.substring(dotIndex);
            }

            String newFileName = System.currentTimeMillis() + extension;
            Path target = Paths.get(targetPath + newFileName);

            Files.copy(selectedImageFile.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Image saved: " + newFileName);

            return newFileName;

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Ошибка", "Не удалось сохранить изображение: " + e.getMessage(), Alert.AlertType.ERROR);
            return mode == MODE_ADD ? "picture.png" : photoField.getText();
        }
    }


    private void deleteOldImage(String imageName) {
        // Не удаляем картинку-заглушку
        if (imageName == null || imageName.isEmpty() || imageName.equals("picture.png")) {
            System.out.println("Skipping deletion of default image: " + imageName);
            return;
        }

        try {
            String projectPath = System.getProperty("user.dir");
            String imagePath = projectPath + "/src/main/resources/image/" + imageName;
            File oldImage = new File(imagePath);
            if (oldImage.exists()) {
                boolean deleted = oldImage.delete();
                System.out.println("Old image deleted: " + deleted + " - " + imageName);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean updateTovarInDatabase(Tovar tovar) {
        String sql = "UPDATE tovar SET articul=?, name=?, ed_izm=(SELECT ei_id FROM ed_izmereniya WHERE name=?), " +
                "price=?, post=(SELECT post_id FROM postavshik WHERE name=?), " +
                "proizv=(SELECT proizv_id FROM proizvoditel WHERE name=?), " +
                "category=(SELECT category_id FROM category WHERE name=?), " +
                "sale=?, count=?, description=?, image=? WHERE tovar_id=?";

        try (Connection conn = DatabaseConnection.getConn();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, tovar.getArticul());
            pstmt.setString(2, tovar.getName());
            pstmt.setString(3, tovar.getIe());
            pstmt.setDouble(4, tovar.getPrice());
            pstmt.setString(5, tovar.getPostavsik());
            pstmt.setString(6, tovar.getProizvoditel());
            pstmt.setString(7, tovar.getCategori());
            pstmt.setInt(8, tovar.getSale());
            pstmt.setInt(9, tovar.getCount());
            pstmt.setString(10, tovar.getDescription());
            pstmt.setString(11, tovar.getPhoto());
            pstmt.setInt(12, tovar.getId());

            return pstmt.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean validateFields() {
        if (articulField.getText().isEmpty()) {
            showAlert("Ошибка", "Введите артикул", Alert.AlertType.WARNING);
            return false;
        }
        if (nameField.getText().isEmpty()) {
            showAlert("Ошибка", "Введите название", Alert.AlertType.WARNING);
            return false;
        }
        if (ieCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите единицу измерения", Alert.AlertType.WARNING);
            return false;
        }
        if (priceField.getText().isEmpty()) {
            showAlert("Ошибка", "Введите цену", Alert.AlertType.WARNING);
            return false;
        }
        if (postavshikCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите поставщика", Alert.AlertType.WARNING);
            return false;
        }
        if (proizvoditelCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите производителя", Alert.AlertType.WARNING);
            return false;
        }
        if (categoryCombo.getValue() == null) {
            showAlert("Ошибка", "Выберите категорию", Alert.AlertType.WARNING);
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