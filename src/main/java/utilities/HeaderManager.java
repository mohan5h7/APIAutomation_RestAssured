package utilities;

import java.util.HashMap;
import java.util.Map;

import core.ConfigManager;

public class HeaderManager {

    private HeaderManager() {

    }

    public static Map<String, String> getHeaders(String headerNames) {

        Map<String, String> headers = new HashMap<>();

        if (headerNames == null || headerNames.isEmpty()) 
        {
            return headers;
        }

        for (String key : headerNames.split(",")) {

            headers.put(key, ConfigManager.getProperty(key));

        }

        return headers;
    }

}