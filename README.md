# MiniBank

Java console project for a team of four. Java 17 or a compatible newer JDK configured in Eclipse is required. No database or external libraries.

| Person | File | Module |
| --- | --- | --- |
| 1 | src/Loans.java | Loans |
| 2 | src/Savings.java | Savings |
| 3 | src/Transfers.java | Transfers and currency conversion |
| 4 | src/ATM.java | ATM and account |

Each file has its own main method and can run independently. These are starter files, not completed banking features.

## Import into Eclipse

1. File > Import > Git > Projects from Git > Clone URI.
2. Enter the GitHub repository URL and select the branch.
3. Choose Import existing Eclipse projects and finish.
4. If needed, configure the Java 17 execution environment under Window > Preferences > Java > Installed JREs / Execution Environments.
5. Right-click your Java file > Run As > Java Application.

If the repository is already cloned, use File > Import > General > Existing Projects into Workspace and select the repository folder.

## GitHub setup

Extract the ZIP and commit its contents (including .project, .classpath, .settings and .gitignore) at the repository root. Do not upload the ZIP itself. Do not commit bin or workspace metadata.

Pull before working. Commit and push your own changes. Each member edits their assigned file to minimize conflicts.
