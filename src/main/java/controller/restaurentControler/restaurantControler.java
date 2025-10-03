package controller.restaurentControler;

import db.DBConnection;
import model.BillingInfo;
import model.RestaurantDetails;
import org.hibernate.Session;

import java.sql.SQLException;
import java.util.List;

public class restaurantControler implements restaurantFormControlerServices {

    DBConnection dbConnection=new DBConnection();

    public List<RestaurantDetails> getRestaurantInfo() throws SQLException {

//        Connection connection = DBConnection.getDbConnection_instence().getConnection();
//        PreparedStatement preparedStatement = connection.prepareStatement("select * from restaurent");
//        return preparedStatement.executeQuery();


        List<RestaurantDetails> restaurantDetails;

        Session session = dbConnection.executeSession(3);

         restaurantDetails = session.createQuery("from RestaurantDetails",RestaurantDetails.class).getResultList();



        dbConnection.finalSessionClose();


        return restaurantDetails;

    }

    public int addBill(BillingInfo res) {

//        try {
//            Connection connection = DBConnection.getDbConnection_instence().getConnection();
//            PreparedStatement preparedStatement = connection.prepareStatement("insert into bill values (?,?,?,?,?)");
//
//            preparedStatement.setObject(1,res.getItemcode());
//            preparedStatement.setObject(2,res.getQty());
//            preparedStatement.setObject(3,res.getDescription());
//            preparedStatement.setObject(4,res.getPrice());
//            preparedStatement.setObject(5,res.getDate());
//
//            return preparedStatement.executeUpdate();
//
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }
//


        Session session = dbConnection.executeSession(4);
        session.persist(res);

        return dbConnection.finalSessionClose();

    }

    }
