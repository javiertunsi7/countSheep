import java.util.Arrays;
import java.util.List;

public class countSheep {

    public static String countSheep(List<Boolean> list) {
        int count = 0;
        for (Boolean isSheep  : list) {
            if (isSheep ) {
                count++;
            }
        }

        if (count > 0) {
            return "There are " + count + " sheep in total";
        }

        return "UPS!!! Wolfs eaten Sheeps";
    }

    public static void main(String[] args) {
        List<Boolean> test1 = Arrays.asList(true,  true,  true,  false, true,  true,  true,  true , true,  false, true,  false, true,
                false, false, true , true,  true,  true,  true , false, false, true,  true);

        System.out.println(countSheep(test1));

        List<Boolean> test2 = Arrays.asList(false, false, false);
        System.out.println(countSheep(test2));
    }
}




