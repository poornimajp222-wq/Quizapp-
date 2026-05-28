// QuizApp.java
import javax.swing.*;
import java.awt.*;

public class QuizApp extends JFrame {
    
    private CardLayout cardLayout;
    private JPanel mainPanel;
    private WelcomePanel welcomePanel;
    private QuizPanel quizPanel;
    private ResultPanel resultPanel;
    
    // Student details
    private String studentName;
    private String branch;
    private String semester;
    private String usn;
    
    public QuizApp() {
        setTitle("🎓 TechQuiz Pro - Test Your Knowledge!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        
        // Set custom icon
        try {
            setIconImage(new ImageIcon(getClass().getResource("/icon.png")).getImage());
        } catch (Exception e) {
            // Default icon if not found
        }
        
        initComponents();
    }
    
    private void initComponents() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        
        welcomePanel = new WelcomePanel(this);
        quizPanel = new QuizPanel(this);
        resultPanel = new ResultPanel(this);
        
        mainPanel.add(welcomePanel, "welcome");
        mainPanel.add(quizPanel, "quiz");
        mainPanel.add(resultPanel, "result");
        
        add(mainPanel);
        cardLayout.show(mainPanel, "welcome");
    }
    
    public void startQuiz(String name, String branch, String sem, String usn) {
        this.studentName = name;
        this.branch = branch;
        this.semester = sem;
        this.usn = usn;
        
        quizPanel.resetQuiz();
        cardLayout.show(mainPanel, "quiz");
        quizPanel.startTimer();
    }
    
    public void showResults(int score, int total, int timeRemaining) {
        resultPanel.displayResults(studentName, branch, semester, usn, score, total, timeRemaining);
        cardLayout.show(mainPanel, "result");
    }
    
    public void restartQuiz() {
        cardLayout.show(mainPanel, "welcome");
    }
    
    public String getStudentName() { return studentName; }
    public String getBranch() { return branch; }
    public String getSemester() { return semester; }
    public String getUsn() { return usn; }
    
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        SwingUtilities.invokeLater(() -> {
            new QuizApp().setVisible(true);
        });
    }
}
// StyleManager.java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class StyleManager {
    
    // Color Palette - Modern Gradient Theme
    public static final Color PRIMARY_DARK = new Color(30, 30, 46);
    public static final Color PRIMARY_MEDIUM = new Color(49, 50, 68);
    public static final Color ACCENT_PURPLE = new Color(137, 180, 250);
    public static final Color ACCENT_PINK = new Color(245, 194, 231);
    public static final Color ACCENT_GREEN = new Color(166, 227, 161);
    public static final Color ACCENT_RED = new Color(243, 139, 168);
    public static final Color ACCENT_YELLOW = new Color(249, 226, 175);
    public static final Color ACCENT_BLUE = new Color(116, 199, 236);
    public static final Color TEXT_PRIMARY = new Color(205, 214, 244);
    public static final Color TEXT_SECONDARY = new Color(166, 173, 200);
    public static final Color SURFACE = new Color(69, 71, 90);
    
    // Fonts
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 36);
    public static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 18);
    public static final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 16);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 14);
    public static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 14);
    
    public static JButton createStyledButton(String text, Color bgColor) {
        JButton button = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                if (getModel().isPressed()) {
                    g2.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(bgColor.brighter());
                } else {
                    g2.setColor(bgColor);
                }
                
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.dispose();
                
                super.paintComponent(g);
            }
        };
        
        button.setFont(BUTTON_FONT);
        button.setForeground(PRIMARY_DARK);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(200, 45));
        
        return button;
    }
    
    public static JTextField createStyledTextField() {
        JTextField field = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(SURFACE);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        
        field.setOpaque(false);
        field.setFont(BODY_FONT);
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_PURPLE);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ACCENT_PURPLE, 2, true),
            BorderFactory.createEmptyBorder(10, 15, 10, 15)
        ));
        field.setPreferredSize(new Dimension(300, 45));
        
        return field;
    }
    
    public static JComboBox<String> createStyledComboBox(String[] items) {
        JComboBox<String> combo = new JComboBox<>(items);
        combo.setFont(BODY_FONT);
        combo.setBackground(SURFACE);
        combo.setForeground(TEXT_PRIMARY);
        combo.setBorder(BorderFactory.createLineBorder(ACCENT_PURPLE, 2, true));
        combo.setPreferredSize(new Dimension(300, 45));
        
        return combo;
    }
    
    public static JLabel createStyledLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(LABEL_FONT);
        label.setForeground(TEXT_SECONDARY);
        return label;
    }
    
    public static JPanel createGradientPanel() {
        return new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                GradientPaint gradient = new GradientPaint(
                    0, 0, PRIMARY_DARK,
                    getWidth(), getHeight(), PRIMARY_MEDIUM
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
                
                // Add subtle pattern
                g2d.setColor(new Color(255, 255, 255, 5));
                for (int i = 0; i < getWidth(); i += 50) {
                    g2d.drawLine(i, 0, i + 100, getHeight());
                }
            }
        };
    }
}
// Question.java
public class Question {
    private String questionText;
    private String[] options;
    private int correctAnswer;
    private String category;
    
