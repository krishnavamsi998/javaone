
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Arrays;
import javax.swing.JOptionPane;
import java.util.concurrent.atomic.AtomicInteger;
class Gen<T> {
    private T ob;
    Gen(T ob) {
        this.ob = ob;
    }

    void showType() {
        System.out.println(this.ob.getClass().getName());
    }

    T getObj() {
        return this.ob;
    }
}

interface inter1 {

}
interface inter2{}
interface inter3{}

class Gen2<T extends Gen<T> & inter1 & inter2 & inter3> {

}

class One {}
class Two extends One {}
class Three extends Two {}
class Four extends Two {}
class Dumb {
    public static void main(String[] args) {
        One one = new One();
        Two two = new Two();
        Three three = new Three();
        Four four = new Four();

        one = two; one = three; one = four;
        two = four;two = three;

        // two = one;
        // three = one; three = two; three = four;
        // four = one; four = two; four = three;

        three = (three)four;
    }
}
public class testing {


    private static List<Double> getProbs() throws Exception{
        int[] arr = new int[6];
        int count = 0;
        while (count < 100) {
            int diceNumber = 1 + (int)(Math.random()*6);
            arr[diceNumber - 1]++;
            count++;
            // int choice = JOptionPane.showConfirmDialog(null, "result: " + diceNumber, "Dice Roll", JOptionPane.YES_NO_OPTION);
            // if(choice == JOptionPane.NO_OPTION)break;
            Thread.sleep(10);
        }

        final int finalCount = count;
        AtomicInteger index = new AtomicInteger(0);

        List<Double> probList = Arrays.stream(arr).boxed().collect(Collectors.toList()).stream()
        .map(each -> (double)each/finalCount).collect(Collectors.toList());

        return probList;
    }

    private static void dumpMethod() {
                // List<Number[]> tempList = Arrays.stream(arr).boxed().collect(Collectors.toList()).stream()
        // .map((each) -> new Number[]{index.getAndIncrement(), (double)each/finalCount})
        // .sorted((a, b) -> {
        //     int ans = Double.compare((double) b[1] / finalCount, (double) a[1] / finalCount);
        //     if(ans != 0)return ans;
        //     return -Integer.compare((int)a[0], (int)b[0]);
        // }
        //     ).collect(Collectors.toList());

        List<Double> probList = new ArrayList<>();
        for(int i = 0; i<6; i++)
            probList.add(0.0);
        System.out.println("Initial problist size: " + probList.size());
        int count =0 ;
        while(count < 100) {
            List<Double> currProbs = getProbs();
            AtomicInteger index = new AtomicInteger(0);
            currProbs.stream().forEach( each -> probList.set(index.get(), probList.get(index.getAndIncrement()) + each) );
            count++;
            double averageProb = (double)probList.get(5)/count;
            System.out.println("currentProb: " + currProbs.get(5) + "\t averageProbs: " + averageProb);
        }
    }
    public static void main(String args[]) throws Exception {
        One one = new One();
        Two two = new Two();
        Three three = new Three();
        Four four = new Four();

        one = two;
        one = three;
        one = four;

        two = four;
        two = three;

        two = one;

        three = one;
        three = two;
        three = four;

        four = one;
        four = two;
        four = three;
    }
}


