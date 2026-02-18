package nationalize;

import java.util.List;

import com.google.gson.annotations.SerializedName;

public class Nationality {

    private long count;
    private String name;

    @SerializedName("country")
    private List<Country> countries;

    @Lombok.data
    public static class Country{
        private String counString
        private float probability
    }


    

}
