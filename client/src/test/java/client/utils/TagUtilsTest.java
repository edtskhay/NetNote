package client.utils;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class TagUtilsTest {

    private final TagUtils tagUtils = new TagUtils();

    @Test
    void tagsToList() {
        ArrayList<String> expected = new ArrayList<>();
        expected.add("a");
        expected.add("b");
        expected.add("c");
        assertEquals(expected, tagUtils.tagsToList("#a#b#c"));
    }

    @Test
    void listToTags() {
        ArrayList<String> list = new ArrayList<>();
        list.add("a");
        list.add("b");
        list.add("c");
        String expected = "#a#b#c#";
        assertEquals(expected,tagUtils.listToTags(list));
    }

    @Test
    void noInfoLoss(){
        //create random string and make sure the 2 functions cancel each other out on it
        for (int i=0; i<100; i++){
            String tags="#";
            for (int j=0; j<20; j++){
                if (Math.random()<0.3){
                    tags+="#";
                }
                tags+=(char)((Math.random()*26)+65);
            }
            assertEquals(tags+"#",tagUtils.listToTags(tagUtils.tagsToList(tags)));
        }
    }

    @Test
    public void testGetTagsFromTest(){
        String text = "asdasd # title \n #a #b dsafd #c \n dsfdsffds #d ";
        ArrayList<String> expected = new ArrayList<String>();
        expected.add("a");
        expected.add("b");
        expected.add("c");
        expected.add("d");
        assertEquals(expected,tagUtils.findTags(text));
    }
}