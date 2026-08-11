package core;

import java.util.HashMap;
import java.util.Map;

public class ApiContext {

    private static ThreadLocal<Map<String, Object>> context = new ThreadLocal<>();

    public static void set(String key, Object value) 
    {

        if (context.get() == null) {

            context.set(new HashMap<>());
        }

        context.get().put(key, value);
    }

    public static <T> T get(String key) 
    {

        if (context.get() == null) {

            context.set(new HashMap<>());
        }

        return (T) context.get().get(key);
    }

    public static void clear() {

        context.remove();
    }
}