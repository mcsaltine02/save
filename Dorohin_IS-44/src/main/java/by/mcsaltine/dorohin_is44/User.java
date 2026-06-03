package by.mcsaltine.dorohin_is44;

public class User {
    Integer id;
    String role;
    String name;
    String email;
    String pass;

    public User(Integer id, String role, String name, String email, String pass) {
        this.id = id;
        this.role = role;
        this.name = name;
        this.email = email;
        this.pass = pass;
    }
    // Методы для проверки прав
    public boolean isAdmin() {
        return "Администратор".equals(role);
    }

    public boolean isManager() {
        return "Менеджер".equals(role);
    }

    public boolean isAuthorizedClient() {
        return "Авторизованный клиент".equals(role);
    }

    // Редактировать, удалять и добавлять может только Администратор
    public boolean canEditProducts() {
        return isAdmin();
    }

    // Сортировать и фильтровать могут Администратор, Менеджер и Авторизованный клиент
    public boolean canSortAndFilter() {
        return isAdmin() || isManager();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPass() {
        return pass;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", role='" + role + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", pass='" + pass + '\'' +
                '}';
    }
}
