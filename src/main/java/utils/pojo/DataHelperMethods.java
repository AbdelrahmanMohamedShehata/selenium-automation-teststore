package utils.pojo;

import com.fasterxml.jackson.core.type.TypeReference;
import utils.data.*;
import java.util.List;

public class DataHelperMethods {

    public List<LoginData> getLoginPageData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\loginPageData.json",
                new TypeReference<>() {
                });
    }

    public List<SearchKeysData> getSearchKeysData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\searchKeysData.json",
                new TypeReference<>() {
                });
    }

    public List<SearchResultsMessages> getSearchResultsMessages(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\searchResultSMessages.json",
                new TypeReference<>() {
                });
    }

    public List<ProductData> getProductPageData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\productPageData.json",
                new TypeReference<>() {
                });
    }

    public List<CheckoutData> getCheckoutPageData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\checkoutPageData.json",
                new TypeReference<>() {
                });
    }

    public List<CartData> getCartPageData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\cartPageData.json",
                new TypeReference<>() {
                });
    }

    public List<HomeData> getHomePageData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\homePageData.json",
                new TypeReference<>() {
                });

    }

    public List<OrderConfirmationData> getOrderConfirmationData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\orderConfirmationPageData.json",
                new TypeReference<>() {
                });

    }

    public List<URLsData> getURLsData(){
        JsonReader jsonReader = new JsonReader();
        return jsonReader.readData(
                ".\\src\\main\\resources\\jsonData\\urlsData.json",
                new TypeReference<>() {
                });
    }
}
