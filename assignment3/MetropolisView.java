import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MetropolisView extends JFrame {
    private JTextField Metropolistf;
    private JTextField Continenttf;
    private JTextField Populationtf;
    private JButton btnAdd;
    private JButton btnSearch;
    private JComboBox<String> populationFilter;
    private JComboBox<String> matchFilter;
    private JTable table;
    private MetropolisTableModel model;
    private MetropolisDB db ;

    public  static  String Ignored = "Population";
    public  static  String Smaller ="Population Smaller Than";
    public  static  String Greater =" Population Larger Than";
    public  static  String ExactMatch ="Exact Match";
    public  static  String PartialMatch ="Partial Match";

    public MetropolisView() throws ClassNotFoundException, SQLException {
        super("Metropolis");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(600, 300);
        setLayout(new BorderLayout(4, 4));

        Metropolistf = new JTextField(10);
        Continenttf = new JTextField(10);
        Populationtf = new JTextField(10);
        btnAdd = new JButton("Add");
        btnSearch = new JButton("Search");
        btnAdd.setPreferredSize(new Dimension(200, 30));
        btnSearch.setPreferredSize(new Dimension(200, 30));
        populationFilter = new JComboBox<>(new String[]{Ignored, Smaller, Greater, });
        matchFilter = new JComboBox<>(new String[]{ExactMatch, PartialMatch });
        populationFilter.setSelectedIndex(0);
        matchFilter.setSelectedIndex(0);

        JPanel inputs = new JPanel();
        inputs.add(new JLabel("Metropolis:"));
        inputs.add(Metropolistf);
        inputs.add(new JLabel("Continent:"));
        inputs.add(Continenttf);
        inputs.add(new JLabel("Population:"));
        inputs.add(Populationtf);
        add(inputs, BorderLayout.NORTH);

        JPanel east = new JPanel(new GridLayout(2, 1));
        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
        buttons.add(btnAdd);
        buttons.add(Box.createRigidArea(new Dimension(0, 10))); // spacing
        buttons.add(btnSearch);
        east.add(buttons);

        JPanel search = new JPanel(new GridLayout(2, 1));
        search.setBorder(BorderFactory.createTitledBorder("Search Options"));
        search.add(populationFilter);
        search.add(matchFilter);
        east.add(search, BorderLayout.EAST);
        add(east, BorderLayout.EAST);


        Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Metropolisies", "root", "root");        JPanel tablePanel = new JPanel(new BorderLayout());
        db = new MetropolisDB(con);


        model = new MetropolisTableModel(db);
        table = new JTable();
        table.setModel(model);
        tablePanel.add(table.getTableHeader(), BorderLayout.NORTH);
        tablePanel.add(table, BorderLayout.CENTER);
        add(tablePanel, BorderLayout.CENTER);

        btnAdd.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
               addMetropolis();
            }
        });
        btnSearch.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent actionEvent) {
                searchMetropolis();

            }
        });

        this.setVisible(true);

    }

    private void addMetropolis(){
        String name = Metropolistf.getText();
        String continent = Continenttf.getText();
        String population = Populationtf.getText();
        int pop = isWellFormed(population);
        if(name.isEmpty() || continent.isEmpty() || population.isEmpty()|| pop <0)return;
        db.add(name,continent, pop);
        model.fireTableDataChanged();
    }
    private int isWellFormed(String population) {
        int wellFormed = 0;
        try {
            wellFormed = Integer.parseInt(population);
        }catch(NumberFormatException e){
            wellFormed= -1;
        }

        return wellFormed < 0 ? -1 : wellFormed;
    }
    private void searchMetropolis(){
        String name = Metropolistf.getText();
        String continent = Continenttf.getText();
        String population = Populationtf.getText();
        int pop = isWellFormed(population);
        String match = matchFilter.getSelectedItem().toString();
        String greater = populationFilter.getSelectedItem().toString();
        db.search(name,continent,pop,match, greater);
        model.fireTableDataChanged();


    }
}


