package com.xworkz.task.president;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class PresidentRunner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/task1";
        String userId = "root";
        String pwd = "Shashank@123";
        try {
            Connection connection = DriverManager.getConnection(url, userId, pwd);
            Statement statement = connection.createStatement();
//            statement.executeUpdate("insert into president values (1,'Xi jinping','china','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (2,'Ram nath kovind','india','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (3,'Qasym toqaev','kazakhstan','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (4,'Salman','saudi arabia','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (5,'Ali khamenei','iran','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (6,'Battulga','mongolia','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (7,'Joko widodo','indonesia','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (8,'Arif alvi','pakistan','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (9,'Recep erdogan','turkey','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (10,'Min aung hlaing','myanmar','bjp',2014,2024,70,'new delhi','law','current')");
//            statement.executeUpdate("insert into president values (11,'Mohammad akhund','afghanistan','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (12,'Abdrabbuh hadi','yemen','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (13,'Maha vajiralongkorn','thailand','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (14,'Berdimuhamedow','turkmenistan','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (15,'Mirziyoyev','uzbekistan','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (16,'Barham salih','iraq','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (17,'Naruhito','japan','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (18,'Nguyen phu trong','vietnam','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (19,'Abdullah sultan','malaysia','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (20,'Haitham bin tarik','oman','congress',2004,2014,76,'new delhi','economics','former')");
//            statement.executeUpdate("insert into president values (21,'Rodrigo duterte','philippines','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (22,'Thongloun sisoulith','laos','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (23,'Sadyr japarov','kyrgyzstan','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (24,'Bashar al assad','syria','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (25,'Norodom sihamoni','cambodia','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (26,'Abdul hamid','bangladesh','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (27,'Bidhya bhandari','nepal','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (28,'Emomali rahmon','tajikistan','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (29,'Kim jong un','north korea','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (30,'Yoon suk yeol','south korea','communist',2010,2025,72,'beijing','engineering','current')");
//            statement.executeUpdate("insert into president values (31,'Abdullah ii','jordan','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (32,'Sheikh khalifa','uae','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (33,'Ilham aliyev','azerbaijan','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (34,'Salome zourabichvili','georgia','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (35,'Gotabaya rajapaksa','sri lanka','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (36,'Abdel el sisi','egypt','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (37,'Jigme wangchuck','bhutan','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (38,'Tsai ing wen','taiwan','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (39,'Armen sarksyan','armenia','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (40,'Reuven rivlin','israel','royal',2000,2030,78,'london','military','current')");
//            statement.executeUpdate("insert into president values (41,'Sheikh nawaf','kuwait','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (42,'Sheikh tamim','qatar','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (43,'Michel aoun','lebanon','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (44,'Nicos anastasiades','cyprus','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (45,'Mahmoud abbas','palestine','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (46,'Hassanal bolkiah','brunei','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (47,'Sheikh hamad','bahrain','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (48,'Halimah yacob','singapore','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (49,'Ibrahim solih','maldives','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (50,'Vladimir putin','russia','independent',1998,2020,80,'moscow','law','former')");
//            statement.executeUpdate("insert into president values (51,'Zelenskyy','ukraine','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (52,'Macron','france','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (53,'Felipe vi','spain','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (54,'Carl gustaf','sweden','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (55,'Harald v','norway','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (56,'Frank steinmeier','germany','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (57,'Sauli niinisto','finland','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (58,'Andrzej duda','poland','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (59,'Sergio mattarella','italy','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (60,'Charles iii','uk','democratic',2016,2026,68,'paris','political science','current')");
//            statement.executeUpdate("insert into president values (61,'Klaus iohannis','romania','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (62,'Lukashenko','belarus','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (63,'Katerina','greece','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (64,'Rumen radev','bulgaria','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (65,'Gudni','iceland','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (66,'Janos ader','hungary','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (67,'Marcelo sousa','portugal','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (68,'Alexander bellen','austria','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (69,'Milos zeman','czech republic','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (70,'Aleksandar vucic','serbia','republican',2012,2024,74,'washington','economics','current')");
//            statement.executeUpdate("insert into president values (71,'Michael higgins','ireland','labour',2018,2023,66,'dublin','arts','former')");
//            statement.executeUpdate("insert into president values (72,'Gitanas nauseda','lithuania','labour',2018,2023,66,'dublin','arts','former')");
//            statement.executeUpdate("insert into president values (73,'Egils levits','latvia','labour',2018,2023,66,'dublin','arts','former')");
//            statement.executeUpdate("insert into president values (74,'Zoran milanovic','croatia','labour',2018,2023,66,'dublin','arts','former')");
//            statement.executeUpdate("insert into president values (75,'Zuzana caputova','slovakia','labour',2018,2023,66,'dublin','arts','former')");

            statement.executeUpdate("update president set political_party='congress' where president_id=1");
            statement.executeUpdate("update president set term_end_year=2030 where president_id=2");


        } catch (SQLException e) {
            System.out.println("in the catch block");
            e.printStackTrace();
        }
    }
}
