package apps;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class Calculator 
{
    private static final int X_LOC = 100;
    private static final int Y_LOC = 100;
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;
    private static final String NAME = "my calculator";
    private static final String RESULT_PREAMBLE = "Result = ";
    private static final String ERROR_MESSAGE = "Error";
    private JFrame frame;
    private JTextField leftOpField;
    private JTextField rightOpField;
    private JLabel resultLabel;
    

    public Calculator()
    {
        createFrame();
        initializeComponents();
        displayFrame();
    }

    public JFrame getFrame()
    {
        return frame;
    }

    private void createFrame()
    {
        frame = new JFrame();
        frame.setTitle(NAME);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocation(X_LOC, Y_LOC);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void initializeComponents()
    {
        initializeButtons();
        initializeInputs();
        initializeResults();
    }

    private void displayFrame()
    {
        frame.pack();
        frame.setVisible(true);
    }

    private void initializeInputs()
    {
        JPanel inputs = new JPanel(new GridLayout(1, 2, 5, 5));
        leftOpField = new JTextField(5);
        rightOpField = new JTextField(5);
        leftOpField.setName("leftOperand");
        rightOpField.setName("rightOperand");

        inputs.add(leftOpField);
        inputs.add(rightOpField);
        frame.getContentPane().add(inputs, BorderLayout.PAGE_START);

    }
    
    private void initializeResults()
    {
        JPanel results = new JPanel();
        resultLabel = new JLabel(RESULT_PREAMBLE + "0");
        resultLabel.setName("resultLabel");
        results.add(resultLabel);
        frame.getContentPane().add(results, BorderLayout.CENTER);  
    }

    private void initializeButtons()
    {
        JPanel buttons = new JPanel(new GridLayout(1, 4, 5, 5));
        JButton addButton = new JButton("ADD");
        addButton.setName("addButton");
        addButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                double a = getLeftNum();
                double b = getRightNum();
                updateResult(a + b);
            }
        });

        JButton subButton = new JButton("SUB");
        subButton.setName("subButton");
        subButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                double a = getLeftNum();
                double b = getRightNum();
                updateResult(a - b);
            }
        });

        JButton multButton = new JButton("MULT");
        multButton.setName("multButton");
        multButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                double a = getLeftNum();
                double b = getRightNum();
                updateResult(a * b);
            }
        });

        JButton divButton = new JButton("DIV");
        divButton.setName("divButton");
        divButton.addActionListener(new ActionListener() 
        {
            public void actionPerformed(ActionEvent e) 
            {
                double a = getLeftNum();
                double b = getRightNum();
                if (Double.isNaN(a) || Double.isNaN(b) || b == 0) 
                {
                    updateResult(Double.NaN);
                } 
                else 
                {
                    updateResult(a / b);
                }
            }
        });

        buttons.add(addButton);
        buttons.add(subButton);
        buttons.add(multButton);
        buttons.add(divButton);
        frame.getContentPane().add(buttons, BorderLayout.PAGE_END);
    }

    private double getLeftNum()
    {
        try {
            String s = leftOpField.getText();
            return Double.parseDouble(s);
        } catch (Exception e) {
            return Double.NaN;
        }
    }

    private double getRightNum()
    {
        try {
            String s = rightOpField.getText();
            return Double.parseDouble(s);
        } catch (Exception e) {
            return Double.NaN;
        }
    }

    private void updateResult(double result)
    {
        if (resultLabel == null) 
            return;
        if (Double.isNaN(result)) 
        {
            resultLabel.setText(RESULT_PREAMBLE + ERROR_MESSAGE);
        } 
        else 
        {
            resultLabel.setText(RESULT_PREAMBLE + result);
        }
    }
}
