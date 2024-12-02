package client.scenes;

import client.MyFXML;
import client.MyModule;
import com.google.inject.Injector;
import commons.Note;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.Arrays;
import static com.google.inject.Guice.createInjector;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class OverviewCtrlTest {

    private static final Injector INJECTOR = createInjector(new MyModule());
    private static final MyFXML FXML = new MyFXML(INJECTOR);

    @Nested
    class testSearchChoiceBox{

        Note nApple = new Note("Apples", "I love apples");
        Note nOrange = new Note("Oranges", "I love oranges");
        Note nOrangeAlt = new Note("Oranges and more", "nah never mind");
        Note nApplesAndOranges = new Note("Apples and Oranges", "I love oranges and apples");
        ArrayList<Note> allNotes = new ArrayList<>(Arrays.asList(nApple, nOrange, nApplesAndOranges));

        @DisplayName("Filter by content and title: filter by apple")
        @Test
        public void checkTitleAndContentApple() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "apple";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nApple, nApplesAndOranges));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(allNotes, keyWord, "Search titles & content"));

            assertEquals(notesExpected, filteredNotes);

        }

        @DisplayName("Filter by content and title: filter by apple")
        @Test
        public void checkCaseSenstive() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "aPPlE";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nApple, nApplesAndOranges));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(allNotes, keyWord, "Search titles & content"));

            assertEquals(notesExpected, filteredNotes);

        }

        @DisplayName("Filter by content and title: filter by orange")
        @Test
        public void checkTitleAndContentOrange() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "orange";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nOrange, nApplesAndOranges));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(allNotes, keyWord, "Search titles & content"));

            assertEquals(notesExpected, filteredNotes);

        }

        @DisplayName("Filter by content and title: filter by both")
        @Test
        public void checkTitleAndContentBoth() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "a";

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(allNotes, keyWord, "Search titles & content"));

            assertEquals(allNotes, filteredNotes);
        }

        @DisplayName("Filter by content and title: filter everything")
        @Test
        public void checkTitleAndContentEmpty() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "Wow this is a completely unrecognizable sentence.";

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(allNotes, keyWord, "Search titles & content"));

            assertEquals(new ArrayList<>(), filteredNotes);
        }

        @DisplayName("Filter by content only: filter by apple")
        @Test
        public void checkContentOnlyApples() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "I love apples";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nApple));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(notesExpected, keyWord, "Search contents only"));

            assertEquals(notesExpected, filteredNotes);

        }

        @DisplayName("Filter by content only: filter by Apples and Oranges")
        @Test
        public void checkContentOnlyApplesAndOranges() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "oranges and apples";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nApplesAndOranges));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(notesExpected, keyWord, "Search contents only"));

            assertEquals(notesExpected, filteredNotes);
        }

        @DisplayName("Filter by content only: filter by nah")
        @Test
        public void checkContentOnlyNah() {
            OverviewCtrl overviewCtrl = INJECTOR.getInstance(OverviewCtrl.class);
            String keyWord = "nah";
            ArrayList<Note> notesExpected = new ArrayList<>(Arrays.asList(nOrangeAlt));

            ArrayList<Note> filteredNotes = new ArrayList<>(overviewCtrl
                    .searchNotes(notesExpected, keyWord, "Search contents only"));

            assertEquals(notesExpected, filteredNotes);
        }


    }


}
