package configuration;

import java.util.ResourceBundle;

/**
 * Created by rajeshpatil on 09/02/17.
 */
public class GeneralConfig {
    private static ResourceBundle resourceBundle = ResourceBundle.getBundle("config");
    public static String getParam(String key){
        return resourceBundle.getString(key);
    }
}
