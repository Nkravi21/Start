package modeles;

public class FlightBookingData {


    private final String travellerName;
    
    private final String tripType;
    private final String passengerType;
    private final String fromCity;
    private final String toCity;
    private final String departureDate;
    private final String returnDate;
    private final String adults;
    private final String children;
    private final String infants;
    private final String travelClass;
    private final String supplier;
    private final String policy;
    private final String lpo;
    private final String destinationPhoneNumber;
    private final String traveltype;



    public FlightBookingData(
            String travellerName,
            
            String tripType,
            String passengerType,
            String fromCity,
            String toCity,
            String departureDate,
            String returnDate,
            String adults,
            String children,
            String infants,
            String travelClass,
            String supplier,
            String policy,
            String lpo,
            String destinationPhoneNumber,
            String travelType
            ) {


        this.travellerName = travellerName;
       
        this.tripType = tripType;
        this.passengerType = passengerType;
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.departureDate = departureDate;
        this.returnDate = returnDate;
        this.adults = adults;
        this.children = children;
        this.infants = infants;
        this.travelClass = travelClass;
        this.supplier = supplier;
        this.policy = policy;
        this.lpo = lpo;
        this.destinationPhoneNumber = destinationPhoneNumber;
        this.traveltype=travelType;

    }



    public String getTravellerName() {
        return travellerName;
    }


    public String getTripType() {
        return tripType;
    }


    public String getPassengerType() {
        return passengerType;
    }


    public String getFromCity() {
        return fromCity;
    }


    public String getToCity() {
        return toCity;
    }


    public String getDepartureDate() {
        return departureDate;
    }


    public String getReturnDate() {
        return returnDate;
    }


    public String getAdults() {
        return adults;
    }


    public String getChildren() {
        return children;
    }


    public String getInfants() {
        return infants;
    }


    public String getTravelClass() {
        return travelClass;
    }


    public String getSupplier() {
        return supplier;
    }


    public String getPolicy() {
        return policy;
    }


    public String getLpo() {
        return lpo;
    }


    public String getDestinationPhoneNumber() {
        return destinationPhoneNumber;
    }
    public String getTravelType() {
    	return traveltype;
    	
    }


    @Override
    public String toString() {

        return "FlightBookingData {" +

                "travellerName='" + travellerName + '\'' +
                ", tripType='" + tripType + '\'' +
                ", passengerType='" + passengerType + '\'' +
                ", fromCity='" + fromCity + '\'' +
                ", toCity='" + toCity + '\'' +
                ", departureDate='" + departureDate + '\'' +
                ", returnDate='" + returnDate + '\'' +
                ", adults='" + adults + '\'' +
                ", children='" + children + '\'' +
                ", infants='" + infants + '\'' +
                ", travelClass='" + travelClass + '\'' +
                ", supplier='" + supplier + '\'' +
                ", policy='" + policy + '\'' +
                ", lpo='" + lpo + '\'' +
                ", destinationPhoneNumber='" + destinationPhoneNumber + '\'' +
                '}';

    }

}