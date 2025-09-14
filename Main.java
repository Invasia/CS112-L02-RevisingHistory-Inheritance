/**
 * Main.java - Driver class to demonstrate revised historical examples
 * 
 * @author ???
 * @version ???
 */

public class Main {
	public static void main(String[] args) {
		String tulsaDescription = "A black teenager, who was working as a shoe shiner in downtown Tulsa, Oklahoma, was arrested and accused of assaulting a white woman on a public elevator in broad daylight. A group of white vigilantes, intent on lynching him, and armed black men intent on protecting him gathered at the courthouse. A shot rang out, and the violence began. The riot resulted in 35 square blocks of destruction, including more than 1,250 homes, churches, schools, businesses, a hospital, and a library.";
		Date tulsaDay = new Date(5, 31, 1921);
		HistoricalEvent tulsaRiot = new HistoricalEvent(tulsaDescription, tulsaDay);

		System.out.println("====================================================");
		System.out.println("HISTORICAL EVENT EXAMPLE:");
		System.out.println("====================================================");
		System.out.println(tulsaRiot);
		
		
		String tulsaRevised = "It started with newspaper reports that a black man had assaulted a white elevator operator. He was arrested, and black World War I vets rushed to the courthouse to prevent a lynching. Whites were deputized and handed weapons, the shooting started and then it got out of hand. It was mob rule for two days, and the result was the complete devastation of the entire black community. The white mobs looted the homes and businesses before they set fire to the community. Planes circled mid-air and bombed what was known as Black Wall Street. The National Guard was called out after the governor declared martial law, and imprisoned all blacks that were not already in jail. More than 35 blocks were destroyed, along with more than 1,200 homes, and some 300 people died, mostly Blacks.",
			tulsaCitation = "https://www.smithsonianmag.com/smithsonian-institution/long-lost-manuscript-contains-searing-eyewitness-account-tulsa-race-massacre-1921-180959251/";
		RevisedHistoricalEvent tulsaMassacre = new RevisedHistoricalEvent(tulsaDescription, tulsaDay,
			tulsaRevised, tulsaCitation);
		
		tulsaMassacre.teach();

		System.out.println("\nDoes Tulsa Riot equal Tulsa Massacre? " + tulsaRiot.equals(tulsaMassacre));

		// STEP 3:

		String parksDescription = "In 1955, Rosa Parks refused to give up her bus seat to a white passenger and was arrested. This small act of defiance sparked a protest.";
		Date parksDay = new Date("December", 1, 1955);
		HistoricalEvent parksEvent = new HistoricalEvent(parksDescription, parksDay);

		System.out.println("\n====================================================");
        System.out.println("HISTORICAL EVENT EXAMPLE (ROSA PARKS):");
		System.out.println("====================================================");
		System.out.println(parksEvent);

		String parksRevised = "Rosa Parks was not simply 'too tired.' She was a longtime NAACP secretary and trained civil rights activist. Her refusal to give up her seat on December 1, 1955, in Montgomery, Alabama, was a deliberate act of resistance against segregation. Her arrest helped galvanize the Black community, leading to the Montgomery Bus Boycott—a 381-day, highly organized, mass protest led by local leaders, including a young Martin Luther King Jr. The boycott resulted in a Supreme Court ruling that declared segregation on public buses unconstitutional, marking a significant victory in the Civil Rights Movement.";
		String parksCitation = "https://npg.si.edu/blog/tired-giving";

		RevisedHistoricalEvent parksRevisedEvent = new RevisedHistoricalEvent(parksDescription, parksDay,
				parksRevised, parksCitation);
			
		
		parksRevisedEvent.teach();

	}
}