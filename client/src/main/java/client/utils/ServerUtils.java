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

import java.net.ConnectException;
import java.util.List;

import commons.Collection;
import commons.EmbedFile;
import commons.Note;
import commons.Status;

import jakarta.ws.rs.core.UriBuilderException;
import org.glassfish.jersey.client.ClientConfig;

import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.client.ClientBuilder;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.core.GenericType;

public class ServerUtils {

    private static final String SERVER = "http://localhost:8080/";

    /**
     * Returns all notes in server.
     *
     * @return notes
     */
    public List<Note> getNotes() {
        return ClientBuilder.newClient(new ClientConfig()) //
            .target(SERVER).path("api/notes") //
            .request(APPLICATION_JSON) //
            .get(new GenericType<>() {
            });
    }

    /**
     * Returns a note by specified title (if it exists).
     *
     * @param title note title
     * @return note (if exists)
     */
    public Note getNoteByTitle(String title) {
        List<Note> notes = getNotes();
        for (Note note : notes) {
            if (note.getNoteTitle().equals(title)) {
                return note;
            }
        }
        return null;
    }

    /**
     * Checks if server has a note with specified title.
     *
     * @param title note title
     * @return true if exists, false otherwise
     */
    public boolean hasNote(String title) {
        List<Note> notes = getNotes();
        for (Note note : notes) {
            if (note.getNoteTitle().equals(title)) {
                return true;
            }
        }
        return false;
    }

    /**
     * this method receives a note and post it to the server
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
     * this method deletes a note by its corresponding index
     *
     * @param id index of the note to delete
     */
    public void deleteNoteByID(long id) {
        ClientBuilder.newClient(new ClientConfig()) //
                .target(SERVER).path("api/notes/" + id) //
                .request(APPLICATION_JSON) //
                .delete(Note.class);
        //credit to the goat chatGPT,
        // for replacing "api/notes"+idx with "api/notes/"+idx
    }

    /**
     * Returns all collections in server.
     *
     * @return collections
     */
    public List<Collection> getCollections() {
        return ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path("api/collections")
            .request(APPLICATION_JSON)
            .get(new GenericType<>() {
            });
    }

    /**
     * Adds a collection to the server.
     *
     * @param collection collection to be added
     */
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

    /**
     * Deletes the specified collection and moves its notes to a transfer collection.
     *
     * @param deletedCollection collection to delete
     * @param transferCollection collection to transfer notes to
     */
    public void deleteCollection(Collection deletedCollection, Collection transferCollection) {
        ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path("api/collections/" + deletedCollection.getName() + "/" +
                        transferCollection.getName())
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
     */
    public void renameFile(Long fileId, String newName) {
        ClientBuilder.newClient(new ClientConfig())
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

    /**
     * Returns a file with specified collection name, note title and filename.
     *
     * @param collectionName collection name
     * @param noteTitle note title
     * @param fileName filename
     * @return embedded file
     */
    public EmbedFile getFile(String collectionName, String noteTitle, String fileName) {
        return ClientBuilder.newClient(new ClientConfig())
            .target(SERVER).path(
                "api/files/collections/" + collectionName + "/notes/" + noteTitle + "/files/" +
                    fileName)
            .request(APPLICATION_JSON)
            .get(EmbedFile.class);
    }

    /**
     * Returns a file with specified ID.
     *
     * @param id file id
     * @return embedded file
     */
    public EmbedFile getFileByID(Long id) {
        return ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path(
                        "api/files/" +
                                id)
                .request(APPLICATION_JSON)
                .get(EmbedFile.class);
    }

    /**
     * Returns the embedded files of a specified note.
     *
     * @param collectionName collection name
     * @param noteTitle note title
     * @return specified note's embedded files
     */
    public List<EmbedFile> getNoteFiles(String collectionName, String noteTitle) {
        return ClientBuilder.newClient(new ClientConfig())
                .target(SERVER).path(
                        "api/files/collections/" + collectionName + "/notes/" + noteTitle + "/files")
                .request(APPLICATION_JSON)
                .get(new GenericType<>() {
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