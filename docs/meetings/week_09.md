| Key           | Value                                                                                    |
| ------------- | ---------------------------------------------------------------------------------------- |
| Date:         | 22/01/2025                                                                               |
| Time:         | 15:45 - 16:30                                                                            |
| Location:     | DW PC1 Cubicle 11                                                                        |
| Chair:        | Nir                                                                                  |
| Minute Taker: | Alessia                                                                                     |
| Attendees:    | Alessia Diks, Anna Savchyna, Edward Tskhay, Mike Fedder, Nir Menachemi |

Agenda Items:

- Opening by chair (1 min)
- does anyone have any points not in the agenda? (1 min)
    - Nothing was added.
- Announcements by the TA (5 min)
    - Some reminders:
        - This is the last week of the project.
        - Final deadline (code freeze) is this Sunday at midnight
        - Last assignment: final Buddycheck (summative). Deadline is next Friday at midnight, and is repairable.
            - Try your best to follow the feedback you received from the formative Buddycheck
            - Most importantly, make sure to use the AID model (can be used explicitly in your feedback: for example, writing "Action: [...], Impact: [...], Desire: [...]")
        - No meeting feedback for this week (since it's the last week)

- Presentation of the current app to TA (5 min)
    - We showed some collections features, embedding files in Markdown, language swapping, and links (red text if invalid).

- Talking Points:
- < Agenda - item 1: discuss what points are we missing from the project (5 min)
    - Agreed not to implement Websockets
        - Even though we got 1 point for it in formative, the final grade might be different since websockets are mentioned as a non-functional requirement for that extension.
    - Still missing some features for Collections extension:
        - Removing collections
        - Showing server status
    - Other features we fixed/added:
        - Embedded:
            - added metadata (can be enough for excellent if we maybe also implement showing this metadata in the UI)
        - Language Switch:
            - added 2 more languages
            - fixed combobox bug when selecting the same language
        - Interconnected content:
            - invalid links now show up as red
                - Suggestion made by the TA to get an Excellent: when clicking on an invalid link, create the note.
        - Collections:
            - adding and editing collections
            - setting a default collection
            - moving a note to another collection (a bit finicky but works.)

- < Agenda - item 2: discuss wich of these points we belive we can do (5 min)
    - We will try to implement the suggestion for links (Nir will tackle this), and try to finish Collections (Mike).

- < Agenda - item 3: discuss who will do what from what remains of the project(10 min)
    - Refactoring code (client, server, commons):
        - Q: Is it important to our grade?
            - It might affect some rubrics, could affect the pipelines rubric (only if they are failing due to Checkstyle)
            - We found out during this discussion that our 10+ Checkstyle rules are warnings, not errors (which is why we have so many warnings and pipeline still succeeds)
            - We discussed that we'll convert the rules we have violated the least into errors (ex. not javadoc). We could also add rules we have not violated at all as errors to pass the 10 rules requirement.
        - We agreed to have no new code/features after Friday (so there's time for us to refactor).
        - Who will refactor what:
            - Client: Alessia
            - Commons: Nir
            - Server: Edward
            
- qustions/points raised during the meeting (12 min)
    - Should we write what extensions we did in the readme?
        - Yes. Add any explanations for any features that aren't obvious.
    - Is the green-colored new UI enough to meet the high-contrast requirement for Accessibility?
        - Yes.
    - Do tests count for total lines? 
        - Yes.
    - What are our lines count from last week?

      | Name | Client | Server | Commons | Comment |
      | ---- | ------ | ------ | ------- | ------- |
      | Alessia | 174 | 117 | 0 | - |
      | Anna | 756 | 48 | 0 | - |
      | Edward | 207 | 0 | 0 | - |
      | Nir | 349 | 2 | 0 | - |
      | Mike | 222 | 0 | 3 | - |

    - How are we doing overall with all rubrics?
        - Overall our group is doing great. If not Excellent, then at least Good for most rubrics (if we followed the formative feedback we got from TA).
- Closure (1 min)
