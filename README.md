🎓 School Management System



A desktop application made with Java (Swing) and MySQL to help manage basic school operations like students, teachers, and subjects.



👥 Team



Adem Chafra



Belhssan Bouaziz



⚙️ Technologies Used



Java Swing



MySQL



JDBC



NetBeans



📂 Features



CRUD operations (Create, Read, Update, Delete) for students, teachers, subjects, and departments.



Connects to a MySQL database for data storage



Simple and easy-to-use interface



🗄️ Database Connection



In DatabaseConnection.java, change the MySQL credentials if needed:



connection = DriverManager.getConnection(

&nbsp;   "jdbc:mysql://localhost:3306/projet\_java?useSSL=false", 

&nbsp;   "root", 

&nbsp;   "xxxx" // replace with your actual MySQL password

);



🚀 How to Run



Open the project in NetBeans (or any IDE that supports Swing).



Make sure MySQL is running on your computer.



Create a database named projet\_java.



Run the project.

