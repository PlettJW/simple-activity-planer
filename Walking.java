// CLASS: Walking
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: class used to store and print the walking activity
//
//-----------------------------------------
import java.time.Duration;
import java.time.LocalDate;

public class Walking extends Activity{
    public Walking(){}
    public Walking(String type, String name, String location, LocalDate day, Duration dur, int dist, int elev){
        super(type, name, location, day, dur);
        this.distance = dist;
        this.elevation = elev;
    }
    protected int distance;
    protected int elevation;

    @Override
    public void print() {
        long temp = this.dur.toMinutes();
        temp = temp - (this.dur.toHours() * 60);
        System.out.printf("\n[%s] %s: %s at %s ",this.day.toString(),this.type, this.name,this.location);
        System.out.printf("\n   duration: %d Hour(s) and %d Minute(s);",this.dur.toHours(), temp);
        System.out.printf("\n   distance: %dkm;\n   elev: %dm;",this.distance,this.elevation);
        if(this.type.equals("WALKING") || this.type.equals("RUNNING"))
            System.out.printf("\n   average pace: %d min/km\n",this.dur.toMinutes() / this.distance);
    }
}
