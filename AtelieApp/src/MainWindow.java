import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class MainWindow extends JFrame {

    private JTabbedPane tabbedPane;
    private JTable tableSotr, tableClients, tableUslugi, tableIzdelia, tableZakazy;

    public MainWindow() {
        super("Система управления ателье");

        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        
        if (!Database.testConnection()) {
            JOptionPane.showMessageDialog(this,
                    "Не удалось подключиться к базе данных atelie.\n"
                  + "Проверьте, что MySQL запущен (XAMPP) и в проект добавлен mysql-connector-j.",
                    "Ошибка подключения", JOptionPane.ERROR_MESSAGE);
        }

        
        tableSotr = new JTable();
        tableClients = new JTable();
        tableUslugi = new JTable();
        tableIzdelia = new JTable();
        tableZakazy = new JTable();

        
        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Сотрудники", createTablePanel(tableSotr, "Сотрудники"));
        tabbedPane.addTab("Клиенты", createTablePanel(tableClients, "Клиенты"));
        tabbedPane.addTab("Услуги", createTablePanel(tableUslugi, "Услуги"));
        tabbedPane.addTab("Изделия", createTablePanel(tableIzdelia, "Изделия"));
        tabbedPane.addTab("Заказы", createTablePanel(tableZakazy, "Заказы"));

        
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Обновить данные");
        JButton exitButton = new JButton("Выход");

        refreshButton.addActionListener(e -> loadAllData());
        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(refreshButton);
        buttonPanel.add(exitButton);

        
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(tabbedPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(mainPanel);

       
        loadAllData();
    }

    private JPanel createTablePanel(JTable table, String title) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel titleLabel = new JLabel(title, SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));

        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

   
    private DefaultTableModel newModel(String... columns) {
        DefaultTableModel model = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        for (String col : columns) {
            model.addColumn(col);
        }
        return model;
    }

    private void loadAllData() {
        try {
            loadSotrudniki();
            loadClients();
            loadUslugi();
            loadIzdelia();
            loadZakazy();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this,
                    "Ошибка при загрузке данных:\n" + ex.getMessage(),
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void loadSotrudniki() throws SQLException {
        List<Sotr> list = new SotrDAO().getAllSotrudniki();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Должность");
        for (Sotr s : list) {
            model.addRow(new Object[]{s.getIdSotr(), s.getFam(), s.getName(), s.getDoljnost()});
        }
        tableSotr.setModel(model);
    }

    private void loadClients() throws SQLException {
        List<Clients> list = new ClientDAO().getAllClients();
        DefaultTableModel model = newModel("ID", "Фамилия", "Имя", "Телефон", "Email");
        for (Clients c : list) {
            model.addRow(new Object[]{c.getIdClient(), c.getFam(), c.getName(), c.getTelefon(), c.getEmail()});
        }
        tableClients.setModel(model);
    }

    private void loadUslugi() throws SQLException {
        List<Usluga> list = new UslugaDAO().getAllUslugi();
        DefaultTableModel model = newModel("ID", "Название", "Стоимость");
        for (Usluga u : list) {
            model.addRow(new Object[]{u.getIdUslugi(), u.getNazvanie(), u.getStoimost()});
        }
        tableUslugi.setModel(model);
    }

    private void loadIzdelia() throws SQLException {
        List<Izdelie> list = new IzdelieDAO().getAllIzdelia();
        DefaultTableModel model = newModel("ID", "Название");
        for (Izdelie i : list) {
            model.addRow(new Object[]{i.getIdIzdelia(), i.getNazvanie()});
        }
        tableIzdelia.setModel(model);
    }

    private void loadZakazy() throws SQLException {
        List<Zakazy> list = new ZakazDAO().getAllZakazy();
        DefaultTableModel model = newModel("ID", "Дата заказа", "Клиент", "Сотрудник",
                "Изделие", "Услуга", "Сумма");
        for (Zakazy z : list) {
            model.addRow(new Object[]{z.getIdZakaza(), z.getDataZakaza(), z.getKlient(),
                    z.getSotrudnik(), z.getIzdelie(), z.getUsluga(), z.getSumma()});
        }
        tableZakazy.setModel(model);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow();
            window.setVisible(true);
        });
    }
    
}
