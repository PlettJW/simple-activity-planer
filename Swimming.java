// CLASS: Swimming
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: class used to store and print the swimming activity
//
//-----------------------------------------
import java.time.Duration;
import java.time.LocalDate;

public class Swimming extends Activity {
    protected int numLaps;
    protected int lapL;

    public Swimming(String type, String name, String location, LocalDate day, Duration dur, int numLaps, int lapL) {

        super(type, name, location, day, dur);
        this.numLaps = numLaps;
        this.lapL = lapL;
    }

    @Override
    public void print() {
        long temp = this.dur.toMinutes();
        temp = temp - (this.dur.toHours() * 60);
        System.out.printf("\n[%s] %s: %s at %s ",this.day.toString(),this.type, this.name,this.location);
        System.out.printf("\n   duration: %d Hour(s) and %d Minute(s);",this.dur.toHours(), temp);
        System.out.printf("\n   laps: %d;\n   length: %dm;",this.numLaps,this.lapL);
        System.out.printf("\n   average pace: %d min/km",this.dur.toMinutes() /(this.numLaps * this.lapL));
    }
}
