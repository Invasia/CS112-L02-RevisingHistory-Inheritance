/**
 * REVISE ACCORDING TO HISTORICALEVENT
 * 
 * HistoricalEvent.java - HistoricalEvent class represents //finish
 * 
 * Class invariant:
 * Although validity is checked, it is deffined as generally valid individual
 * parts. Month: spelled correctly or 1-12. Day: 1-31. Year: 4 digits (1000-9999).
 * February 31st would be allowed, this kind of validity is defined and allowed to
 * keep the solution simple (but can definitely be upgraded later)!
 * 
 * @author Nery Chapeton-Lamas <nery@miracosta.edu>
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

public class HistoricalEvent
{
    /********** CONSTANTS *********/

    /********** INSTANCE VARIABLES **********/
    private String description;
    private Date eventDay;

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor sets HistoricalEvent object to default values
     */
    public HistoricalEvent() {
        this(); //"The Fall of the Berlin Wall", new Date("November", 9, 1989) ???
        //What to put in here...
    }
    /**
     * Full constructor sets HistoricalEvent object to parameter values if valid, otherwise
     * outputs error message and exits program.
     * 
     * @param description String description of the historical event
     * @param eventDay Date object representing the date of the historical event
     */
    public HistoricalEvent(String description, Date eventDay) {
        if(!this.setAll(description, eventDay)) {
            System.out.println("Exiting program...");
            System.exit(0);
        }

    }

    /**
     * Copy constructor creates a new HistoricalEvent object as a copy of the
     * provided original object.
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
    
    public boolean setDescription() {
        //TODO: finish setDescription()
    }

    public boolean setEventDay() {
        //TODO: finish setEventDay()
    }

    public boolean setAll() {
        //TODO: finish setAll()
    }

    /********** GETTERS / ACCESSOR METHODS **********/

    public String getDescription() {
        return this.description;
    }

    public Date getEventDay() {
        return this.eventDay;
    }


    /********** OTHER REQUIRED METHODS **********/

    public String toString() {
        //TODO: finish toString()
    }

    public boolean equals(HistoricalEvent other) {
        //TODO: finish equals()
    }

    /********** VALIDITY METHODS **********/

    /********** HELPER METHODS **********/
    
}