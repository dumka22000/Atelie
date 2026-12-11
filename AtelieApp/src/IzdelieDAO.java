import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class IzdelieDAO {
    public List<Izdelie> getAllIzdelia() throws SQLException {
        List<Izdelie> list = new ArrayList<>();
        String sql = "SELECT `id_Изделия`, `Название` FROM `изделие` ORDER BY `id_Изделия`";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Izdelie(rs.getInt(1), rs.getString(2)));
            }
        }
        return list;
    }
}
