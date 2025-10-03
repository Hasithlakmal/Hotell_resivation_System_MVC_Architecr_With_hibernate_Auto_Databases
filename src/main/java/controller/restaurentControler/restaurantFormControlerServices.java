package controller.restaurentControler;

import model.BillingInfo;
import model.RestaurantDetails;

import java.sql.SQLException;
import java.util.List;

public interface restaurantFormControlerServices {

    List<RestaurantDetails> getRestaurantInfo() throws SQLException;

    int addBill(BillingInfo res);


}
