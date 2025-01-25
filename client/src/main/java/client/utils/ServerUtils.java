/*
 * Copyright 2021 Delft University of Technology
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package client.utils;

import static jakarta.ws.rs.core.MediaType.APPLICATION_JSON;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ConnectException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import commons.Status;
import jakarta.ws.rs.HttpMethod;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.core.UriBuilderException;
import org.glassfish.jersey.client.ClientConfig;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;
import org.glassfish.jersey.client.ClientProperties;

public class ServerUtils {

    private static final String SERVER = "http://localhost:8080/";

    public void getNotesHardWay() throws IOException, URISyntaxException {
        var url = new URI("http://localhost:8080/api/notes").toURL();
        var is = url.openConnection().getInputStream();
        var br = new BufferedReader(new InputStreamReader(is));
        String line;
        while ((line = br.readLine()) != null) {
            System.out.println(line);
        }
    }

    public List<Note> getNotes() {
        return ClientBuilder.newClient(new ClientConfig()) //
            .target(SERVER).path("api/notes") //
            .request(APPLICATION_JSON) //
            .get(new GenericType<List<Note>>() {
            });
    }

    public Note getNoteByTitle(String title) {
        List<Note> notes = getNotes();
        for (Note note : notes) {
            if (note.getNoteTitle().equals(title)) {
                return note;
            }
        }
        return null;
    }

    public boolean hasNote(String title) {
        List<Note> notes = getNotes();
        for (int i = 0; i < notes.size(); i++) {
            if (notes.get(i).getNoteTitle().equals(title)) {
                return true;
            }
        }
        return false;
    }

    public List<Collection> getCollections() {
        return ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path("api/collections")
            .request(APPLICATION_JSON)
            .get(new GenericType<List<Collection>>() {
            });
    }

    public void addCollection(Collection collection) {
        ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path("api/collections/add")
            .request(APPLICATION_JSON)
            .post(Entity.entity(collection, APPLICATION_JSON), Collection.class);
    }

    /**
     * Updates the name of the collection
     * @param collection Collection to be updated
     * @param newName The new name of the collection
     * @return Updated collection
     */
    public Collection updateCollection(Collection collection, String newName){
        return ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path("api/collections/update/" + collection.getName() + "/" + newName)
                .request(APPLICATION_JSON)
                .post(null, Collection.class);
    }

    public void deleteCollection(Collection deletedCollection, Collection transferCollection) {
        ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path("api/collections/" + deletedCollection.getName() + "/" + transferCollection.getName())
                .request(APPLICATION_JSON)
                .delete(Collection.class);
    }

    /**
     * Fetches the status of the collection name from the server
     * @param collectionName The collection name to be checked
     * @param forCreation Whether a collection is intended to be created server-side
     * @return The status of a collection with given name
     */
    public Status checkCollectionStatus(String collectionName, boolean forCreation){
        return ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path("api/collections/status/" + collectionName)
                .queryParam("new", forCreation)
                .request(APPLICATION_JSON)
                .get(Status.class);
    }

    /**
     * this method reccives a note and post it to the server
     *
     * @param note the note to save
     * @return the note being saved
     */
    public Note addNote(Note note) {
        return ClientBuilder.newClient(new ClientConfig()) //
            .target(SERVER).path("api/notes/add/" + note.getCollection().getName()) //
            .request(APPLICATION_JSON) //
            .post(Entity.entity(note, APPLICATION_JSON), Note.class);
    }

    /**
     * this method index and delete coresponding note
     *
     * @param idx index of the note to delete
     * @return the note being saved
     */
    public Note deletNoteByIdx(long idx) {
        return ClientBuilder.newClient(new ClientConfig()) //
            .target(SERVER).path("api/notes/" + idx) //
            .request(APPLICATION_JSON) //
            .delete(Note.class);
        //credit to the goat chatGPT,
        // for replacing "api/notes"+idx with "api/notes/"+idx
    }

    /**
     * Adds a file to the DB.
     *
     * @param file The file to add
     */
    public void addEmbeddedFile(EmbedFile file) {
        ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path("api/files/add")
            .request(APPLICATION_JSON)
            .post(Entity.entity(file, APPLICATION_JSON), EmbedFile.class);
    }

    /**
     * Renames a file with specified ID.
     *
     * @param fileId  file ID
     * @param newName new filename
     * @return file with new name
     */
    public EmbedFile renameFile(Long fileId, String newName) {
        return ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path("api/files/" + fileId + "/rename/" + newName)
            .request(APPLICATION_JSON)
            .post(null, EmbedFile.class);
    }

    /**
     * Deletes file with specified ID.
     *
     * @param fileID file ID
     */
    public void deleteEmbeddedFile(Long fileID) {
        ClientBuilder.newClient(new ClientConfig()) //
            .target(SERVER).path("api/files/delete/" + fileID) //
            .request(APPLICATION_JSON) //
            .delete(EmbedFile.class);
    }

    //    /collections/{collectionName}/notes/{noteTitle}/files/{filename:.
    public EmbedFile getFile(String collectionName, String noteTitle, String fileName) {

        return ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path(
                "api/files/collections/" + collectionName + "/notes/" + noteTitle + "/files/" +
                    fileName)
            .request(APPLICATION_JSON)
            .get(EmbedFile.class);
    }

    public List<EmbedFile> getNoteFiles(String collectionName, String noteTitle) {

        return ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path(
                        "api/files/collections/" + collectionName + "/notes/" + noteTitle + "/files")
                .request(APPLICATION_JSON)
                .get(new GenericType<List<EmbedFile>>() {
                });
    }

    public boolean isServerAvailable() {
        try {
            ClientBuilder.newClient(new ClientConfig()) //
                .target(SERVER) //
                .request(APPLICATION_JSON) //
                .get();
        } catch (ProcessingException e) {
            if (e.getCause() instanceof ConnectException) {
                return false;
            }
        }
        return true;
    }

    public boolean isServerAvailable(String server) throws UriBuilderException {
        try {
            ClientBuilder.newClient(new ClientConfig()) //
                    .target(server) //
                    .request(APPLICATION_JSON) //
                    .get();
        }
        catch (ProcessingException e) {
            if (e.getCause() instanceof ConnectException) {
                return false;
            }
        }
        return true;
    }
}