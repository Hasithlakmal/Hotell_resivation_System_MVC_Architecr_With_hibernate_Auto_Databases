package controller.roomControler;

import db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.CustormerDetails;
import model.RoomDetails;
import org.hibernate.Session;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class RoomManagementControler implements RoomManagementControlerServers {

    DBConnection dbConnection = new DBConnection();

    //public int addRoomDetails(int roomNumber, String roomType , double pricePerNight , String description , String  roomStatus  ){
    @Override
    public int addRoomDetails(RoomDetails roomDetails) {


//


        Session session = dbConnection.executeSession(2);
        session.persist(roomDetails);

        return dbConnection.finalSessionClose();

    }

    @Override
public int deleteRoomDetails (String txtRoomNumber) {


//    try {
//        Connection connection =DBConnection.getDbConnection_instence().getConnection();
//        PreparedStatement preparedStatement = connection.prepareStatement("  delete from rooms  where room_number ='" + txtRoomNumber + "' ");
//        return preparedStatement.executeUpdate();
//
//
//    } catch (SQLException e) {
//        throw new RuntimeException(e);
//    }

        Session session = dbConnection.executeSession(2);
        session.remove(session.find(RoomDetails.class,txtRoomNumber));
        return dbConnection.finalSessionClose();

    }

    @Override
    public int updateRoomDetails(RoomDetails roomDetails ){

//    public int updateRoomDetails(int roomNumber, String roomType , double pricePerNight , String description , String  roomStatus ){


//        try {
//            Connection connection =DBConnection.getDbConnection_instence().getConnection();
//            PreparedStatement preparedStatement = connection.prepareStatement("  update rooms set room_type='" + roomType + "',price_per_night='" +pricePerNight + "',description='" + description + "',room_status='" + roomStatus + "' where room_number='" + roomNumber + "'  ");
//            return preparedStatement.  executeUpdate();
//
//        } catch (SQLException e) {
//
//            throw new RuntimeException(e);
//        }

        Session session = dbConnection.executeSession(2);
        session.merge(roomDetails);
        return dbConnection.finalSessionClose();


    }


        @Override
    public ObservableList<RoomDetails> setLoadRoomDetails() {

        ObservableList roomDetails= FXCollections.observableArrayList();

//        try {
//            Connection connection =DBConnection.getDbConnection_instence().getConnection();
//            PreparedStatement preparedStatement = connection.prepareStatement("Select * FROM rooms;");
//            ResultSet resultSet = preparedStatement.executeQuery();
//
//            while (resultSet.next()) {
//                roomDetails.add(new RoomDetails(
//                                resultSet.getInt("room_number"),
//                                resultSet.getString("room_type"),
//                                resultSet.getDouble("price_per_night"),
//                                resultSet.getString("description"),
//                                resultSet.getString("room_status")
//                        )
//                );
//            }
//
//
//
////            System.out.println(roomDetails);
//        } catch (SQLException e) {
//            throw new RuntimeException(e);
//        }

            Session session = dbConnection.executeSession(2);


            List<RoomDetails> from_roomDetails = session.createQuery("from RoomDetails", model.RoomDetails.class).getResultList();
            for (RoomDetails r : from_roomDetails) {

                roomDetails.add(r);

            }

            dbConnection.finalSessionClose();

            return roomDetails;


    }


}
