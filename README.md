# Description

NetNote is a cutting edge, never before seen, all new note taking app. Using proprietary note taking technology, NetNote allows users to connect to a central server in order to write, delete and alter the contents of Notes.

# How to run the project

To run the  project from the command line, you either need to have Maven installed on your local system (mvn) or you need to use the Maven wrapper (mvnw). You can then execute

    mvn clean install

to package and install the artifacts for the three subprojects. Afterwards, you can run ...

    cd server
    mvn spring-boot:run

to start the server or ...

    cd client
    mvn javafx:run

to run the client. Please note that the server needs to be running, before you can start the client. 

# Configuration File

The client is configured through the file client/source/user.conf and contains the necessary information to properly configure the users language selection which is persistent through client resets, and collections which have been generated to organize notes.

# Backlog Implementation

This section will list the features (both from the basic requirements and extensions) that were implemented, along with any instructions if needed.

## Basic Requirements

All features were implemented. Below are specifications for some features:
- To host my notes on a server, so I can use my notes from multiple clients.
	- Only http://localhost:8080/ is supported.
- To sync every change in my the notes automatically with the server, so I do not need to manually save.
	- We implemented both periodic and debounce autosave: the user's progress is automatically saved every 5 seconds, and will also save when the user stops typing for 1 second.
- To search for keywords, so I can find notes with matching titles or content.
	- There's 3 options for search: search in both titles & content, titles only, or content only.
- To be prevented from using a duplicate note title, so note content is clear.
	- We solved this by automatically appending a number (n) to the note title when a duplicate is detected (like in File Explorer). For example, if there's a note with title 'Notes', and user attempts to make another note with the same title, the title will be converted to 'Notes(1)'. The (n) increases for every duplicate. 
- The local .css file for the WebView is located at 'client/src/main/resources/client/scenes/webview.css'.

## Extensions

### > Multi-Collection
**Mandatory features:** 
Everything implemented. The collection combobox can be found just above the notes list on the left. The application only supports the http://localhost:8080/ server, so creating/checking the status of collections on different servers is not possible.

**Extra features:** 
There are extra possible status messages available, such as "Duplicate exists" (When trying to create a new collection) or "Collection will be updated" (When changing the server-side name of an already existing collection). 
Various safeguards and alerts implemented when deleting a collection.

**Comments:** 
It may be unintuitive, so to change the collection a note is in, you need to select the note, click "Edit Collections" in the dropdown menu (above the ListView for notes), select collection you want the note to be in, and click "Save".

### > Embedded Files

All requirements were implemented. Below are specifications for some requirements:
- In order to download/rename/delete a file, the user must right-click on the respective file, which shows a menu to perform one of these three actions. 
- Embedded files are stored server-side only, and the client only receives/displays the file's filename (a simplified abstraction as stated in the backlog) in the main window.
- When embedding files in a note's content (using Markdown syntax \!\[alt text\](example.png) ), the client will automatically convert this to an HTML \<img> and uses the file's dedicated URL (as specified in the backlog) as source. 
- Extra feature: Extra metadata was added & implemented, which can be seen by right-clicking a file and choosing 'View file info'. This will show the dates the file has last been created, modified, and accessed. 
    - Note: The metadata 'last modified' does not change when renaming the file, since it is about changes to the file content, not the filename (just like in File Explorer).

### > Interconnected content

All requirements were implemented. Below are specifications for some requirements:
- Selectable tags are shown in a ListView in the bottom right corner of the main window (next to the 'Clear tags' button). A tag can be selected to filter by checking its respective CheckBox.
- It is also possible to physically click on a tag in the preview, to toggle the tag filter.
- Links that reference a renamed note are automatically updated to said name.
- Invalid links are marked as red, to indicate an incorrect reference. 
- Filtering with subsequent tags to notes, will make the tag list display only the available tags found within these filtered notes. 
- Extra feature:  An extension was added to invalid note links (which turn red): If a user clicks on an invalid link, it will create a note with the specified title, and will open this new note. This converts the link in the original note into a valid link (which shows up as blue).

### > Live Language Switch

All requirements were implemented. Below are specifications for said requirements
- Language selection is done through the combobox found within the top right corner of the overview window. Any swaps will be indicated by the flag and text found within the collapsed combobox. 
- The application supports 5 languages: English, Dutch, Russian, German, and French (We are not fluent in all languages so there may be some grammar mistakes). 
- Language selection is persistent across client reboots, this is done by storing said selection within the users configuration file.
- Translations are done via JavaFX Internationalization, using property files for each language. 
- These files are implemented as resources into the FXML of our application by calling FXMLLoader.setResources on each swap.
- Extra Feature: The implementation of 3 extra languages (namely Russian, German and French) to our application consitutes as the extension to this feature. 

---

# Usability/Accessibility (HCI) Implementation

Below are some specifications for the different criterias of this rubric.

### > Accessibility

Everything was implemented.

The following are keyboard shortcuts for the main window:
- ESC -> set input focus to the search bar
- Ctrl + N -> create new note
- Ctrl + D -> delete selected note
- Ctrl + R -> refresh notes list
- Ctrl + S -> save current note
- Ctrl + Shift + . (period) -> go to next note in the list
- Ctrl + Shift + , (comma) -> go to the previous note in the list
- Ctrl + Shift + K -> cycle to previous collection
- Ctrl + Shift + L -> cycle to next collection
- Ctrl + Shift + C -> open 'Edit Collections' window

### > Navigation

(Almost) everything was implemented.
- Note for Keyboard Navigation: It is indeed possible to traverse the application without a mouse, but it is really difficult to see which control is focused (we were only able to add a visual indicator for focused buttons, where a dark blue border is added when focused).
- Note for Supporting Undo Actions: only typing supports undo actions, so this criteria isn't fully implemented.

### > User Feedback

Everything was implemented.
- Note for Error Messages: The rubric lists 'Empty titles' and 'Adding a new note with an already existing title' as errors to be handled, which we already handled in our own way (instead of showing an error message, we automatically rename empty titles to 'Untitled', and prevent duplicate titles with a numbering system that was mentioned in Basic Requirements). 