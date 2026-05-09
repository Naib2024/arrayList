import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        List-də yalnız 1 dəfə çıxan ilk elementi tap.
//
//                input:
//        nums = [4,5,1,2,1,4,67,8,8,76,67]
//
//        output:
//        5, 76
//
//        istifade olunan:
//
//        HashMap + ArrayList
//        Frequency + Search

        List<Integer> nums = Arrays.asList(4,5,1,2,1,4,67,8,8,76,67);
        Set<Integer> set = new HashSet<>();
        Set<Integer> duplicate = new HashSet<>();

        for(int num: nums){
            if (!set.add(num)){
                duplicate.add(num);
            }
        }

        List<Integer> result =  new ArrayList<>();
        for(int num: nums){
            if(!duplicate.contains(num)){
                result.add(num);
            }

        }

        System.out.println(result);
    }
}