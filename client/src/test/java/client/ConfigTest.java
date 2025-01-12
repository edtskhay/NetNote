package client;

import client.scenes.OverviewCtrl;
import client.utils.ConfigUtils;
import org.h2.store.fs.FileUtils;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ConfigTest {
    Config config;

//    @BeforeEach
//    public void setExample() {
//        config = Config.create();
//        config.addCollection(new ClientCollection(
//                "Collection 1", "www.url/", "col1", false));
//        config.addCollection(new ClientCollection(
//                "Collection 2", "www.url/", "col2", true));
//        config.addCollection(new ClientCollection(
//                "Collection 3", "www.url/silly/", "col3", false));
//    }
//
//    @AfterAll
//    public static void wrapUp() {
//        FileUtils.delete("./client/user.conf");
//    }
//
//    @Test
//    public void writeTest() {
//        ConfigUtils.writeConfig(this.config);
//        Config resultingConfig = ConfigUtils.readConfig();
//        assertEquals(config, resultingConfig);
//    }
//
//    @Test
//    public void invalidDefaultTest() {
//        List<ClientCollection> collections = config.getCollections();
//        collections = collections.stream().map(x -> x.partialCopy(false)).toList();
//        Config wrongConfig = Config.create();
//        wrongConfig.setCollections(collections);
//        ConfigUtils.writeConfig(wrongConfig);
//        wrongConfig.setDefaultCollectionByURL("www.url/col1");
//
//        Config resultingConfig = ConfigUtils.readConfig();
//        assertEquals(new ClientCollection(
//                "Collection 1", "www.url/", "col1", true), resultingConfig.returnDefaultCollection());
//    }
//
//    @Test
//    public void deleteTest() {
//        config.deleteCollectionByURL("www.url/col1");
//        Config properConfig = Config.create();
//        properConfig.addCollection(new ClientCollection(
//                "Collection 2", "www.url/", "col2", true));
//        properConfig.addCollection(new ClientCollection(
//                "Collection 3", "www.url/silly/", "col3", false));
//
//        assertEquals(properConfig, config);
//    }
//
//    @Test
//    public void defaultSetTest() {
//        config.setDefaultCollectionByURL("www.url/col1");
//        assertEquals(new ClientCollection(
//                "Collection 1", "www.url/", "col1", true), config.returnDefaultCollection());
//    }
}
