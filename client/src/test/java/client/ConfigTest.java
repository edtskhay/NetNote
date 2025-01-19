package client;

import client.scenes.OverviewCtrl;
import client.utils.ConfigUtils;
import commons.Collection;
import org.h2.store.fs.FileUtils;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;

public class ConfigTest {
    Config config;

    @BeforeEach
    public void setExample() {
        config = Config.create();
        config.addCollection(new Collection("collection-1"), "Collection 1");
        config.addCollection(new Collection("collection-2"), "Collection 2");
        config.addCollection(new Collection("collection-3"), "Collection 3");
    }

    @AfterAll
    public static void wrapUp() {
        FileUtils.delete("./client/user.conf");
    }

    @Test
    public void writeTest() {
        ConfigUtils.writeConfig(this.config);
        Config resultingConfig = ConfigUtils.readConfig();
        assertEquals(config, resultingConfig);
    }

//    @Test
//    public void invalidDefaultTest() {
//        List<Collection> collections = config.getCollections();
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

    @Test
    public void deleteByNameTest() {
        config.deleteCollectionByName("collection-1");
        Config properConfig = Config.create();
        properConfig.addCollection(new Collection("collection-2"), "Collection 2");
        properConfig.addCollection(new Collection("collection-3"), "Collection 3");
        assertEquals(properConfig, config);
    }

    @Test
    public void deleteTestFalse(){
        assertThrows(IllegalArgumentException.class, () -> {
            config.deleteCollection(new Collection("Collection 4"));
        });
    }

    @Test
    public void hasCollectionByNameTest(){
        assertTrue(config.hasCollectionByName("collection-1"));
    }

    @Test
    public void hasCollectionTestFalse(){
        assertFalse(config.hasCollection(new Collection("Collection 4")));
    }

    @Test
    public void defaultLocaleTest(){
        assertEquals(new Locale("en", "US"), config.getLanguage());
    }

//    @Test
//    public void defaultSetTest() {
//        config.setDefaultCollectionByURL("www.url/col1");
//        assertEquals(new ClientCollection(
//                "Collection 1", "www.url/", "col1", true), config.returnDefaultCollection());
//    }
}
