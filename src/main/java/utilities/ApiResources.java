package utilities;

import java.util.HashMap;
import java.util.Map;

public class ApiResources {

    //It doesn't allow object Creation
    private ApiResources() {

    }

   //Store all End points
    private static final Map<String, String> endpoints = new HashMap<>();

    static {

    	
        endpoints.put("Auth", "/auth");
        endpoints.put("Booking", "/booking");
        endpoints.put("BookingById", "/booking/{bookingId}");
        

    }

    
    public static String getEndpoint(String key) {

        return endpoints.get(key);

    }

}