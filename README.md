# Bank Management System

A comprehensive Java-based banking application with GUI interface for managing customer accounts, transactions, and various account types including savings, debit, and credit accounts.

## 🏦 Features

- **Customer Management**: Add, view, and manage customer information
- **Multiple Account Types**: 
  - Savings Accounts
  - Debit Accounts
  - Credit Accounts
- **Transaction Processing**: Add and track financial transactions
- **Account Operations**:
  - Open new accounts
  - Delete existing accounts
  - View account balances
- **Data Persistence**: CSV-based storage for customer and account data
- **User-friendly GUI**: Swing-based graphical interface for easy navigation

## 🛠️ Technologies Used

- **Language**: Java
- **GUI Framework**: Java Swing
- **Build Tool**: Apache Ant
- **IDE**: NetBeans
- **Data Storage**: CSV files

## 📋 Prerequisites

- Java Development Kit (JDK) 8 or higher
- Apache Ant (for building)
- NetBeans IDE (optional, for development)

## 🚀 Installation & Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/yourusername/bank-management-system.git
   cd bank-management-system
   ```

2. **Build the project**
   ```bash
   ant compile
   ```

3. **Run the application**
   ```bash
   ant run
   ```

   Or directly using Java:
   ```bash
   java -cp build/classes GUI.GuiProject
   ```

## 📁 Project Structure

```
├── src/
│   ├── Account/          # Account classes (Savings, Debit, Credit)
│   ├── Customer/         # Customer management
│   ├── Database/         # Database I/O operations
│   ├── Functionalities/  # Core banking functionalities
│   ├── GUI/              # Graphical user interface
│   └── Transaction/      # Transaction handling
├── build/                # Compiled classes
├── *.csv                 # Data storage files
├── build.xml             # Ant build configuration
└── manifest.mf           # JAR manifest file
```

## 💾 Data Files

The application uses CSV files for data persistence:
- `customers.csv` - Customer information
- `savings_accounts.csv` - Savings account details
- `debit_accounts.csv` - Debit account details
- `credit_accounts.csv` - Credit account details

## 🎯 Usage

1. Launch the application
2. Select or add a customer from the dropdown menu
3. Choose account operations:
   - Open a new account
   - View account details
   - Add transactions
   - Delete accounts

## 🤝 Contributing

Contributions are welcome! Please feel free to submit a Pull Request.

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

Your Name - [@yourusername](https://github.com/yourusername)

## 🙏 Acknowledgments

- Built as a learning project for understanding Java GUI and file-based data management
- Demonstrates object-oriented programming principles
- Implements basic banking operations and workflows

## 📧 Contact

For any queries or suggestions, please open an issue or reach out via [your-email@example.com](mailto:your-email@example.com)

---

⭐ Star this repository if you find it helpful!
