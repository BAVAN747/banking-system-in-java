import javax.swing.*;
import java.awt.*;
import java.util.*;

public class BankingSystem {

    static String currentUser = "";
    static int currentAccount = 0;
    static int currentBalance = 0;

    static HashMap<String, UserData> users = new HashMap<>();
    static HashMap<String, ArrayList<String>> history = new HashMap<>();

    // ---------- MAIN ----------
    public static void main(String[] args) {
        UIManager.put("Button.font", new Font("Arial", Font.BOLD, 16));
        UIManager.put("Label.font", new Font("Arial", Font.BOLD, 16));
        UIManager.put("TextField.font", new Font("Arial", Font.PLAIN, 16));

        showMainDashboard();
    }

    // ---------- BASE WINDOW ----------
    public static JFrame baseFrame(String title, int w, int h) {
        JFrame frame = new JFrame(title);
        frame.setSize(w, h);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        return frame;
    }

    public static JButton styledButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(new Color(30, 144, 255));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        return btn;
    }

    public static void msg(Component c, String m) {
        JOptionPane.showMessageDialog(c, m);
    }

    // ---------- MAIN SCREEN ----------
    public static void showMainDashboard() {
        JFrame frame = baseFrame("Banking System", 400, 350);

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));

        JButton loginBtn = styledButton("Login");
        JButton registerBtn = styledButton("Register");

        panel.add(loginBtn);
        panel.add(registerBtn);

        frame.add(panel);
        frame.setVisible(true);

        loginBtn.addActionListener(e -> {
            frame.dispose();
            showLoginPage();
        });

        registerBtn.addActionListener(e -> {
            frame.dispose();
            showRegisterPage();
        });
    }

    // ---------- REGISTER ----------
    public static void showRegisterPage() {
        JFrame frame = baseFrame("Register", 450, 400);

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField username = new JTextField();
        JTextField phone = new JTextField();
        JPasswordField password = new JPasswordField();

        JButton regBtn = styledButton("Register");
        JButton backBtn = styledButton("Back");

        panel.add(new JLabel("Username:"));
        panel.add(username);
        panel.add(new JLabel("Phone Number (Start with 9):"));
        panel.add(phone);
        panel.add(new JLabel("Password:"));
        panel.add(password);
        panel.add(regBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.setVisible(true);

        regBtn.addActionListener(e -> {
            String user = username.getText().trim();
            String ph = phone.getText().trim();
            String pass = new String(password.getPassword());

            if (user.isEmpty() || ph.isEmpty() || pass.isEmpty()) {
                msg(frame, "All fields are required!");
                return;
            }

            if (!ph.startsWith("9") || ph.length() != 10) {
                msg(frame, "");
                return;
            }

            if (users.containsKey(user)) {
                msg(frame, "Username already exists!");
                return;
            }

            int acc = 100000 + new Random().nextInt(900000);
            users.put(user, new UserData(user, ph, pass, acc, 0));
            history.put(user, new ArrayList<>());

            msg(frame, "Registration Successful!\nYour Account No: " + acc);

            frame.dispose();
            showMainDashboard();
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            showMainDashboard();
        });
    }

    // ---------- LOGIN ----------
    public static void showLoginPage() {
        JFrame frame = baseFrame("Login", 400, 350);

        JPanel panel = new JPanel(new GridLayout(5, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        JTextField username = new JTextField();
        JPasswordField password = new JPasswordField();
        JButton loginBtn = styledButton("Login");
        JButton backBtn = styledButton("Back");

        panel.add(new JLabel("Username:"));
        panel.add(username);
        panel.add(new JLabel("Password:"));
        panel.add(password);
        panel.add(loginBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.setVisible(true);

        loginBtn.addActionListener(e -> {
            String user = username.getText().trim();
            String pass = new String(password.getPassword());

            if (!users.containsKey(user)) {
                msg(frame, "User not found!");
                return;
            }

            UserData ud = users.get(user);

            if (!ud.password.equals(pass)) {
                msg(frame, "Incorrect password!");
                return;
            }

            currentUser = user;
            currentAccount = ud.accountNo;
            currentBalance = ud.balance;

            frame.dispose();
            showUserDashboard();
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            showMainDashboard();
        });
    }

    // ---------- USER DASHBOARD ----------
    public static void showUserDashboard() {
        JFrame frame = baseFrame("Welcome " + currentUser, 400, 500);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel topPanel = new JPanel(new GridLayout(2, 1));
        JLabel nameLbl = new JLabel("Account Holder: " + currentUser);
        JLabel accLbl = new JLabel("Account Number: " + currentAccount);

        nameLbl.setFont(new Font("Arial", Font.BOLD, 18));
        accLbl.setFont(new Font("Arial", Font.PLAIN, 17));

        topPanel.add(nameLbl);
        topPanel.add(accLbl);

        JPanel panel = new JPanel(new GridLayout(5, 1, 15, 15));
        JButton balanceBtn = styledButton("Check Balance");
        JButton depositBtn = styledButton("Deposit");
        JButton withdrawBtn = styledButton("Withdraw");
        JButton historyBtn = styledButton("Transaction History");
        JButton logoutBtn = styledButton("Logout");

        panel.add(balanceBtn);
        panel.add(depositBtn);
        panel.add(withdrawBtn);
        panel.add(historyBtn);
        panel.add(logoutBtn);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(panel, BorderLayout.CENTER);

        frame.add(mainPanel);
        frame.setVisible(true);

        balanceBtn.addActionListener(e -> msg(frame, "Current Balance: ₹" + currentBalance));

        depositBtn.addActionListener(e -> {
            frame.dispose();
            showDepositPage();
        });

        withdrawBtn.addActionListener(e -> {
            frame.dispose();
            showWithdrawPage();
        });

        historyBtn.addActionListener(e -> {
            frame.dispose();
            showHistoryPage();
        });

        logoutBtn.addActionListener(e -> {
            msg(frame, "Logged Out Successfully!");
            currentUser = "";
            currentAccount = 0;
            currentBalance = 0;

            frame.dispose();
            showMainDashboard();
        });
    }

    // ---------- DEPOSIT ----------
    public static void showDepositPage() {
        JFrame frame = baseFrame("Deposit Money", 400, 350);

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField amtText = new JTextField();
        JButton depBtn = styledButton("Deposit");
        JButton backBtn = styledButton("Back");

        panel.add(new JLabel("Enter Amount:"));
        panel.add(amtText);
        panel.add(depBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.setVisible(true);

        depBtn.addActionListener(e -> {
            try {
                int amt = Integer.parseInt(amtText.getText());

                // MINIMUM DEPOSIT RULE
                if (amt < 500) {
                    msg(frame, "Minimum Deposit is ₹500!");
                    return;
                }

                currentBalance += amt;
                users.get(currentUser).balance = currentBalance;
                history.get(currentUser).add("Deposited ₹" + amt);

                msg(frame, "Amount Deposited!");
                frame.dispose();
                showUserDashboard();

            } catch (Exception ex) {
                msg(frame, "Invalid Amount!");
            }
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            showUserDashboard();
        });
    }

    // ---------- WITHDRAW ----------
    public static void showWithdrawPage() {
        JFrame frame = baseFrame("Withdraw Money", 400, 350);

        JPanel panel = new JPanel(new GridLayout(3, 1, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        JTextField amtText = new JTextField();
        JButton wBtn = styledButton("Withdraw");
        JButton backBtn = styledButton("Back");

        panel.add(new JLabel("Enter Amount:"));
        panel.add(amtText);
        panel.add(wBtn);
        panel.add(backBtn);

        frame.add(panel);
        frame.setVisible(true);

        wBtn.addActionListener(e -> {
            try {
                int amt = Integer.parseInt(amtText.getText());

                // MINIMUM WITHDRAWAL RULE
                if (amt < 100) {
                    msg(frame, "Minimum Withdrawal is ₹100!");
                    return;
                }

                if (amt > currentBalance) {
                    msg(frame, "Insufficient Balance!");
                    return;
                }

                currentBalance -= amt;
                users.get(currentUser).balance = currentBalance;
                history.get(currentUser).add("Withdrawn ₹" + amt);

                msg(frame, "Amount Withdrawn!");
                frame.dispose();
                showUserDashboard();

            } catch (Exception ex) {
                msg(frame, "Invalid Amount!");
            }
        });

        backBtn.addActionListener(e -> {
            frame.dispose();
            showUserDashboard();
        });
    }

    // ---------- HISTORY ----------
    public static void showHistoryPage() {
        JFrame frame = baseFrame("Transaction History", 400, 400);

        JTextArea area = new JTextArea();
        area.setEditable(false);

        ArrayList<String> h = history.get(currentUser);

        if (h.isEmpty()) area.setText("No Transactions Yet!");
        else {
            StringBuilder sb = new StringBuilder();
            for (String s : h) sb.append(s + "\n");
            area.setText(sb.toString());
        }

        JButton backBtn = styledButton("Back");

        frame.add(new JScrollPane(area), BorderLayout.CENTER);
        frame.add(backBtn, BorderLayout.SOUTH);

        frame.setVisible(true);

        backBtn.addActionListener(e -> {
            frame.dispose();
            showUserDashboard();
        });
    }
}

// ---------- USER DATA CLASS ----------
class UserData {
    String username, phone, password;
    int accountNo, balance;

    UserData(String u, String p, String pw, int acc, int bal) {
        username = u;
        phone = p;
        password = pw;
        accountNo = acc;
        balance = bal;
    }
}
