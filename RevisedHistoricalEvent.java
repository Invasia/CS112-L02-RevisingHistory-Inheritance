/**
 * RevisedHistoricalEvent.java - Model class representing a revised telling of a historical event. Inherits the original description and date from HistoricalEvent, and adds a revised description plus an academic/source citation.
 * 
 * Class invariant:
 * - revisedDescription is never null (sanitized to "")
 * - citation is never null (sanitized to "")
 * 
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
 * UML CLASS DIAGRAM:
 * 
 * -------------------------------------------------------
 * RevisedHistoricalEvent
 * -------------------------------------------------------
 * - revisedDescription : String
 * - citation : String
 * -------------------------------------------------------
 * + RevisedHistoricalEvent()
 * + RevisedHistoricalEvent(description : String, eventDay : Date, revisedDescription : String, citation : String)
 * + RevisedHistoricalEvent(original : RevisedHistoricalEvent)
 * + setRevisedDescription() : boolean
 * + setCitation() : boolean
 * + setAll(revisedDescription : String, citation : String) : boolean
 * + getRevisedDescription() : String
 * + getCitation() : String
 * + toString() : String
 * + equals(other : Object) : boolean
 * + teach() : void
 * -------------------------------------------------------
 */

public class RevisedHistoricalEvent extends HistoricalEvent {
     /********** CONSTANTS *********/
     public static final String DEFAULT_REVISED_DESCRIPTION = "";
     public static final String DEFAULT_CITATION = "";

     /********** INSTANCE VARIABLES **********/
     private String revisedDescription;
     private String citation;

     /********** CONSTRUCTORS **********/
     
     /**
      * Default constructor sets RevisedHistoricalEvent object to default values
      */
     public RevisedHistoricalEvent() {
          super(); //Calls HistoricalEvent()'s constructor, not Object
                   //This means we cannot do ``this(DEFAULT_REVISED_DESCRIPTION, DEFAULT_CITATION);``
          this.revisedDescription = DEFAULT_REVISED_DESCRIPTION;
          this.citation = DEFAULT_CITATION;
     }

     /**
      * Full constructor for RevisedHistoricalEvent. Initializes both the inherited instance variables (from HistoricalEvent) and the new instance variables.
      * 
      * @param description        description of the historical event
      * @param eventDay           Date object representing the date of the historical event
      * @param revisedDescription revised description of the historical event
      * @param citation           the academic/source citation
      */
     public RevisedHistoricalEvent(String description, Date eventDay, String revisedDescription, String citation) {
          super(description, eventDay); //Calls HistoricalEvent(description, eventDay)'s constructor
          this.setRevisedDescription(revisedDescription);
          this.setCitation(citation);
     }

     /**
      * Copy constructor creates a new RevisedHistoricalEvent object as a copy of the provided original object
      * 
      * @param original RevisedHistoricalEvent object to be copied
      */
     public RevisedHistoricalEvent(RevisedHistoricalEvent original) {
          super(original);
          if (original == null) {
               System.out.println("ERROR: null RevisedHistoricalEvent object given to copy constructor.");
               System.out.println("Exiting program...");
               System.exit(0);
          }
          this.revisedDescription = (original.revisedDescription == null) ? DEFAULT_REVISED_DESCRIPTION : original.revisedDescription;
          this.citation = (original.citation == null) ? DEFAULT_CITATION : original.citation;
     }

     /********** SETTERS / MUTATORS **********/

     /**
      * Sets the revised description for this RevisedHistoricalEvent. If the given revised description is
      * null, the revised description is set to the default description (an empty string).
      * 
      * @param revisedDescription revised description of the historical event
      * @return always true
      */
     public boolean setRevisedDescription(String revisedDescription) {
          this.revisedDescription = (revisedDescription == null) ? DEFAULT_REVISED_DESCRIPTION : revisedDescription; // Conditional operator: condition ? true_statements : false_statement;
          return true;
     }

     /**
      * Sets the citation of the historical event if valid, otherwise leaves object unchanged
      * 
      * @param citation the academic/source citation
      * @return true if citation is valid and instance variable set, false otherwise
      */
     public boolean setCitation(String citation) {
          this.citation = (citation == null) ? DEFAULT_CITATION : citation;
          return true;
     }

     /**
      * Sets all instance variables if valid, otherwise leaves object unchanged
      * 
      * @param revisedDescription revised description of the historical event
      * @param citation           the academic/source citation
      * @return true if all parameters are valid and instance variables set, false otherwise
     */
     public boolean setAll(String revisedDescription, String citation) {
          setRevisedDescription(revisedDescription);
          setCitation(citation);
          return true;
     }

     /********** GETTERS / ACCESSOR METHODS **********/

     /**
      * Access the revised description of the historical event
      * 
      * @return revised description of the historical event
      */
     public String getRevisedDescription() {
          return this.revisedDescription;
     }

     /**
      * Access the citation of the historical event
      * 
      * @return citation of the historical event
      */
     public String getCitation() {
          return this.citation;
     }

     /********** OTHER REQUIRED METHODS **********/

     /**
      * Returns the parent summary (date & original description) and appends the revised description and citation on new lines
      * 
      * @return formatted string containing orignal & revised details
      */
     @Override
     public String toString() {
          return super.toString() //Understanding: Calls and accesses HistoricalEvent's toString() method
                 + "\nRevised: " + revisedDescription 
                 + "\nCitation: " + citation;
     }

     
     /**
      * Checks if this RevisedHistoricalEvent is equal to another object.
      * Two RevisedHistoricalEvent objects are equal if:
      * 1) the base HistoricalEvent fields (description, eventDay) are equal AND
      * 2) the revisedDescription and citation fields are equal      
      * 
      * @param other Object to be compared with this RevisedHistoricalEvent
      * @return true if the two RevisedHistoricalEvent objects are equal, false otherwise
      */
     @Override
     public boolean equals(Object other) {
          if (other == null || !(other instanceof RevisedHistoricalEvent)) {
               return false;

          }
          RevisedHistoricalEvent otherEvent = (RevisedHistoricalEvent) other;

          //First compare base-class instance variables using super.equals()
          if (!super.equals(other)) {
               return false;
          }

          //Then compare the new instance variables
          return this.revisedDescription.equals(otherEvent.revisedDescription)
                    && this.citation.equals(otherEvent.citation);

     }
     
     /********** HELPER METHODS **********/
     public void teach() {
          System.out.println("====================================================");
          System.out.println("REVISED HISTORICAL EVENT EXAMPLE:");
          System.out.println("====================================================");
          System.out.println("The following \"history\" was told for many years:\n");

          System.out.println(super.toString() + "\n");

          System.out.println("By correcting history, not just rewriting it, we are revising it to embark on the process of righting a wrong.\n");
          System.out.println("Here is the revised history:");
          System.out.println(this.revisedDescription + "\n");

          System.out.println("Source: " + this.citation);
     }
}




