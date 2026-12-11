import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class SotrDAO {
    public List<Sotr> getAllSotrudniki() throws SQLException {
        List<Sotr> list = new ArrayList<>();
        String sql = "SELECT `id_Сотрудника`, `Фамилия`, `Имя`, `Должность` "
                   + "FROM `сотрудники` ORDER BY `id_Сотрудника`";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Sotr(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4)));
            }
        }
        return list;
    }
}
