package db;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DBConnection {

//    private static DBConnection instence;
//    private final Connection connection;
//
//    private DBConnection() throws SQLException {
//
//        connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hotel_reservation","root","1234");
//
//
//    }
//
//    public Connection getConnection() {
//        return connection;
//    }
//
//    public static DBConnection getDbConnection_instence() throws SQLException {
//
//        if (instence == null) {
//
//            instence = new DBConnection();
//        }
//
//        return instence;
//    }


    private SessionFactory factory;
    private int Anotationclass;

    private Session session;

    private Transaction transaction;

    public Session executeSession(int i) {

        Configuration config = new Configuration();

        if (i == 1) {

            config.addAnnotatedClass(model.CustormerDetails.class);

        } else if (i == 2) {

            config.addAnnotatedClass(model.RoomDetails.class);

        }else if (i==3){

            config.addAnnotatedClass(model.RestaurantDetails.class);

        } else if (i==4) {

            config.addAnnotatedClass(model.BillingInfo.class);

        }


        config.configure("hibernate.cfg.xml");

        factory = config.buildSessionFactory();
        session = factory.openSession();

        transaction = session.beginTransaction();


        return session;


    }

    public int finalSessionClose() {

        transaction.commit();
        session.close();
        factory.close();

        return 1;

    }

}
