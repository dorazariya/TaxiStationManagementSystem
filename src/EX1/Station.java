package EX1;

import java.util.ArrayList;

public class Station {
	//Fields
	  private String name;
	  private ArrayList<Taxi> taxis;

	//Constructor
	 public Station(String name, ArrayList<Taxi> taxis) {
	      this.name = name;
	      this.taxis = taxis;
	 }
	 public Station(String name) {
	      this.name = name;
	      this.taxis = new ArrayList<>();
	 }
	  //Getters
	  public String getName() {
		  return name;
	  }
	  
	  public ArrayList<Taxi> getTaxis() {
		  return taxis;
	  }
	  //Setters
	  public void setName(String name) {
		  this.name = name;
	  }

	  public void setTaxis(ArrayList<Taxi> taxis) {
		  this.taxis = taxis;
	  }
	@Override
	public String toString() {
		return "Station [name=" + name + ", taxis=" + taxis + "]";
	}
}