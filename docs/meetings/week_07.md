| Key          | Value                                                                                    |
| ------------ | ---------------------------------------------------------------------------------------- |
| Date :       | 08/01/2025                                                                               |
| Time :       | 15:45 - 16:30                                                                            |
| Location :   | DW PC1 Cubicle 11                                                                        |
| Chair        | Anna                                                                                     |
| Minute Taker | Alessia                                                                                  |
| Attendees :  | Alessia Diks, Anna Savchyna, Edward Tskhay, Mike Fedder, Yaraslau Seriaha                |

Agenda Items :

- Opening by chair (1 min)
  - Started 3 minutes late due to GitLab being slow.

- Check - in : How is everyone doing? (1 min)
  - Overall, doing so-so since one of our members may fail the course, and the pipeline fails during the break hindered our workflow.

- Approval of the agenda - Does anyone have any additions? (1 min)
  - No additions were made.

- Announcements by the TA (5 min)
  - Technology feedback was uploaded.
  - Implemented features & Usability/Accessibility feedback to be uploaded soon (deadline is 10th January).

- Presentation of the current app to TA (5 min)
  - Features we presented:
    - Tags in notes & links to other notes.
    - Embedded files (only started just recently, so still need to work on frontend).
    - Language swapping (swapping is implemented, no config/icons yet).
    - Keyboard shortcuts (required ones mostly completed, only collection shortcuts left).
  - Quick question asking if we need to worry about security; TA said there's no need.

- Talking Points :
- < Agenda - item 1: discuss what was done during the holidays> (10 min)
  - Mike: no contributions listed on git, started working on fixing bugs with collections.
  - Alessia: completed most keyboard shortcuts, and added .css file for WebView (to fulfill the last basic requirement we needed).
  - Anna: started working on embedded files, currently stores files locally and implemented them server-side.
  - Yaraslau: refactored the config, worked on implementing adding/removing collections.
  - Edward: tried to implement websockets but turned out to be difficult, thus working on language swapping feature instead.
    - Related question brought up: are flags (icons) required in the UI?
      - Yes.
    - Another question: Should the language options (in the drop-down) be in their own language? (ex. [English, Nederlands] instead of [English, Dutch])
      - Not too important and isn't specified in the backlog, but is a good consideration for improving accessibility.
  - Nir (not present in meeting, so notes are based off what he said during our Monday meeting): worked on tags and links with notes; mainly completed, just waiting on collections to be implemented.

- < Agenda - item 2: follow-up on our Monday meeting> (5 min)

  - Since Mike was absent, asked him about the UI resizability feature and whether it was complete. Turns out it was complete (before the break), but since then the UI has been updated multiple times, thus clashing with his version.
    - Discussed on Monday how we should approach making any changes to UI.
    - During this meeting we formally decided to put UI design on hold for now until all necessary elements for features are added/implemented. Though we should make sure to leave enough time to work on UI near the end.

- < Agenda - item 3: discuss who takes on what for the next sprint> (10 min)
  - Nir: help with completing the collections extension.
  - Anna: continue working on embedded files (frontend & DB).
  - Edward: restructure logic to store a local version of DB, maybe to work towards websockets but don't count on it.
  - Alessia: help Anna with embedded files & work on feedback messages after Edward is done with his task.
  - Yaraslau & Mike: collections.

- Summarize action points : Who, what, when? (2 min)
  - See list in agenda item 3.

- Planned meeting duration != actual duration? (2 min)
  - Did not run out of time for any points, meeting was able to end a couple minutes early.

- Question round : Does anyone have anything to add before the meeting closes? (2 min)
  - Q: How does the GitLab servers shutdown affect us?
    - Any pipeline-related grading at the end of the project will not take that period into account (ex. failed pipelines not fixed in 24 hrs).
    - Not fully decided how to address anyone that failed the knockout criteria because of not merging/accepting MRs due to failed pipelines, but it may be likely they will be allowed to pass.

  - Q: What are our total line contributions for this period? (week 6 + break)
    | Name | Client | Server | Commons | Comment |
    | ---- | ------ | ------ | ------- | ------- |
    | Alessia | 177 | 0 | 0 | - |
    | Anna | 215 | 233 | 0 | - |
    | Edward | 200* | 0 | 13 | *Not sure if I heard it correctly but it was definitely 200 something |
    | Nir | - | - | - | Undisclosed due to absence
    | Mike | 0 | 0 | 0 | - |
    | Yaraslau | 212 | 0 | 0 | - |
    
    - Adding this to the data from our last meeting:
    
      | Name | Client | Server | Commons | Comment |
      | ---- | ------ | ------ | ------- | ------- |
      | Alessia | 459 | 0 | 0 | - |
      | Anna | 865 | 233 | 0 | - |
      | Edward | 472* | 150 | 13 | *See above; number may be inaccurate |
      | Nir | 352 | 77 | 0 | See above; missing data from week 6 + break
      | Mike | 70 | 0 | 0 | - |
      | Yaraslau | 212 | 34 | 0 | - |
  
  - Q: How are total lines of code contribution graded at the end?
    - Total lines are counted using GitLab contributions (ex. GitLab states that you added 150 lines -> +150 lines to total contributions).
  
  - Q: Does there need to be a character limit for a note?
    - It's up to you, since it's not explicitly mentioned in the backlog. 1000 or 2000 is okay for this course. Of course if you want to make a nice application you can make it bigger.
  
  - Q: Should we be able to move notes between different servers?
    - No need to implement this, it's suggested that servers are isolated, so only implementing moving notes between collections (within 1 server) is enough.
  
  - Q: Should you be able to change a collection's server URL? (Based on image in backlog)
    - It's most likely not a requirement; even though it's included in the UI they provide as example, it's not stated in the bullet points. TA will ask if this is required.
  
  - Q: Do we need error messages for duplicate/empty titles? (Since we solved those problems in a different way)
    - TA will ask if it's required, since we found our own solution to the problem it may not be needed but because it is specified he will check.
  
  - Q: How precise do we need to be with auto-synchronization? (as a basic requirement)
    - As long as notes are saved/synced at one point, then it is sufficient.
  
  - Q: Do we need to add anything to the README file?
    - No.
  
  - Questions about Technology feedback:
    - What do they mean by separating business logic & UI code?
      - In any Ctrl classes, there should only be UI code (so code that directly interacts with the UI; aka javafx). So remaining code (being business logic) should be moved to Utils classes which are then used by the Ctrl classes.

    - What are some examples of where we have business logic mixed with UI code?
      - Config methods should be in a separate class.
      - linkClick method on line 198 - includes logic to find the link (ex. the for-loop), which can be moved to a separate Utils class.
      - Other methods mentioned: tagFilter, searchNotes, save, etc. It's just a matter of refactoring.
      
    - Are automatically injected annotations by frameworks allowed?
      - Yes.

- Closure (1 min)
