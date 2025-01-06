package client.utils;

import client.Config;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DatabindException;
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
        ObjectMapper OM = new ObjectMapper();
        File configFile = new File("./client/user.conf");
        if(FileUtils.isRegularFile(configFile)){
            try {
                String configJson = FileUtils.readFileToString(configFile, StandardCharsets.UTF_8);
                if (!configJson.isEmpty()) {
                    config = OM.readValue(configJson, Config.class);
                    // This is more of a proof of concept, // TODO actual interaction with collections when the rest of the interface is ready
                    if (!config.properDefault()) {
                        config.extremeDefaultMeasure();
                        System.out.println("Default collection delegated improperly; " +
                                "forced first collection as default");
                    }
                }
                else config = Config.create();
            }
            catch(DatabindException e){
                throw new ClassCastException("The contents of the config file do not match " +
                        "with the data structure, this is really bad");
            }
            catch(IOException e){
                System.out.println("Error: " + e.getMessage() +
                        ". Proceeding with undefined config");
                config = Config.create();
            }
        }
        else{
            try {
                FileUtils.touch(configFile);
            }
            catch(IOException e) {
                throw new UncheckedIOException(e);
            }
            config = Config.create();
        }

        return config;
    }

    /**
     * Writes config contents to file before closing the overview control
     * @param config The config to be written
     */
    public static void writeConfig(Config config){
        ObjectMapper OM = new ObjectMapper();
        File configFile = new File("./client/user.conf");
        try {
            String configAsJson = OM.writeValueAsString(config);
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
