import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class UslugaDAO {
    public List<Usluga> getAllUslugi() throws SQLException {
        List<Usluga> list = new ArrayList<>();
        String sql = "SELECT `id_Услуги`, `Название`, `Стоймость` FROM `услуга` ORDER BY `id_Услуги`";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Usluga(rs.getInt(1), rs.getString(2), rs.getLong(3)));
            }
        }
        return list;
    }
}
