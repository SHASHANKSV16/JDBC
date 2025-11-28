package com.xworkz.task.sports;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class sportsRunner {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/task1";
        String userId = "root";
        String pwd = "Shashank@123";
        try{
           Connection connection = DriverManager.getConnection(url,userId,pwd);
            Statement statement = connection.createStatement();
            statement.executeUpdate("insert into sports values (1,'Aerobatics','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (2,'Air racing','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (3,'Drone racing','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (4,'Formula one air racing','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (5,'Formula v air racing','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (6,'Hot air ballooning','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (7,'Cluster ballooning','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (8,'Hopper ballooning','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (9,'Gliding','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (10,'Hang gliding','air sport','usa',1,'aircraft','30 min','high',1920,'fai')");
            statement.executeUpdate("insert into sports values (11,'Powered hang glider','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (12,'Human-powered aircraft','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (13,'Model aircraft','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (14,'Parachuting','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (15,'Base jumping','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (16,'Skysurfing','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (17,'Wingsuit flying','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (18,'Bodyflight','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (19,'Paragliding','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (20,'Powered paragliding','air sport','france',2,'powered glider','45 min','medium',1980,'fai')");
            statement.executeUpdate("insert into sports values (21,'Ultralight aviation','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (22,'Bovines','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (23,'Recortes','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (24,'Bull-leaping','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (25,'Course landaise','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (26,'Jallikattu','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (27,'Bullfighting','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (28,'Bull wrestling','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (29,'Bataille de reines','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (30,'Combat de reines','animal sport','india',2,'animals','25 min','high',1600,'local')");
            statement.executeUpdate("insert into sports values (31,'Tōgyū','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (32,'Idi probak','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (33,'Kambala','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (34,'Pacu jawi','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (35,'Running of the bulls','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (36,'Yak polo','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (37,'Yak racing','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (38,'Yak skiing','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (39,'Agility running','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (40,'Baiting','dog sport','uk',1,'dog','20 min','medium',1900,'akc')");
            statement.executeUpdate("insert into sports values (41,'Dog fighting','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (42,'Venatio','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (43,'Hog-dog rodeo','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (44,'Sheepdog trial','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (45,'Treibball','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (46,'Heelwork to music','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (47,'Musical canine freestyle','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (48,'Obedience trial','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (49,'Rally obedience','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (50,'Schutzhund','dog sport','germany',1,'track','15 min','medium',1950,'akc')");
            statement.executeUpdate("insert into sports values (51,'Bikejoring','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (52,'Canicross','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (53,'Carting','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (54,'Dog scootering','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (55,'Mushing','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (56,'Skijoring','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (57,'Weight pulling','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (58,'Dachshund racing','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (59,'Greyhound racing','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (60,'Shepherds shemozzle','dog sport','canada',4,'sled','90 min','high',1850,'ifss')");
            statement.executeUpdate("insert into sports values (61,'Sled dog racing','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (62,'Terrier racing','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (63,'Beagling','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (64,'Coon hunting','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (65,'Coursing','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (66,'Drag hunting','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (67,'Earthdog trial','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (68,'Field trial','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (69,'Fox hunting','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (70,'Hare coursing','dog sport','usa',1,'weights','10 min','medium',1970,'akc')");
            statement.executeUpdate("insert into sports values (71,'Hound trailing','dog sport','india',1,'wheat tools','60 min','medium',1800,'local')");
            statement.executeUpdate("insert into sports values (72,'Lure coursing','dog sport','india',1,'wheat tools','60 min','medium',1800,'local')");
            statement.executeUpdate("insert into sports values (73,'Nosework','dog sport','india',1,'wheat tools','60 min','medium',1800,'local')");
            statement.executeUpdate("insert into sports values (74,'Tracking trial','dog sport','india',1,'wheat tools','60 min','medium',1800,'local')");
            statement.executeUpdate("insert into sports values (75,'Trail hunting','dog sport','india',1,'wheat tools','60 min','medium',1800,'local')");
            statement.executeUpdate("update sports set popularity='very high' where sport_id=1");
            statement.executeUpdate("update sports set match_duration='40 min' where sport_id=2");
            statement.executeUpdate("update sports set sports_federation='international federation' where sport_id=4");


            statement.executeUpdate("delete from sports where sport_id = 5");
            statement.executeUpdate("delete from sports where category = 'dog sport'");

        } catch (SQLException e) {
            System.out.println("in the catch block");
            e.printStackTrace();
        }

    }
}
