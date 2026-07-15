// CLASS: Activity
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: abstract class used as the base for all activities
//
//-----------------------------------------
import java.time.Duration;
import java.time.LocalDate;

public abstract class Activity {
    public Activity(){}
    public Activity(String type, String name, String location, LocalDate day, Duration dur){
        this.name = name;
        this.location = location;
        this.day = day;
        this.dur = dur;
        this.type = type;
    }

    protected String name;
    protected String type;
    protected String location;
    protected LocalDate day;
    protected Duration dur;

    public abstract void print();

    public boolean equals(Activity act){
        return (this.name.equals(act.name) && this.location.equals(act.location) && this.day.equals(act.day) && this.dur.equals(act.dur));
    }

}
