package client.objects;

import client.utils.ConfigUtils;
import commons.Collection;
import org.h2.store.fs.FileUtils;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class ConfigTest {

    private final ConfigUtils configUtils = new ConfigUtils();
    private Config config;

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
        configUtils.writeConfig(this.config);
        Config resultingConfig = configUtils.readConfig();
        assertEquals(config, resultingConfig);
    }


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

    @Test
    public void clientNameMapIntegrityTest(){
        Map<String, String> clientNameMap = config.getClientNameMap();
        Map<String, String> expected = new HashMap<>();
        expected.put("collection-1", "Collection 1");
        expected.put("collection-2", "Collection 2");
        expected.put("collection-3", "Collection 3");
        assertEquals(expected, clientNameMap);
    }

    @Test
    public void collectionClientNameTest(){
        Collection newCollection = new Collection("new-collection");
        config.setCollectionClientName(newCollection, "New Collection");
        assertEquals("New Collection", config.getCollectionClientName(newCollection));
    }

}
