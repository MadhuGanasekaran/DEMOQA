package data;

import org.testng.annotations.DataProvider;

public class UsersDataProvider {

    @DataProvider(name = "genderData")
    public Object[][] getGenderData() {
        return new Object[][] {
                {"Male"},
                {"Female"},
                {"Other"}
        };
    }
}
