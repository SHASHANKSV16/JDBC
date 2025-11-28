package com.xworkz.task.sweet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SweetRunner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/task1";
        String userId = "root";
        String pwd = "Shashank@123";

        try {
            Connection connection = DriverManager.getConnection(url,userId,pwd);
            Statement statement = connection.createStatement();
            statement.executeUpdate("insert into sweet values (1,'Aamras','fruit sweet','mango pulp','120','10','2025-01-01')");
            statement.executeUpdate("insert into sweet values (2,'Ada','fruit sweet','mango pulp','60','20','2025-01-01')");
            statement.executeUpdate("insert into sweet values (3,'Adhirasam','fruit sweet','mango pulp','80','15','2025-01-01')");
            statement.executeUpdate("insert into sweet values (4,'Ariselu','fruit sweet','mango pulp','90','12','2025-01-01')");
            statement.executeUpdate("insert into sweet values (5,'Bal mithai','fruit sweet','mango pulp','150','8','2025-01-01')");
            statement.executeUpdate("insert into sweet values (6,'Balushahi','fruit sweet','mango pulp','110','16','2025-01-01')");
            statement.executeUpdate("insert into sweet values (7,'Barfi','fruit sweet','mango pulp','140','10','2025-01-01')");
            statement.executeUpdate("insert into sweet values (8,'Besan laddu','fruit sweet','mango pulp','70','25','2025-01-01')");
            statement.executeUpdate("insert into sweet values (9,'Boorelu','fruit sweet','mango pulp','85','14','2025-01-01')");
            statement.executeUpdate("insert into sweet values (10,'Sweet breads of india','fruit sweet','mango pulp','55','18','2025-01-01')");
            statement.executeUpdate("insert into sweet values (11,'Bread puddings in india','milk sweet','milk & sugar','65','20','2025-02-01')");
            statement.executeUpdate("insert into sweet values (12,'Cakes of india','milk sweet','milk & sugar','200','5','2025-02-01')");
            statement.executeUpdate("insert into sweet values (13,'Candy of india','milk sweet','milk & sugar','40','30','2025-02-01')");
            statement.executeUpdate("insert into sweet values (14,'Chikki','milk sweet','milk & sugar','50','22','2025-02-01')");
            statement.executeUpdate("insert into sweet values (15,'Chirote','milk sweet','milk & sugar','95','13','2025-02-01')");
            statement.executeUpdate("insert into sweet values (16,'Chocolate of india','milk sweet','milk & sugar','160','9','2025-02-01')");
            statement.executeUpdate("insert into sweet values (17,'Churma','milk sweet','milk & sugar','100','12','2025-02-01')");
            statement.executeUpdate("insert into sweet values (18,'Cotton candy in india','milk sweet','milk & sugar','45','40','2025-02-01')");
            statement.executeUpdate("insert into sweet values (19,'Daulat ki chaat','milk sweet','milk & sugar','130','7','2025-02-01')");
            statement.executeUpdate("insert into sweet values (20,'Dipavali sweets of india','milk sweet','milk & sugar','180','10','2025-02-01')");
            statement.executeUpdate("insert into sweet values (21,'Double ka meetha','festival sweet','dry fruits','90','15','2025-03-01')");
            statement.executeUpdate("insert into sweet values (22,'Falooda','festival sweet','dry fruits','120','12','2025-03-01')");
            statement.executeUpdate("insert into sweet values (23,'Gachak','festival sweet','dry fruits','70','20','2025-03-01')");
            statement.executeUpdate("insert into sweet values (24,'Ghevar','festival sweet','dry fruits','160','8','2025-03-01')");
            statement.executeUpdate("insert into sweet values (25,'Gujia','festival sweet','dry fruits','140','10','2025-03-01')");
            statement.executeUpdate("insert into sweet values (26,'Gulab jamun','festival sweet','dry fruits','150','18','2025-03-01')");
            statement.executeUpdate("insert into sweet values (27,'Gulab jamun in india','festival sweet','dry fruits','155','16','2025-03-01')");
            statement.executeUpdate("insert into sweet values (28,'Gulgula','festival sweet','dry fruits','75','20','2025-03-01')");
            statement.executeUpdate("insert into sweet values (29,'Halva','festival sweet','dry fruits','90','14','2025-03-01')");
            statement.executeUpdate("insert into sweet values (30,'Halwa of india','festival sweet','dry fruits','95','12','2025-03-01')");
            statement.executeUpdate("insert into sweet values (31,'Honey-based food of india','honey sweet','pure honey','110','9','2025-04-01')");
            statement.executeUpdate("insert into sweet values (32,'Ice cream in india','honey sweet','pure honey','130','17','2025-04-01')");
            statement.executeUpdate("insert into sweet values (33,'Imarti','honey sweet','pure honey','110','15','2025-04-01')");
            statement.executeUpdate("insert into sweet values (34,'Jaggery-based food of india','honey sweet','pure honey','100','19','2025-04-01')");
            statement.executeUpdate("insert into sweet values (35,'Jalebi','honey sweet','pure honey','90','25','2025-04-01')");
            statement.executeUpdate("insert into sweet values (36,'Kheer','honey sweet','pure honey','120','14','2025-04-01')");
            statement.executeUpdate("insert into sweet values (37,'Khoa','honey sweet','pure honey','140','10','2025-04-01')");
            statement.executeUpdate("insert into sweet values (38,'Khurchan','honey sweet','pure honey','135','8','2025-04-01')");
            statement.executeUpdate("insert into sweet values (39,'Kidyo (kulkul)','honey sweet','pure honey','85','16','2025-04-01')");
            statement.executeUpdate("insert into sweet values (40,'Kulfi','honey sweet','pure honey','145','14','2025-04-01')");
            statement.executeUpdate("insert into sweet values (41,'Laddu','traditional sweet','jaggery','95','30','2025-05-01')");
            statement.executeUpdate("insert into sweet values (42,'Lavanga','traditional sweet','jaggery','115','11','2025-05-01')");
            statement.executeUpdate("insert into sweet values (43,'Makhan malai','traditional sweet','jaggery','180','6','2025-05-01')");
            statement.executeUpdate("insert into sweet values (44,'Malpua','traditional sweet','jaggery','125','18','2025-05-01')");
            statement.executeUpdate("insert into sweet values (45,'Modak','traditional sweet','jaggery','150','20','2025-05-01')");
            statement.executeUpdate("insert into sweet values (46,'Mohanthal','traditional sweet','jaggery','135','13','2025-05-01')");
            statement.executeUpdate("insert into sweet values (47,'Munthiri kothu','traditional sweet','jaggery','170','9','2025-05-01')");
            statement.executeUpdate("insert into sweet values (48,'Murabba','traditional sweet','jaggery','110','14','2025-05-01')");
            statement.executeUpdate("insert into sweet values (49,'Mysore pak','traditional sweet','jaggery','160','17','2025-05-01')");
            statement.executeUpdate("insert into sweet values (50,'Nankhatai biscuits','traditional sweet','jaggery','90','21','2025-05-01')");
            statement.executeUpdate("insert into sweet values (51,'Parwal sweets','vegetable sweet','parwal & sugar','100','12','2025-06-01')");
            statement.executeUpdate("insert into sweet values (52,'Pastries of india','vegetable sweet','parwal & sugar','140','10','2025-06-01')");
            statement.executeUpdate("insert into sweet values (53,'Patisapta','vegetable sweet','parwal & sugar','120','11','2025-06-01')");
            statement.executeUpdate("insert into sweet values (54,'Peda','vegetable sweet','parwal & sugar','135','14','2025-06-01')");
            statement.executeUpdate("insert into sweet values (55,'Peera (food)','vegetable sweet','parwal & sugar','95','9','2025-06-01')");
            statement.executeUpdate("insert into sweet values (56,'Petha','vegetable sweet','parwal & sugar','105','13','2025-06-01')");
            statement.executeUpdate("insert into sweet values (57,'Phirni','vegetable sweet','parwal & sugar','125','16','2025-06-01')");
            statement.executeUpdate("insert into sweet values (58,'Pitha','vegetable sweet','parwal & sugar','145','20','2025-06-01')");
            statement.executeUpdate("insert into sweet values (59,'Poornalu','vegetable sweet','parwal & sugar','155','18','2025-06-01')");
            statement.executeUpdate("insert into sweet values (60,'Pootharekulu','vegetable sweet','parwal & sugar','165','15','2025-06-01')");
            statement.executeUpdate("insert into sweet values (61,'Puddings of india','pudding sweet','milk base','130','14','2025-07-01')");
            statement.executeUpdate("insert into sweet values (62,'Rasgulla in india','pudding sweet','milk base','150','20','2025-07-01')");
            statement.executeUpdate("insert into sweet values (63,'Rasmalai','pudding sweet','milk base','170','22','2025-07-01')");
            statement.executeUpdate("insert into sweet values (64,'Sevai','pudding sweet','milk base','110','16','2025-07-01')");
            statement.executeUpdate("insert into sweet values (65,'Shankarpali','pudding sweet','milk base','95','25','2025-07-01')");
            statement.executeUpdate("insert into sweet values (66,'Soan papdi','pudding sweet','milk base','140','18','2025-07-01')");
            statement.executeUpdate("insert into sweet values (67,'Suji ka halwa','pudding sweet','milk base','120','21','2025-07-01')");
            statement.executeUpdate("insert into sweet values (68,'Sukhadi','pudding sweet','milk base','135','17','2025-07-01')");
            statement.executeUpdate("insert into sweet values (69,'Sutarfeni','pudding sweet','milk base','155','12','2025-07-01')");
            statement.executeUpdate("insert into sweet values (70,'Sweet poha dishes','pudding sweet','milk base','115','19','2025-07-01')");
            statement.executeUpdate("insert into sweet values (71,'Thekua','festival snack','wheat & jaggery','90','20','2025-08-01')");
            statement.executeUpdate("insert into sweet values (72,'Aamras special','festival snack','wheat & jaggery','140','15','2025-08-01')");
            statement.executeUpdate("insert into sweet values (73,'Modak special','festival snack','wheat & jaggery','165','12','2025-08-01')");
            statement.executeUpdate("insert into sweet values (74,'Kheer special','festival snack','wheat & jaggery','130','18','2025-08-01')");
            statement.executeUpdate("insert into sweet values (75,'Jalebi special','festival snack','wheat & jaggery','110','25','2025-08-01')");

            statement.executeUpdate("update sweet set price ='180'where sweet_id=1");
            statement.executeUpdate("update sweet set quantity='50'where sweet_id=2");
            statement.executeUpdate("update sweet set category ='festival snack' where sweet_id=3");

            statement.executeUpdate("delete from sweet where sweet_id=5");
            statement.executeUpdate("delete from sweet where category='festival snack'");


            System.out.println("excecuted all statements");
        } catch (SQLException e) {
            System.out.println("in the catch block");
           e.printStackTrace();
        }
    }
}
