package EX4;

import java.util.List;

import com.exemple.FileUtil;

public class Main {
    public static void main(String[] args) {
    
        List<Integer> nums = FileUtil.readNumbers("numbers.txt");

       
        System.out.println("Nombres lus : " + nums);
    }
}
