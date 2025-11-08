package EX1;

public class ExpressTaxi extends Taxi {
	//Fields
	private double extraCharge;
    private boolean isUrban;
	
  //Constructor
    public ExpressTaxi(String code, boolean available, double basePrice, double extraCharge, boolean isUrban) {
		super(code, available, basePrice);
		this.extraCharge = extraCharge;
		this.isUrban = isUrban;
	}
    //Getters
	public double getExtraCharge() {
		return extraCharge;
	}

	public boolean isUrban() {
		return isUrban;
	}
	//Setters
	public void setExtraCharge(double extraCharge) {
		this.extraCharge = extraCharge;
	}

	public void setIsUrban(boolean isUrban) {
		this.isUrban = isUrban;
	}
	@Override
	public String toString() {
		return "ExpressTaxi [extraCharge=" + extraCharge + ", isUrban=" + isUrban + ", code=" + code + ", available="
				+ available + ", basePrice=" + basePrice + "]";
	}
}