    public Question(String questionText, String[] options, int correctAnswer, String category) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
        this.category = category;
    }
    
    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }
    public int getCorrectAnswer() { return correctAnswer; }
    public String getCategory() { return category; }
    
    public boolean isCorrect(int selectedAnswer) {
        return selectedAnswer == correctAnswer;
    }
    
    // Technical Questions Database
    public static Question[] getTechnicalQuestions() {
        return new Question[] {
            new Question(
                "What is the time complexity of binary search?",
                new String[]{"O(n)", "O(log n)", "O(n²)", "O(1)"},
                1, "Data Structures"
            ),
            new Question(
                "Which data structure uses LIFO principle?",
                new String[]{"Queue", "Stack", "Array", "Linked List"},
                1, "Data Structures"
            ),
            new Question(
                "What does SQL stand for?",
                new String[]{"Structured Query Language", "Simple Query Language", 
                            "Standard Query Logic", "Sequential Query Language"},
                0, "Database"
            ),
            new Question(
                "Which protocol is used for secure web communication?",
                new String[]{"HTTP", "FTP", "HTTPS", "SMTP"},
                2, "Networking"
            ),
            new Question(
                "What is the main purpose of an operating system?",
                new String[]{"Run applications only", "Manage hardware resources", 
                            "Connect to internet", "Store data"},
                1, "Operating Systems"
            ),
            new Question(
                "Which sorting algorithm has the best average-case time complexity?",
                new String[]{"Bubble Sort", "Selection Sort", "Quick Sort", "Insertion Sort"},
                2, "Algorithms"
            ),
            new Question(
                "What does OOP stand for?",
                new String[]{"Object Oriented Programming", "Open Office Protocol", 
                            "Optimal Operation Process", "Output Oriented Programming"},
                0, "Programming"
            ),
            new Question(
                "Which of these is NOT a primary key constraint?",
                new String[]{"Unique", "Not Null", "Foreign", "Primary"},
                2, "Database"
            ),
            new Question(
                "What is the size of 'int' data type in Java?",
                new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on system"},
                1, "Java"
            ),
            new Question(
                "Which layer of OSI model handles routing?",
                new String[]{"Data Link Layer", "Network Layer", "Transport Layer", "Session Layer"},
                1, "Networking"
            ),
            new Question(
                "What is polymorphism in OOP?",
                new String[]{"Multiple inheritance", "Same interface, different implementations", 
                            "Data hiding", "Code reusability"},
                1, "Programming"
            ),
            new Question(
                "Which command is used to display files in Linux?",
                new String[]{"dir", "ls", "show", "display"},
                1, "Operating Systems"
            ),
            new Question(
                "What is the worst-case time complexity of Quick Sort?",
                new String[]{"O(n log n)", "O(n²)", "O(n)", "O(log n)"},
                1, "Algorithms"
            ),
            new Question(
                "Which HTML tag is used for the largest heading?",
                new String[]{"<h6>", "<h1>", "<heading>", "<head>"},
                1, "Web Development"
            ),
            new Question(
                "What does API stand for?",
                new String[]{"Application Programming Interface", "Advanced Program Integration", 
                            "Automated Process Interface", "Application Process Integration"},
                0, "Programming"
            )
        };
    }
}
// WelcomePanel.java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class WelcomePanel extends JPanel {
    
    private QuizApp app;
    private JTextField nameField;
    private JComboBox<String> branchCombo;
    private JComboBox<String> semCombo;
    private JTextField usnField;
    
    public WelcomePanel(QuizApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        initComponents();
    }
    
    private void initComponents() {
        // Main gradient background
        JPanel backgroundPanel = StyleManager.createGradientPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        
        // Center card panel
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Card background with subtle gradient
                GradientPaint cardGradient = new GradientPaint(
                    0, 0, new Color(49, 50, 68, 240),
                    0, getHeight(), new Color(30, 30, 46, 240)
                );
                g2d.setPaint(cardGradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
                
                // Glow border
                g2d.setColor(StyleManager.ACCENT_PURPLE);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 30, 30);
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(40, 50, 40, 50));
        cardPanel.setPreferredSize(new Dimension(500, 600));
        
        // Logo/Icon area
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = 80;
                int x = (getWidth() - size) / 2;
                int y = 10;
                
                // Gradient circle
                GradientPaint gp = new GradientPaint(x, y, StyleManager.ACCENT_PURPLE,
                                                      x + size, y + size, StyleManager.ACCENT_PINK);
                g2d.setPaint(gp);
                g2d.fillOval(x, y, size, size);
                
                // Icon text
                g2d.setColor(StyleManager.PRIMARY_DARK);
                g2d.setFont(new Font("Segoe UI", Font.BOLD, 40));
                FontMetrics fm = g2d.getFontMetrics();
                String icon = "?";
                int textX = x + (size - fm.stringWidth(icon)) / 2;
                int textY = y + ((size - fm.getHeight()) / 2) + fm.getAscent();
                g2d.drawString(icon, textX, textY);
            }
        };
        logoPanel.setOpaque(false);
        logoPanel.setPreferredSize(new Dimension(100, 100));
        logoPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        logoPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Title
        JLabel titleLabel = new JLabel("TechQuiz Pro");
        titleLabel.setFont(StyleManager.TITLE_FONT);
        titleLabel.setForeground(StyleManager.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subtitleLabel = new JLabel("Test Your Technical Knowledge!");
        subtitleLabel.setFont(StyleManager.SUBTITLE_FONT);
        subtitleLabel.setForeground(StyleManager.TEXT_SECONDARY);
        subtitleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Form panel
        JPanel formPanel = new JPanel();
        formPanel.setOpaque(false);
        formPanel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        // Name field
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel nameLabel = StyleManager.createStyledLabel("📝 Full Name");
        formPanel.add(nameLabel, gbc);
        
        gbc.gridy = 1;
        nameField = StyleManager.createStyledTextField();
        nameField.setToolTipText("Enter your full name");
        formPanel.add(nameField, gbc);
        
        // Branch combo
        gbc.gridy = 2;
        JLabel branchLabel = StyleManager.createStyledLabel("🎓 Branch");
        formPanel.add(branchLabel, gbc);
        
        gbc.gridy = 3;
        String[] branches = {"Select Branch", "Computer Science", "Information Science", 
                            "Electronics", "Electrical", "Mechanical", "Civil"};
        branchCombo = StyleManager.createStyledComboBox(branches);
        formPanel.add(branchCombo, gbc);
        
        // Semester combo
        gbc.gridy = 4;
        JLabel semLabel = StyleManager.createStyledLabel("📚 Semester");
        formPanel.add(semLabel, gbc);
        
        gbc.gridy = 5;
        String[] semesters = {"Select Semester", "1st Sem", "2nd Sem", "3rd Sem", "4th Sem", 
                              "5th Sem", "6th Sem", "7th Sem", "8th Sem"};
        semCombo = StyleManager.createStyledComboBox(semesters);
        formPanel.add(semCombo, gbc);
        
        // USN field
        gbc.gridy = 6;
        JLabel usnLabel = StyleManager.createStyledLabel("🆔 USN");
        formPanel.add(usnLabel, gbc);
        
        gbc.gridy = 7;
        usnField = StyleManager.createStyledTextField();
        usnField.setToolTipText("Enter your University Seat Number");
        formPanel.add(usnField, gbc);
        
        // Start button
        JButton startButton = StyleManager.createStyledButton("🚀 Start Quiz", StyleManager.ACCENT_GREEN);
        startButton.setPreferredSize(new Dimension(300, 50));
        startButton.setMaximumSize(new Dimension(300, 50));
        startButton.addActionListener(e -> validateAndStart());
        
        // Add hover animation
        startButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                startButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
            }
            @Override
            public void mouseExited(MouseEvent e) {
                startButton.setFont(StyleManager.BUTTON_FONT);
            }
        });
        
        // Info label
        JLabel infoLabel = new JLabel("⏱️ 10 Questions • 60 Seconds Each • Good Luck!");
        infoLabel.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        infoLabel.setForeground(StyleManager.TEXT_SECONDARY);
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Add components to card
        cardPanel.add(logoPanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        cardPanel.add(titleLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        cardPanel.add(subtitleLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(formPanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JPanel buttonWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonWrapper.setOpaque(false);
        buttonWrapper.add(startButton);
        cardPanel.add(buttonWrapper);
        
        cardPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        cardPanel.add(infoLabel);
        
        backgroundPanel.add(cardPanel);
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    private void validateAndStart() {
        String name = nameField.getText().trim();
        String branch = (String) branchCombo.getSelectedItem();
        String sem = (String) semCombo.getSelectedItem();
        String usn = usnField.getText().trim();
        
        StringBuilder errors = new StringBuilder();
        
        if (name.isEmpty()) {
            errors.append("• Please enter your name\n");
        }
        if (branch.equals("Select Branch")) {
            errors.append("• Please select your branch\n");
        }
        if (sem.equals("Select Semester")) {
            errors.append("• Please select your semester\n");
        }
        if (usn.isEmpty()) {
            errors.append("• Please enter your USN\n");
        }
        
        if (errors.length() > 0) {
            JOptionPane.showMessageDialog(this, 
                errors.toString(), 
                "Missing Information", 
                JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        app.startQuiz(name, branch, sem, usn);
    }
}
// QuizPanel.java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class QuizPanel extends JPanel {
    
    private QuizApp app;
    private Question[] questions;
    private int currentQuestion = 0;
    private int score = 0;
    private int timeRemaining = 60;
    private Timer timer;
    
    private JLabel questionNumberLabel;
    private JLabel timerLabel;
    private JLabel categoryLabel;
    private JTextArea questionText;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;
    private JButton prevButton;
    private JProgressBar progressBar;
    private JPanel timerPanel;
    
    private int[] userAnswers;
    
    public QuizPanel(QuizApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        initComponents();
        loadQuestions();
    }
    
    private void initComponents() {
        JPanel backgroundPanel = StyleManager.createGradientPanel();
        backgroundPanel.setLayout(new BorderLayout(20, 20));
        backgroundPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Top panel - Timer and Progress
        JPanel topPanel = new JPanel(new BorderLayout(20, 0));
        topPanel.setOpaque(false);
        
        // Timer panel
        timerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                Color timerColor = timeRemaining <= 10 ? StyleManager.ACCENT_RED : StyleManager.ACCENT_GREEN;
                g2d.setColor(new Color(timerColor.getRed(), timerColor.getGreen(), timerColor.getBlue(), 50));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2d.setColor(timerColor);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 15, 15);
            }
        };
        timerPanel.setOpaque(false);
        timerPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 8));
        timerPanel.setPreferredSize(new Dimension(150, 50));
        
        JLabel timerIcon = new JLabel("⏱️");
        timerIcon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 20));
        timerLabel = new JLabel("60s");
        timerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        timerLabel.setForeground(StyleManager.TEXT_PRIMARY);
        
        timerPanel.add(timerIcon);
        timerPanel.add(timerLabel);
        
        // Question number and category
        JPanel infoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        infoPanel.setOpaque(false);
        
        questionNumberLabel = new JLabel("Question 1/10");
        questionNumberLabel.setFont(StyleManager.HEADING_FONT);
        questionNumberLabel.setForeground(StyleManager.ACCENT_PURPLE);
        
        categoryLabel = new JLabel("📁 Category");
        categoryLabel.setFont(StyleManager.BODY_FONT);
        categoryLabel.setForeground(StyleManager.TEXT_SECONDARY);
        
        infoPanel.add(questionNumberLabel);
        infoPanel.add(categoryLabel);
        
        // Progress bar
        progressBar = new JProgressBar(0, 100) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Background
                g2d.setColor(StyleManager.SURFACE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                
                // Progress
                int progressWidth = (int) ((getValue() / 100.0) * getWidth());
                GradientPaint gp = new GradientPaint(0, 0, StyleManager.ACCENT_PURPLE,
                                                      progressWidth, 0, StyleManager.ACCENT_PINK);
                g2d.setPaint(gp);
                g2d.fillRoundRect(0, 0, progressWidth, getHeight(), 10, 10);
            }
        };
        progressBar.setPreferredSize(new Dimension(0, 8));
        progressBar.setBorderPainted(false);
        progressBar.setOpaque(false);
        
        JPanel topLeft = new JPanel(new BorderLayout(0, 10));
        topLeft.setOpaque(false);
        topLeft.add(infoPanel, BorderLayout.NORTH);
        topLeft.add(progressBar, BorderLayout.SOUTH);
        
        topPanel.add(topLeft, BorderLayout.CENTER);
        topPanel.add(timerPanel, BorderLayout.EAST);
        
        // Center panel - Question and Options
        JPanel centerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(49, 50, 68, 200));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
            }
        };
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));
        
        // Question text
        questionText = new JTextArea();
        questionText.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        questionText.setForeground(StyleManager.TEXT_PRIMARY);
        questionText.setOpaque(false);
        questionText.setWrapStyleWord(true);
        questionText.setLineWrap(true);
        questionText.setEditable(false);
        questionText.setFocusable(false);
        questionText.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        // Options panel
        JPanel optionsPanel = new JPanel();
        optionsPanel.setOpaque(false);
        optionsPanel.setLayout(new GridLayout(4, 1, 0, 12));
        
        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        
        String[] optionLabels = {"A", "B", "C", "D"};
        Color[] optionColors = {StyleManager.ACCENT_PURPLE, StyleManager.ACCENT_PINK, 
                                StyleManager.ACCENT_BLUE, StyleManager.ACCENT_YELLOW};
        
        for (int i = 0; i < 4; i++) {
            final int index = i;
            optionButtons[i] = new JRadioButton() {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g;
                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    
                    Color baseColor = optionColors[index];
                    
                    if (isSelected()) {
                        g2d.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), 
                                              baseColor.getBlue(), 80));
                        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                        g2d.setColor(baseColor);
                        g2d.setStroke(new BasicStroke(2));
                        g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
                    } else if (getModel().isRollover()) {
                        g2d.setColor(new Color(baseColor.getRed(), baseColor.getGreen(), 
                                              baseColor.getBlue(), 40));
                        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    } else {
                        g2d.setColor(StyleManager.SURFACE);
                        g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                    }
                    
                    // Option label circle
                    int circleSize = 30;
                    int circleX = 15;
                    int circleY = (getHeight() - circleSize) / 2;
                    
                    g2d.setColor(baseColor);
                    g2d.fillOval(circleX, circleY, circleSize, circleSize);
                    
                    g2d.setColor(StyleManager.PRIMARY_DARK);
                    g2d.setFont(new Font("Segoe UI", Font.BOLD, 14));
                    FontMetrics fm = g2d.getFontMetrics();
                    int labelX = circleX + (circleSize - fm.stringWidth(optionLabels[index])) / 2;
                    int labelY = circleY + ((circleSize - fm.getHeight()) / 2) + fm.getAscent();
                    g2d.drawString(optionLabels[index], labelX, labelY);
                    
                    // Option text
                    g2d.setColor(StyleManager.TEXT_PRIMARY);
                    g2d.setFont(StyleManager.BODY_FONT);
                    g2d.drawString(getText(), 60, getHeight() / 2 + 5);
                }
            };
            
            optionButtons[i].setOpaque(false);
            optionButtons[i].setContentAreaFilled(false);
            optionButtons[i].setBorderPainted(false);
            optionButtons[i].setFocusPainted(false);
            optionButtons[i].setCursor(new Cursor(Cursor.HAND_CURSOR));
            optionButtons[i].setPreferredSize(new Dimension(0, 55));
            optionGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        
        centerPanel.add(questionText);
        centerPanel.add(optionsPanel);
        
        // Bottom panel - Navigation buttons
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        bottomPanel.setOpaque(false);
        
        prevButton = StyleManager.createStyledButton("◀ Previous", StyleManager.ACCENT_BLUE);
        prevButton.addActionListener(e -> previousQuestion());
        
        nextButton = StyleManager.createStyledButton("Next ▶", StyleManager.ACCENT_GREEN);
        nextButton.addActionListener(e -> nextQuestion());
        
        JButton skipButton = StyleManager.createStyledButton("Skip ⏭️", StyleManager.ACCENT_YELLOW);
        skipButton.addActionListener(e -> skipQuestion());
        
        bottomPanel.add(prevButton);
        bottomPanel.add(skipButton);
        bottomPanel.add(nextButton);
        
        backgroundPanel.add(topPanel, BorderLayout.NORTH);
        backgroundPanel.add(centerPanel, BorderLayout.CENTER);
        backgroundPanel.add(bottomPanel, BorderLayout.SOUTH);
        
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    private void loadQuestions() {
        Question[] allQuestions = Question.getTechnicalQuestions();
        
        // Shuffle and pick 10 questions
        java.util.List<Question> questionList = new ArrayList<>(Arrays.asList(allQuestions));
        Collections.shuffle(questionList);
        questions = questionList.subList(0, Math.min(10, questionList.size())).toArray(new Question[0]);
        userAnswers = new int[questions.length];
        Arrays.fill(userAnswers, -1);
    }
    
    public void resetQuiz() {
        loadQuestions();
        currentQuestion = 0;
        score = 0;
        timeRemaining = 60;
        updateQuestion();
    }
    
    public void startTimer() {
        if (timer != null) {
            timer.stop();
        }
        
        timeRemaining = 60;
        timer = new Timer(1000, e -> {
            timeRemaining--;
            timerLabel.setText(timeRemaining + "s");
            timerPanel.repaint();
            
            if (timeRemaining <= 10) {
                timerLabel.setForeground(StyleManager.ACCENT_RED);
            } else {
                timerLabel.setForeground(StyleManager.TEXT_PRIMARY);
            }
            
            if (timeRemaining <= 0) {
                timer.stop();
                nextQuestion();
            }
        });
        timer.start();
    }
    
    private void updateQuestion() {
        Question q = questions[currentQuestion];
        
        questionNumberLabel.setText("Question " + (currentQuestion + 1) + "/" + questions.length);
        categoryLabel.setText("📁 " + q.getCategory());
        questionText.setText(q.getQuestionText());
        
        String[] options = q.getOptions();
        for (int i = 0; i < 4; i++) {
            optionButtons[i].setText(options[i]);
        }
        
        // Restore previous answer if any
        optionGroup.clearSelection();
        if (userAnswers[currentQuestion] != -1) {
            optionButtons[userAnswers[currentQuestion]].setSelected(true);
        }
        
        // Update progress
        progressBar.setValue((currentQuestion + 1) * 100 / questions.length);
        
        // Update button states
        prevButton.setEnabled(currentQuestion > 0);
        nextButton.setText(currentQuestion == questions.length - 1 ? "Submit ✓" : "Next ▶");
        
        // Reset timer for new question
        timeRemaining = 60;
        timerLabel.setText("60s");
        timerLabel.setForeground(StyleManager.TEXT_PRIMARY);
        if (timer != null) {
            timer.restart();
        }
    }
    
    private int getSelectedOption() {
        for (int i = 0; i < optionButtons.length; i++) {
            if (optionButtons[i].isSelected()) {
                return i;
            }
        }
        return -1;
    }
    
    private void saveCurrentAnswer() {
        userAnswers[currentQuestion] = getSelectedOption();
    }
    
    private void nextQuestion() {
        saveCurrentAnswer();
        
        if (currentQuestion < questions.length - 1) {
            currentQuestion++;
            updateQuestion();
        } else {
            finishQuiz();
        }
    }
    
    private void previousQuestion() {
        saveCurrentAnswer();
        
        if (currentQuestion > 0) {
            currentQuestion--;
            updateQuestion();
        }
    }
    
    private void skipQuestion() {
        if (currentQuestion < questions.length - 1) {
            currentQuestion++;
            updateQuestion();
        } else {
            finishQuiz();
        }
    }
    
    private void finishQuiz() {
        if (timer != null) {
            timer.stop();
        }
        
        // Calculate score
        score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userAnswers[i] != -1 && questions[i].isCorrect(userAnswers[i])) {
                score++;
            }
        }
        
        app.showResults(score, questions.length, timeRemaining);
    }
}
// ResultPanel.java
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ResultPanel extends JPanel {
    
    private QuizApp app;
    private JLabel gradeLabel;
    private JLabel scoreLabel;
    private JLabel percentageLabel;
    private JLabel messageLabel;
    private JLabel nameLabel;
    private JLabel branchLabel;
    private JLabel semLabel;
    private JLabel usnLabel;
    private JLabel timeLabel;
    private JLabel dateLabel;
    private JPanel statsPanel;
    
    public ResultPanel(QuizApp app) {
        this.app = app;
        setLayout(new BorderLayout());
        initComponents();
    }
    
    private void initComponents() {
        JPanel backgroundPanel = StyleManager.createGradientPanel();
        backgroundPanel.setLayout(new GridBagLayout());
        
        // Main result card
        JPanel cardPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                GradientPaint cardGradient = new GradientPaint(
                    0, 0, new Color(49, 50, 68, 250),
                    0, getHeight(), new Color(30, 30, 46, 250)
                );
                g2d.setPaint(cardGradient);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 30, 30);
            }
        };
        cardPanel.setOpaque(false);
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));
        cardPanel.setPreferredSize(new Dimension(600, 700));
        
        // Result header
        JLabel headerLabel = new JLabel("🎉 Quiz Completed!");
        headerLabel.setFont(StyleManager.TITLE_FONT);
        headerLabel.setForeground(StyleManager.TEXT_PRIMARY);
        headerLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Grade circle
        JPanel gradePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                int size = 120;
                int x = (getWidth() - size) / 2;
                int y = 10;
                
                // Outer glow
                for (int i = 20; i > 0; i--) {
                    g2d.setColor(new Color(137, 180, 250, 5 * (20 - i)));
                    g2d.fillOval(x - i, y - i, size + 2 * i, size + 2 * i);
                }
                
                // Main circle
                GradientPaint gp = new GradientPaint(x, y, StyleManager.ACCENT_PURPLE,
                                                      x + size, y + size, StyleManager.ACCENT_PINK);
                g2d.setPaint(gp);
                g2d.fillOval(x, y, size, size);
            }
        };
        gradePanel.setOpaque(false);
        gradePanel.setPreferredSize(new Dimension(150, 140));
        gradePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 140));
        gradePanel.setLayout(new GridBagLayout());
        
        gradeLabel = new JLabel("A+");
        gradeLabel.setFont(new Font("Segoe UI", Font.BOLD, 48));
        gradeLabel.setForeground(StyleManager.PRIMARY_DARK);
        gradePanel.add(gradeLabel);
        
        // Score display
        scoreLabel = new JLabel("8/10");
        scoreLabel.setFont(new Font("Segoe UI", Font.BOLD, 36));
        scoreLabel.setForeground(StyleManager.TEXT_PRIMARY);
        scoreLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        percentageLabel = new JLabel("80%");
        percentageLabel.setFont(StyleManager.HEADING_FONT);
        percentageLabel.setForeground(StyleManager.ACCENT_GREEN);
        percentageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        messageLabel = new JLabel("Excellent Performance!");
        messageLabel.setFont(StyleManager.SUBTITLE_FONT);
        messageLabel.setForeground(StyleManager.TEXT_SECONDARY);
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        // Student info panel
        JPanel infoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(StyleManager.SURFACE);
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
            }
        };
        infoPanel.setOpaque(false);
        infoPanel.setLayout(new GridLayout(3, 2, 20, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        infoPanel.setMaximumSize(new Dimension(500, 150));
        
        nameLabel = createInfoLabel("👤 Name:", "Student Name");
        branchLabel = createInfoLabel("🎓 Branch:", "Computer Science");
        semLabel = createInfoLabel("📚 Semester:", "5th Sem");
        usnLabel = createInfoLabel("🆔 USN:", "1XX21CS001");
        timeLabel = createInfoLabel("⏱️ Time Used:", "8:30");
        dateLabel = createInfoLabel("📅 Date:", "28 May 2026");
        
        infoPanel.add(nameLabel);
        infoPanel.add(branchLabel);
        infoPanel.add(semLabel);
        infoPanel.add(usnLabel);
        infoPanel.add(timeLabel);
        infoPanel.add(dateLabel);
        
        // Stats panel
        statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
        statsPanel.setOpaque(false);
        statsPanel.setMaximumSize(new Dimension(500, 80));
        
        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);
        
        JButton retryButton = StyleManager.createStyledButton("🔄 Try Again", StyleManager.ACCENT_PURPLE);
        retryButton.addActionListener(e -> app.restartQuiz());
        
        JButton exitButton = StyleManager.createStyledButton("🚪 Exit", StyleManager.ACCENT_RED);
        exitButton.addActionListener(e -> System.exit(0));
        
        buttonPanel.add(retryButton);
        buttonPanel.add(exitButton);
        
        // Add all components
        cardPanel.add(headerLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(gradePanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        cardPanel.add(scoreLabel);
        cardPanel.add(percentageLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        cardPanel.add(messageLabel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        cardPanel.add(infoPanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        cardPanel.add(statsPanel);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 25)));
        cardPanel.add(buttonPanel);
        
        backgroundPanel.add(cardPanel);
        add(backgroundPanel, BorderLayout.CENTER);
    }
    
    private JLabel createInfoLabel(String title, String value) {
        JLabel label = new JLabel("<html><span style='color:#a6adc8;'>" + title + "</span><br/>" +
                                  "<span style='color:#cdd6f4; font-weight:bold;'>" + value + "</span></html>");
        label.setFont(StyleManager.BODY_FONT);
        return label;
    }
    
    public void displayResults(String name, String branch, String sem, String usn, 
                               int score, int total, int timeRemaining) {
        int percentage = (score * 100) / total;
        
        // Update grade
        String grade;
        Color gradeColor;
        String message;
        
        if (percentage >= 90) {
            grade = "A+";
            gradeColor = StyleManager.ACCENT_GREEN;
            message = "🌟 Outstanding Performance!";
        } else if (percentage >= 80) {
            grade = "A";
            gradeColor = StyleManager.ACCENT_GREEN;
            message = "🎯 Excellent Work!";
        } else if (percentage >= 70) {
            grade = "B+";
            gradeColor = StyleManager.ACCENT_BLUE;
            message = "👍 Great Job!";
        } else if (percentage >= 60) {
            grade = "B";
            gradeColor = StyleManager.ACCENT_BLUE;
            message = "💪 Good Effort!";
        } else if (percentage >= 50) {
            grade = "C";
            gradeColor = StyleManager.ACCENT_YELLOW;
            message = "📚 Keep Practicing!";
        } else if (percentage >= 40) {
            grade = "D";
            gradeColor = StyleManager.ACCENT_YELLOW;
            message = "📖 Need More Study!";
        } else {
            grade = "F";
            gradeColor = StyleManager.ACCENT_RED;
            message = "💡 Don't Give Up!";
        }
        
        gradeLabel.setText(grade);
        scoreLabel.setText(score + "/" + total);
        percentageLabel.setText(percentage + "%");
        percentageLabel.setForeground(gradeColor);
        messageLabel.setText(message);
        
        // Update info labels
        nameLabel.setText("<html><span style='color:#a6adc8;'>👤 Name:</span><br/>" +
                         "<span style='color:#cdd6f4; font-weight:bold;'>" + name + "</span></html>");
        branchLabel.setText("<html><span style='color:#a6adc8;'>🎓 Branch:</span><br/>" +
                           "<span style='color:#cdd6f4; font-weight:bold;'>" + branch + "</span></html>");
        semLabel.setText("<html><span style='color:#a6adc8;'>📚 Semester:</span><br/>" +
                        "<span style='color:#cdd6f4; font-weight:bold;'>" + sem + "</span></html>");
        usnLabel.setText("<html><span style='color:#a6adc8;'>🆔 USN:</span><br/>" +
                        "<span style='color:#cdd6f4; font-weight:bold;'>" + usn + "</span></html>");
        
        int timeUsed = (total * 60) - (timeRemaining + (total - 1) * 60);
        int minutes = timeUsed / 60;
        int seconds = timeUsed % 60;
        timeLabel.setText("<html><span style='color:#a6adc8;'>⏱️ Time:</span><br/>" +
                         "<span style='color:#cdd6f4; font-weight:bold;'>" + minutes + "m " + seconds + "s</span></html>");
        
        String currentDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
        dateLabel.setText("<html><span style='color:#a6adc8;'>📅 Date:</span><br/>" +
                         "<span style='color:#cdd6f4; font-weight:bold;'>" + currentDate + "</span></html>");
        
        // Update stats
        statsPanel.removeAll();
        statsPanel.add(createStatBox("✓ Correct", String.valueOf(score), StyleManager.ACCENT_GREEN));
        statsPanel.add(createStatBox("✗ Wrong", String.valueOf(total - score), StyleManager.ACCENT_RED));
        statsPanel.add(createStatBox("📊 Total", String.valueOf(total), StyleManager.ACCENT_PURPLE));
        statsPanel.revalidate();
        statsPanel.repaint();
    }
    
    private JPanel createStatBox(String label, String value, Color color) {
        JPanel panel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2d.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), 40));
                g2d.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
                g2d.setColor(color);
                g2d.setStroke(new BasicStroke(2));
                g2d.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
            }
        };
        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        panel.setPreferredSize(new Dimension(100, 70));
        
        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(color);
        valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel titleLabel = new JLabel(label);
        titleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        titleLabel.setForeground(StyleManager.TEXT_SECONDARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(valueLabel);
        panel.add(titleLabel);
        
        return panel;
    }
}
