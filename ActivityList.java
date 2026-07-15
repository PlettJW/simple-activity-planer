// CLASS: ActivityList
//
// Author: Joseph Plett, 790 7588
//
// REMARKS: used to store the list of all activities
//      also has the functions for the various queries
//-----------------------------------------
import java.time.LocalDate;
import java.time.Duration;

public class ActivityList {
    //simle node class for holding activities in the list
    private class ActivityNode{
        protected Activity activity;
        protected ActivityNode next;
        public ActivityNode(Activity act, ActivityNode next){
            this.activity = act;
            this.next = next;
        }
    }
    private ActivityNode top;
    protected Duration totalTime;
    public ActivityList()
    {
        this.top = null;
        this.totalTime = Duration.ZERO;
    }

    public void addActivity(Activity newAct){
        if(!findActivity(newAct))
        top = new ActivityNode(newAct, top);
        totalTime = totalTime.plus(newAct.dur);
    }

    private boolean findActivity(Activity newAct) {
        boolean found = false;
        ActivityNode curr = top;
        while(found == false && curr != null)
        {
            found = newAct.equals(curr.activity);
            curr = curr.next;
        }
        return found;
    }

    //queries -----------------------------------------------
    public void QActivity(String activity){
        //print out all activites of the given type
        System.out.printf("\n======= Activities =======");
        ActivityNode curr = top;curr = top;
        while(curr != null){
            if(curr.activity.type.equals(activity))
                curr.activity.print();

            curr = curr.next;
        }
    }


    public void QTotalT(){

        //print out the total time
        long temp = totalTime.toMinutes();
        temp = temp - (totalTime.toHours() * 60);
        System.out.printf("\n>>> %d Hour(s) and %d Minute(s).",totalTime.toHours(), temp);

        System.out.printf("\n======= Activities =======");
        //print out all activites
        ActivityNode curr = top;curr = top;
        while(curr != null){
            curr.activity.print();
            curr = curr.next;
        }
    }

    public void QBetween(LocalDate startD,LocalDate endD){
        //print out all activites between the dates
        ActivityNode curr = top;curr = top;
        LocalDate tempDate;
        System.out.printf("\n======= Activities =======");
        while(curr != null){
            tempDate = curr.activity.day; //temp variable for readability
            //print if the activity is between or on the given dates
            if((tempDate.equals(startD) || tempDate.equals(endD)) || ((tempDate.isAfter(startD)) && tempDate.isBefore(endD)))
                curr.activity.print();

            curr = curr.next;
        }
    }
}
