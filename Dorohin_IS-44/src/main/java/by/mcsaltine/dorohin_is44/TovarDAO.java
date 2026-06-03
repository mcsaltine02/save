package by.mcsaltine.dorohin_is44;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TovarDAO {

    static List<Tovar> all(){
        List<Tovar> tovars = new ArrayList<>();
        String sql = """
                SELECT
                                t.tovar_id,
                                t.articul,
                                t.name,
                                ei.name AS ed_izmereniya,
                                t.price,
                                p.name AS postavshik_name,
                                pr.name AS proizvoditel_name,
                                c.name AS category_name,
                                t.sale,
                                t.count,
                                t.description,
                                t.image
                            FROM tovar t
                            LEFT JOIN postavshik p ON t.post = p.post_id
                            LEFT JOIN proizvoditel pr ON t.proizv = pr.proizv_id
                            LEFT JOIN category c ON t.category = c.category_id
                            LEFT JOIN ed_izmereniya ei ON t.ed_izm = ei.ei_id
                """;

        try(Statement conn = DatabaseConnection.getConn().createStatement();
            ResultSet rs = conn.executeQuery(sql)){

            while(rs.next()){
                Tovar tovar = new Tovar(
                        rs.getInt("tovar_id"),
                        rs.getString("articul"),
                        rs.getString("name"),
                        rs.getString("ed_izmereniya"),
                        rs.getDouble("price"),
                        rs.getString("postavshik_name"),
                        rs.getString("proizvoditel_name"),
                        rs.getString("category_name"),
                        rs.getInt("sale"),
                        rs.getInt("count"),
                        rs.getString("description"),
                        rs.getString("image").trim());
                System.out.println(tovar);
                tovars.add(tovar);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return tovars;
    }
}
