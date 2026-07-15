// CLASS: running
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: class used to store and print the running activity
//
//-----------------------------------------
import java.time.Duration;
import java.time.LocalDate;

public class Running extends Walking{
    public Running(String type, String name, String location, LocalDate day, Duration dur, int dist, int elev){
        super(type, name, location, day, dur, dist, elev);
    }
    @Override
    public void print() {
        super.print();
    }
}
