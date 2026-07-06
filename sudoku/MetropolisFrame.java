import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.border.TitledBorder;


public class MetropolisFrame extends JFrame{
    private JTextField metField, contField, popField;
    private JButton addButton, searchButton;
    private JComboBox<String> popCombo, matchCombo;
    public static final String[] populationSearchList = {"Population larger than", "Population smaller than"};
    public static final String[] matchTypeSearchList = {"Exact match", "Partial match"};
    private MetropolisTableModel metropolisTableModel;

    public MetropolisFrame() throws SQLException, ClassNotFoundException{
        super("Metropolis Viewer");
        metropolisTableModel = new MetropolisTableModel();
        setLayout(new BorderLayout(4,4));

        createUpPanel();
        createRightPanel();
        createCenterPanel();

        addActionListeners();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();

    }



    private void createUpPanel() {
        JPanel panel = new JPanel();
        panel.add(new JLabel("Metropolis:"));
        metField = new JTextField(15);
        panel.add(metField);

        panel.add(new JLabel("Continent:"));
        contField = new JTextField(15);
        panel.add(contField);

        panel.add(new JLabel("Population:"));
        popField = new JTextField(15);
        panel.add(popField);
        add(panel, BorderLayout.NORTH);
    }

    private void createRightPanel() {
        Box temp = Box.createVerticalBox();
        temp.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        addButton = new JButton("Add");
        searchButton = new JButton("Search");
        Box optionsBox = Box.createVerticalBox();
        optionsBox.setBorder(new TitledBorder("Search Options"));

        popCombo = new JComboBox<>(populationSearchList);
        matchCombo = new JComboBox<>(matchTypeSearchList);
        optionsBox.add(popCombo);
        optionsBox.add(matchCombo);

        temp.add(addButton);
        temp.add(Box.createVerticalStrut(5));
        temp.add(searchButton);
        temp.add(Box.createVerticalStrut(10));
        temp.add(optionsBox);

        fixSizes();
        allign();
        add(temp, BorderLayout.EAST);
    }


    private void fixSizes() {
        Dimension comboSize = new Dimension(Integer.MAX_VALUE, popCombo.getPreferredSize().height);
        popCombo.setMaximumSize(comboSize);
        matchCombo.setMaximumSize(comboSize);

        Dimension btnSize = new Dimension(searchButton.getMaximumSize());
        addButton.setMaximumSize(btnSize);
        searchButton.setMaximumSize(btnSize);
    }

    private void allign(){
        addButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        searchButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        popCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
        matchCombo.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void createCenterPanel() {
        JTable table = new JTable(metropolisTableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);
    }


    private void addActionListeners() {
        addButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    metropolisTableModel.addMetropolis(metField.getText(), contField.getText(), popField.getText());
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isGreater = popCombo.getSelectedIndex() == 0;
                boolean isExact = matchCombo.getSelectedIndex() == 0;
                try {
                    metropolisTableModel.searchMetropolis(metField.getText(), contField.getText(), popField.getText(), isGreater, isExact);
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }


        });
    }


    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        MetropolisFrame curr = new MetropolisFrame();
        curr.setVisible(true);
    }
}
