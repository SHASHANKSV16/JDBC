package com.xworkz.task.hospital;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class hospitalRunner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/task1";
        String userId = "root";
        String pwd = "Shashank@123";
        try {
            Connection connection = DriverManager.getConnection(url, userId, pwd);
            Statement statement = connection.createStatement();
//            statement.executeUpdate("insert into hospital values (1,'City care hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (2,'Apollo hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (3,'Fortis hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (4,'Manipal hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (5,'Kims hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (6,'Sparsh hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (7,'Aster hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (8,'Columbia asia','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (9,'Rainbow hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (10,'Global hospital','bengaluru','9000000001',300,60,'yes',180,1995,'private')");
//            statement.executeUpdate("insert into hospital values (11,'Victoria hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (12,'Bowring hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (13,'Nimhans','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (14,'Jayadeva hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (15,'Kidwai hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (16,'Sanjay gandhi hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (17,'District hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (18,'Taluk hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (19,'General hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (20,'Women hospital','mysuru','9000000011',500,120,'yes',260,1960,'government')");
//            statement.executeUpdate("insert into hospital values (21,'Yashoda hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (22,'Care hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (23,'Medicover hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (24,'Omega hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (25,'Lotus hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (26,'Sunshine hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (27,'Star hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (28,'Seven hills hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (29,'Prime hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (30,'Pulse hospital','hyderabad','9000000021',280,70,'yes',170,1990,'private')");
//            statement.executeUpdate("insert into hospital values (31,'Aiims','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (32,'Safdarjung hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (33,'Ram manohar hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (34,'Lady hardinge hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (35,'Lok nayak hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (36,'Chacha nehru hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (37,'Deen dayal hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (38,'Guru teg hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (39,'Aruna asif hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (40,'Sushruta hospital','delhi','9000000031',800,150,'yes',400,1956,'government')");
//            statement.executeUpdate("insert into hospital values (41,'Tata memorial hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (42,'Lilavati hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (43,'Nanavati hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (44,'Hinduja hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (45,'Kokilaben hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (46,'Breast cancer hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (47,'Asian heart hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (48,'Saifee hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (49,'Wockhardt hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (50,'Jaslok hospital','mumbai','9000000041',450,90,'yes',300,1941,'government')");
//            statement.executeUpdate("insert into hospital values (51,'Amrita hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (52,'Lakeshore hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (53,'Aster medcity','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (54,'Rajagiri hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (55,'Elite mission hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (56,'Mosc hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (57,'Sanjose hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (58,'Pvs hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (59,'Lourdes hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (60,'Susruta hospital','kochi','9000000051',600,130,'yes',350,1998,'private')");
//            statement.executeUpdate("insert into hospital values (61,'Kmc hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (62,'Unity hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (63,'Indira hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (64,'Tejaswini hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (65,'Jyothi hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (66,'Indiana hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (67,'Sharada hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (68,'Highland hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (69,'Atharva hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (70,'Karavali hospital','mangaluru','9000000061',320,75,'yes',200,1992,'private')");
//            statement.executeUpdate("insert into hospital values (71,'District general hospital','shivamogga','9000000071',260,65,'yes',160,1985,'government')");
//            statement.executeUpdate("insert into hospital values (72,'Taluk hospital','shivamogga','9000000071',260,65,'yes',160,1985,'government')");
//            statement.executeUpdate("insert into hospital values (73,'Women and child hospital','shivamogga','9000000071',260,65,'yes',160,1985,'government')");
//            statement.executeUpdate("insert into hospital values (74,'Trauma care hospital','shivamogga','9000000071',260,65,'yes',160,1985,'government')");
//            statement.executeUpdate("insert into hospital values (75,'Ayush hospital','shivamogga','9000000071',260,65,'yes',160,1985,'government')");

            statement.executeUpdate("update hospital set available_beds=90 where hospital_id=1");
            statement.executeUpdate("update hospital set doctors_count=220 where hospital_id=2");
            statement.executeUpdate("update hospital set hospital_type='government' where hospital_id=3");




        } catch (SQLException e) {
            System.out.println("in the catch block");
            e.printStackTrace();
        }
    }
}
