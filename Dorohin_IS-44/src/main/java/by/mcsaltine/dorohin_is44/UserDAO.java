package by.mcsaltine.dorohin_is44;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    public static List<User> all(){
        List<User> users = new ArrayList<>();
        String sql = """
                select u.user_id, r.name as role, u.name, u.email, u.password
                from users u 
                left join roles r on u.role = r.role_id
                """;

        try(Statement st = DatabaseConnection.getConn().createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            while(rs.next()){
                User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("role"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );
                users.add(user);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return users;
    }

    // Новый метод для поиска пользователя по email и паролю
    public static User findByCredentials(String email, String password) {
        String sql = """
                select u.user_id, r.name as role, u.name, u.email, u.password
                from users u 
                left join roles r on u.role = r.role_id
                where u.email = '%s' and u.password = '%s'
                """.formatted(email, password);

        try(Statement st = DatabaseConnection.getConn().createStatement();
            ResultSet rs = st.executeQuery(sql)) {

            if(rs.next()){
                return new User(
                        rs.getInt("user_id"),
                        rs.getString("role"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return null;
    }
}
