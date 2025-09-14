/**
 * HistoricalEvent.java - Model class representing a historical event with a short description and the date it occurred (composition with Date)
 * 
 * Class invariant:
 * - description is never null (but can be empty String).
 * - eventDay is always stored as a valid Date object; setters/getters use deep copies to ensure protect encaspulation.
 * 
 * @author Janelle Yambao <janelleyambao@gmail.com>
 * @version 1.0
 */

/**
 * UML CLASS DIAGRAM:
 * 
 * -------------------------------------------------------
 * HistoricalEvent
 * -------------------------------------------------------
 * - description : String
 * - eventDay : Date
 * -------------------------------------------------------
 * + HistoricalEvent()
 * + HistoricalEvent(description : String, eventDay : Date)
 * + HistoricalEvent(original : HistoricalEvent)
 * + setDescription() : boolean
 * + setEventDay() : boolean
 * + setAll(description : String, eventDay : Date) : boolean
 * + getDescription() : String
 * + getEventDay() : Date
 * + toString() : String
 * + equals(other : HistoricalEvent) : boolean
 * -------------------------------------------------------
 */

public class HistoricalEvent {
     /********** CONSTANTS *********/
     public static final String DEFAULT_DESCRIPTION = "";

     /********** INSTANCE VARIABLES **********/
     private String description;
     private Date eventDay;

     /********** CONSTRUCTORS **********/
     
     /**
      * Default constructor sets HistoricalEvent object to default values
      */
     public HistoricalEvent() {
          this(DEFAULT_DESCRIPTION, new Date());
     }

     /**
      * Full constructor sets HistoricalEvent object to parameter values if valid, otherwise outputs error message and exits program
      * 
      * @param description short text for the historical event
      * @param eventDay    date of the historical event
      */
     public HistoricalEvent(String description, Date eventDay) {
          super(); //Remember this calls Object's constructor
          if (!this.setAll(description, eventDay)) {
               System.out.println("Exiting program...");
               System.exit(0);
          }
     }

     /**
      * Copy constructor creates a new HistoricalEvent object as a copy of the provided original object
      * 
      * @param original HistoricalEvent object to be copied
      */
     public HistoricalEvent(HistoricalEvent original) {
          if (original != null) {
               this.setAll(original.description, original.eventDay);
          } else {
               System.out.println("ERROR: null HistoricalEvent object.");
               System.out.println("Exiting program...");
               System.exit(0);
          }
     }

     /********** SETTERS / MUTATORS **********/

     /**
      * Sets the description for this HistoricalEvent. If the given description is
      * null, the description is set to the default description (an empty string).
      * 
      * @param description short text for the historical event
      * @return always true
      */
     public boolean setDescription(String description) {
          this.description = (description == null) ? DEFAULT_DESCRIPTION : description; // Conditional operator: condition ? true_statements : false_statement;
          return true;
     }

     /**
      * Sets the date of the historical event. If eventDay is null, the field is unchanghed and the method returns false.
      * Otherwise, stores a deep copy and returns true.
      * 
      * @param eventDay date of the historical event
      * @return true if set, otherwise false if null is passed
      */
     public boolean setEventDay(Date eventDay) {
          if (eventDay == null) {
               return false;
          } else {
               this.eventDay = new Date(eventDay);
               return true;
          }
     }

     /**
      * Sets all instance variables if valid, otherwise leaves object unchanged and returns false when eventDay is null
      * 
      * @param description short text for the historical event
      * @param eventDay    date of the historical event
      * @return true if all parameters are valid and instance variables set, false otherwise
     */
     public boolean setAll(String description, Date eventDay) {
          if (eventDay == null) {
               return false;
          }
          this.setDescription(description);
          this.eventDay = new Date(eventDay); //This is already deep copying directly, otherwise we'd have to call setEventDay
          return true;
     }

     /********** GETTERS / ACCESSOR METHODS **********/

     /**
      * Access the description of the historical event
      * 
      * @return description of the historical event
      */
     public String getDescription() {
          return this.description;
     }

     /**
      * Access the date of the historical event
      * 
      * @return date of the historical event
      */
     public Date getEventDay() {
          return new Date(this.eventDay); //Compared to how line 134 is written, Line 143 will ensure deep copying
     }

     /********** OTHER REQUIRED METHODS **********/

     /**
      * String of all instance variables. Returns a single-line summary: "On M/D/YYYY: description"
      * 
      * @return formatted String with date and description
      */
     @Override
     public String toString() {
          return "On " + eventDay.toString() + ": " + description; //By writing just ``eventDay`` it would be outputted as a memory address
     }

     
     /**
      * Checks if this HistoricalEvent is equal to another object. Two HistoricalEvent
      * objects are considered equal if their descriptions and eventDays are equal.
      * 
      * @param other Object to be compared with this HistoricalEvent
      * @return true if the two HistoricalEvent objects are equal, false otherwise
      */
     @Override
     public boolean equals(Object other) {

          /**
           * UNDERSTANDING:
           * equals must accept Object (not HistoricalEvent) because the override
           * comes from java.lang.Object. Collections (e.g., ArrayList.contains)
           * only call equals(Object). We check the type, then cast and compare.
           */

          //Understanding: If the object I was given is ``null`` OR it’s not even a ``HistoricalEvent``, then these two things can’t be equal. Return ``false`` right away
          if(other == null || !(other instanceof HistoricalEvent)) {
               return false;
               
          }

          //Understanding: Since I already checked that other really is a HistoricalEvent, it’s safe to treat it as one. I cast it so I can access its fields.”
          HistoricalEvent otherEvent = (HistoricalEvent) other;

          return this.description.equals(otherEvent.description) && this.eventDay.equals(otherEvent.eventDay);

     }
}


