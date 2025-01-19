| Key          | Value                                                                                    |
| ------------ | ---------------------------------------------------------------------------------------- |
| Date :       | 15/01/2025                                                                               |
| Time :       | 15:45 - 16:30                                                                            |
| Location :   | DW PC1 Cubicle 11                                                                        |
| Chair        | Mike                                                                                     |
| Minute Taker | Edward                                                                                  |
| Attendees :  | Alessia Diks, Anna Savchyna, Edward Tskhay, Mike Fedder, Nir Menachemi                |

Agenda Items :

- Opening by chair (1 min)
  * Meeting starts: no small talk :( 

- Check - in : How is everyone doing? (1 min)
  * All fine,
- Approval of the agenda - Does anyone have any additions? (1 min)
  * Preliminary question from Edward, will be covered later. 
- Announcements by the TA (5 min)
  * This week no announcements from TA.
- Presentation of the current app to TA (5 min)
  * TA was shown revamped tag features that were missing
  * Collection editing was implemented. TA states it requires more intuitive control, such as an ADD and DELETE button, and potential listView to see all available collections and edit them. WIP. 
  * TA was shown how markdown links now will not be generated when text does not match any notes.
  * Persistent language selection with config data was demonstrated, also flag icons were added. TA mentions potential improvement by adding automatic language config on boot based on computer language.


- Talking Points :
- < Agenda - item 1: discuss feedback received on Implemented Features & Accessibility> (15 min)
  * TA pulled on 13.01.2025 
  * Some confusion in grading with regards with how collections were implemented, namely because  
  * Explanation of how to achieve an excellent (4pt) from the criteria. It seems fixing all criteria is not enough, extension to feature is required? Or very smooth implementationis required for feature, virtually no bugs or hiccups. 
  * Additionally, extension of feature such as default langauge selection from computer default, as opposed to simply defaulting to english. 
  * TA mentions his grading was strict, for good reason.
  * TA mentions bugs noticed when working with multiple clients. Namely, the application works perfectly when 2 clients are open. Most things worked, however, clicking things in the wrong order would result in errors. 
    * Note titles are sometimes duplicate: One client changed title, other client changed title.
    * How does this affect grading? For the basic features, if it works consistently enough, its fine. 


  * Question with accessibility is raised: Multi-modal accessibility. Member demonstrates revamped UI to TA, TA believes that besides the green colour theme, revamped UI is in good direction and satisfies criteria. 

- < Agenda - item 2: discuss what tasks have been completed/worked on during the last sprint> (5 min)
  * Nir worked signficantly on bugfixing and revamping collections feature with Mike. Namely with interconnected content feature. Still has some issues to work out but significant progress was made. 
  * Edward also worked on polish and bugfixing, namely the lack of an undo functionality due to noteList listener overwriting textfields, preventing undo. Now undo actions are only deleted when note is changed. 
  * Anya failed the sprint. 
  * Alessia worked on improving and finishing off backend for embedded files features. This has progress well and requires final touches, namely, implementation for renaming files. Frontend developing begins soon. 
  * Mike worked on collections with Nir, has been further developing it so that it implements all of the criterias as mentioned. 

- < Agenda - item 3: discuss who takes on what for this week's sprint> (5 min)
  * Anya will continue work on GUI interface.
  * Alessia will implement file deletion from server, will implement undo actions for file uploads. And begin working on frontend connection.
  * Edward will implement handling for when no selection of note is made, or when a collection is empty. Also will contirbute to bugfixing (such as bug mentioned by TA), further polishing.
  * Mike, will work on collections, mainly, wiring it to new UI, making the server tell you if collection is available, alongside any other feature that needs to be made for the criteria to be appeased. 

- Question round : Does anyone have anything to add before the meeting closes? (5 min)
  - What are our total line contributions since last week?
    * Mike: 207 lines of code, 73 client, 106 server, 28 commons. 
    * Edward: 256 lines of code, 256 client.
    * Anya: 0 lines of code. 
    * Alessia: 516 lines of code, 451 server, 65 commons.
    * Nir: 222 lines of code, 210 client, 12 commons. 

  - How are lines counted exactly?
    * Black magic :D, TA does not know. 
  - When specifically does the code freeze happen in week 9? (Friday/Sunday)
    * 24th of Jan, (EDIT: 26th of Jan due to brightspace announcement)
- Summarize action points : Who, what, when? (1 min)
  * Final stages of project.
  * Everyone knows what theyre doing
  * Last week dedicated to UI revamp and bug fixing.
  * Preferably bulk of work finished before Sunday. 

- Planned meeting duration != actual duration? (1 min)
  * Meeting length within estimation. 
- Closure (1 min)
  * Good work. 
