
# Secure File Vault – JavaFX Desktop Project.

## Defaults chosen:
•Build: Maven
•Database: SQLite (file: secure_vault.db created in working dir)
•Encryption: AES utility included (simple demo key)
•UI: Simple/modern FXML layout
•IDE: Recommended IntelliJ IDEA (or Eclipse/VS Code)

Run (Maven)

Make sure you have JDK 11+ and Maven installed.

## To Run:

mvn clean javafx:run

## Notes
•Login is mocked: username = admin, password = password123.
•Database file secure_vault.db will be created in the project's working directory.
•Encryption key in EncryptionUtil is for demo only. For production with need to use Strong Key.
