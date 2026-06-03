package by.mcsaltine.dorohin_is44;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ZakazDAO {

    public static List<Zakaz> all() {
        List<Zakaz> zakazs = new ArrayList<>();
        String sql = """
                SELECT z.zakaz_id, z.code, z.zakaz_date, z.dostavka_date, 
                       s.name as status, p.address as pvz_address, 
                       u.name as client_name, u.user_id as client_id
                FROM zakaz z
                LEFT JOIN status s ON z.status = s.status_id
                LEFT JOIN pvz p ON z.pvz = p.pvz_id
                LEFT JOIN users u ON z.client = u.user_id
                ORDER BY z.zakaz_id DESC
                """;

        try (Statement st = DatabaseConnection.getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Zakaz zakaz = new Zakaz(
                        rs.getInt("zakaz_id"),
                        "ZAKAZ-" + rs.getInt("code"),
                        rs.getString("status"),
                        rs.getString("pvz_address"),
                        rs.getDate("zakaz_date") != null ? rs.getDate("zakaz_date").toString() : "",
                        rs.getDate("dostavka_date") != null ? rs.getDate("dostavka_date").toString() : "",
                        rs.getInt("client_id"),
                        rs.getString("client_name"),
                        rs.getInt("code")
                );
                zakazs.add(zakaz);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return zakazs;
    }

    public static Zakaz getById(int id) {
        String sql = """
                SELECT z.zakaz_id, z.code, z.zakaz_date, z.dostavka_date, 
                       s.name as status, p.address as pvz_address, 
                       u.name as client_name, u.user_id as client_id
                FROM zakaz z
                LEFT JOIN status s ON z.status = s.status_id
                LEFT JOIN pvz p ON z.pvz = p.pvz_id
                LEFT JOIN users u ON z.client = u.user_id
                WHERE z.zakaz_id = ?
                """;

        try (PreparedStatement pstmt = DatabaseConnection.getConn().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Zakaz(
                        rs.getInt("zakaz_id"),
                        "ZAKAZ-" + rs.getInt("code"),
                        rs.getString("status"),
                        rs.getString("pvz_address"),
                        rs.getDate("zakaz_date") != null ? rs.getDate("zakaz_date").toString() : "",
                        rs.getDate("dostavka_date") != null ? rs.getDate("dostavka_date").toString() : "",
                        rs.getInt("client_id"),
                        rs.getString("client_name"),
                        rs.getInt("code")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean insert(Zakaz zakaz) {
        String sql = "INSERT INTO zakaz (zakaz_date, dostavka_date, pvz, client, code, status) " +
                "VALUES (?, ?, (SELECT pvz_id FROM pvz WHERE address = ?), ?, ?, " +
                "(SELECT status_id FROM status WHERE name = ?))";

        try (PreparedStatement pstmt = DatabaseConnection.getConn().prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(zakaz.getZakazDate()));
            pstmt.setDate(2, Date.valueOf(zakaz.getDostavkaDate()));
            pstmt.setString(3, zakaz.getPvzAddress());
            pstmt.setInt(4, zakaz.getClientId());
            pstmt.setInt(5, zakaz.getCode());
            pstmt.setString(6, zakaz.getStatus());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean update(Zakaz zakaz) {
        String sql = "UPDATE zakaz SET zakaz_date=?, dostavka_date=?, " +
                "pvz=(SELECT pvz_id FROM pvz WHERE address=?), " +
                "client=?, status=(SELECT status_id FROM status WHERE name=?) " +
                "WHERE zakaz_id=?";

        try (PreparedStatement pstmt = DatabaseConnection.getConn().prepareStatement(sql)) {
            pstmt.setDate(1, Date.valueOf(zakaz.getZakazDate()));
            pstmt.setDate(2, Date.valueOf(zakaz.getDostavkaDate()));
            pstmt.setString(3, zakaz.getPvzAddress());
            pstmt.setInt(4, zakaz.getClientId());
            pstmt.setString(5, zakaz.getStatus());
            pstmt.setInt(6, zakaz.getId());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean delete(int id) {
        String sql = "DELETE FROM zakaz WHERE zakaz_id=?";

        try (PreparedStatement pstmt = DatabaseConnection.getConn().prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static List<String> getAllStatuses() {
        List<String> statuses = new ArrayList<>();
        String sql = "SELECT name FROM status";

        try (Statement st = DatabaseConnection.getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                statuses.add(rs.getString("name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return statuses;
    }

    public static List<String> getAllPvzAddresses() {
        List<String> addresses = new ArrayList<>();
        String sql = "SELECT address FROM pvz";

        try (Statement st = DatabaseConnection.getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                addresses.add(rs.getString("address"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return addresses;
    }

    public static List<User> getAllClients() {
        List<User> clients = new ArrayList<>();
        String sql = "SELECT user_id, name FROM users WHERE role IN (3)";

        try (Statement st = DatabaseConnection.getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                User user = new User(
                        rs.getInt("user_id"),
                        "Авторизованный клиент",
                        rs.getString("name"),
                        "",
                        ""
                );
                clients.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return clients;
    }

    public static int generateCode() {
        return (int) (Math.random() * 900) + 100;
    }
}