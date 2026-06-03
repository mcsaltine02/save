package by.mcsaltine.dorohin_is44;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

import static by.mcsaltine.dorohin_is44.UserDAO.all;

public class HelloController {
    @FXML
    TextField login;
    @FXML TextField pass;
    @FXML Label err;

    private User currentUser; // Храним текущего пользователя

    @FXML
    void avtoriz(){
        String email = login.getText();
        String password = pass.getText();

        // Ищем пользователя по email и паролю
        User user = UserDAO.findByCredentials(email, password);

        if (user != null) {
            currentUser = user;
            System.out.println("Welcome: " + user.getName());
            System.out.println("Role: " + user.getRole());
            System.out.println("Can edit: " + user.canEditProducts());
            System.out.println("Can sort/filter: " + user.canSortAndFilter());

            toListTovar(user);
        } else {
            err.setVisible(true);
        }
    }

    @FXML
    void voiti(){
        User unauthorizedUser = new User(
                0,
                "Неавторизованный клиент",
                "Гость",
                "guest@guest.ru",
                ""
        );

        currentUser = unauthorizedUser;
        System.out.println("Welcome: " + unauthorizedUser.getName());
        System.out.println("Role: " + unauthorizedUser.getRole());
        System.out.println("Can edit: " + unauthorizedUser.canEditProducts());
        System.out.println("Can sort/filter: " + unauthorizedUser.canSortAndFilter());

        toListTovar(unauthorizedUser);
    }

    void toListTovar(User user){
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/by/mcsaltine/dorohin_is44/tovarList.fxml"));
            Parent parent = loader.load();
            Scene scene = new Scene(parent);

            TovarListController tovarListController = loader.getController();
            tovarListController.setCurrentUser(user); // Передаем пользователя

            Stage stage = (Stage) login.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Список товаров");
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}