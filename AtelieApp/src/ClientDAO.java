import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ClientDAO {
    public List<Clients> getAllClients() throws SQLException {
        List<Clients> list = new ArrayList<>();
        String sql = "SELECT `id_Клиента`, `Имя`, `Фамилия`, `Телефон`, `Email` "
                   + "FROM `клиенты` ORDER BY `id_Клиента`";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Clients(rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getBigDecimal(4).toPlainString(), rs.getString(5)));
            }
        }
        return list;
    }
}
