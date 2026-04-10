// File:Radar.java - Child class lain
public class Radar extends Sensor {

    private int rangeKm;

    public Radar (String id, String location, int rangekm) {
        super(id, location);
        this.rangeKm = rangekm;
    }

    @Override
    public String getType() {
        return  "Radar";
    }

    public int getRangeKm() { return rangeKm;}
}