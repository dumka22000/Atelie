import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ZakazDAO {
    public List<Zakazy> getAllZakazy() throws SQLException {
        List<Zakazy> list = new ArrayList<>();
        String sql =
            "SELECT z.`id_Заказа`, z.`Дата заказа`, z.`Сумма`, "
          + "       CONCAT(s.`Фамилия`, ' ', s.`Имя`), "
          + "       u.`Название`, "
          + "       CONCAT(k.`Фамилия`, ' ', k.`Имя`), "
          + "       i.`Название` "
          + "FROM `заказы` z "
          + "LEFT JOIN `сотрудники` s ON s.`id_Сотрудника` = z.`id_Сотрудника` "
          + "LEFT JOIN `услуга` u ON u.`id_Услуги` = z.`id_Услуги` "
          + "LEFT JOIN `клиенты` k ON k.`id_Клиента` = z.`id_Клиента` "
          + "LEFT JOIN `изделие` i ON i.`id_Изделия` = z.`id_Изделия` "
          + "ORDER BY z.`id_Заказа`";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Zakazy(rs.getInt(1), rs.getString(2), rs.getLong(3),
                        rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7)));
            }
        }
        return list;
    }
}
