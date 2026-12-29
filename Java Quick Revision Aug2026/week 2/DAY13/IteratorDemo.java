package DAY13;

/*
next() does two things:

            1. Gives you the current next element → "Haaritha"
            2. Moves the Iterator forward

Before next():
                [ Haaritha ][ Anirudh ][ Keerthi ]
                    ↑
                    it
next() gives:
                "Haaritha"

Then Iterator moves forward:

                [ Haaritha ][ Anirudh ][ Keerthi ]
                                ↑
                               it

So it's now ready to return Anirudh.
*/
import java.util.ArrayList;
import java.util.Iterator;
public class IteratorDemo {
    public static void main(String[] args) {
        ArrayList<String> names=new ArrayList<>();
        names.add("Haaritha");
        names.add("Anirudh");
        names.add("Keerthi");

        Iterator<String>it=names.iterator();
        // if(it.hasNext()){
        //     String currentname=it.next();
        //     System.out.println(currentname);
        // }
        //if checks for only the first element so we use while loop

        while(it.hasNext()){
            String currentName = it.next();
            System.out.println(currentName);
        }
/*          next()
            ↓
            get element
            ↓
            store element
            ↓
            use element
*/

            //remove()
           // If you want to remove "Anirudh" directly:names.remove("Anirudh");
//but traverse panayila we dont give directly because we dont know 
// if it exists in list but condition satisfy means remove
            while(it.hasNext()){
                String cur=it.next();
                if(cur.equals("Banana")){
                    it.remove();
                }
            }
                }
}
