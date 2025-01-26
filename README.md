# CSEP Template Project

This repository contains the template for the CSE project. Please extend this README.md with sufficient instructions that will illustrate for your TA and the course staff how they can run your project.

To run the template project from the command line, you either need to have [Maven](https://maven.apache.org/install.html) installed on your local system (`mvn`) or you need to use the Maven wrapper (`mvnw`). You can then execute

	mvn clean install

to package and install the artifacts for the three subprojects. Afterwards, you can run ...

	cd server
	mvn spring-boot:run

to start the server or ...

	cd client
	mvn javafx:run

to run the client. Please note that the server needs to be running, before you can start the client.

Once this is working, you can try importing the project into your favorite IDE.

---

### Collections
**Mandatory features:** 
Everything implemented. The application only supports localhost server, so creating/checking the status of collections on different servers is not possible

**Extra features:** 
There are extra possible status messages available, such as "Duplicate exits" (When trying to create a new collection) or "Collection will be updated" (When changing the server-side name of an already existing collection). 
Various safeguards and alerts implemented when deleting a collection

**Comments:** 
It may be unintuitive, so to change the collection a note is in, you need to select the note, click "Edit collections" in the dropdown menu, select collection you want the note to be in, and click "Save"