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
 * RevisedHistoricalEvent
 * -------------------------------------------------------
 * - revisedDescription : String
 * - citation : String
 * -------------------------------------------------------
 * + RevisedHistoricalEvent()
 * + RevisedHistoricalEvent(revisedDescription : String, citation : String)
 * + HistoricalEvent(original : RevisedHistoricalEvent)
 * + setRevisedDescription(revisedDescription : String) : boolean
 * + setCitation(citation : String) : boolean
 * + setAll(revisedDescription : String, citation : String) : boolean
 * + getRevisedDescription() : String
 * + getCitation() : String
 * + toString() : String
 * + equals(other : RevisedHistoricalEvent) : boolean
 * + teach() : void
 */

public class RevisedHistoricalEvent
{
    /********** CONSTANTS *********/

    /********** INSTANCE VARIABLES **********/
    private String revisedDescription;
    private String citation;

    /********** CONSTRUCTORS **********/
    /**
     * Default constructor sets RevisedHistoricalEvent object to default values
     */
    public RevisedHistoricalEvent() {
        this(); //"The Fall of the Berlin Wall", new Date("November", 9, 1989) ???
    }
    /**
     * Full constructor sets RevisedHistoricalEvent object to parameter values if valid, otherwise
     * outputs error message and exits program.
     * 
     * @param revisedDescription String description of the historical event
     * @param citation String citation for the historical event
     */
    public RevisedHistoricalEvent(String revisedDescription, String citation) {
        if(!this.setAll(revisedDescription, citation)) {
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
    public RevisedHistoricalEvent(RevisedHistoricalEvent original) {
        if (original != null) {
            this.setAll(original.revisedDescription, original.citation);
        } else {
            System.out.println("ERROR: null RevisedHistoricalEvent object.");
            System.out.println("Exiting program...");
            System.exit(0);
        }
    }


    


    /********** SETTERS / MUTATORS **********/

    public boolean setRevisedDescription() {
        //TODO: finish setRevisedDescription()
    }

    public boolean setCitation() {
        //TODO: finish setCitation()
    }

    public boolean setAll() {
        //TODO: finish setAll()
    }

    /********** GETTERS / ACCESSOR METHODS **********/

    public String getRevisedDescription() {
        return this.revisedDescription;
    }

    public String getCitation() {
        return this.citation;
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

    public void teach() {
        System.out.println("Did you know that " + this.getRevisedDescription() + "?");
        System.out.println("(" + this.getCitation() + ")");
    }
    
}