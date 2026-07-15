// CLASS: Cycling
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: class used to store and print the cycling activity
//
//-----------------------------------------
import java.time.Duration;
import java.time.LocalDate;

public class Cycling extends Walking {
    public Cycling(String type, String name, String location, LocalDate day, Duration dur, int dist, int elev){
        super(type, name, location, day, dur, dist, elev);
    }
    @Override
    public void print() {
        super.print();
        System.out.printf("\n   average pace: %d km/h\n",this.distance / this.dur.toHours());
    }
}
