package client.utils;

import client.objects.Config;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;

public class ConfigUtils {
    /**
     * Reads the config data structure from the user.conf file
     * @return The current config
     * @throws IOException
     */
    public static Config readConfig() {
        Config config;
        ObjectMapper om = new ObjectMapper();
        File configFile = new File("./client/user.conf");
        try {
            String configJson = FileUtils.readFileToString(configFile, StandardCharsets.UTF_8);
            config = om.readValue(configJson, Config.class);
        }
        catch(Exception e){
            config = new Config();
            writeConfig(config);
        }
        return config;
    }

    /**
     * Writes config contents to file before closing the overview control
     * @param config The config to be written
     */
    public static void writeConfig(Config config){
        ObjectMapper om = new ObjectMapper();
        File configFile = new File("./client/user.conf");
        configFile.delete();
        try {
            String configAsJson = om.writeValueAsString(config);
            FileUtils.write(configFile, configAsJson, StandardCharsets.UTF_8);
        }
        catch(JsonProcessingException e){
            throw new ClassCastException("Error translating config to json, this is really bad");
        }
        catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
