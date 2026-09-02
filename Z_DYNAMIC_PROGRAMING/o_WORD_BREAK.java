import java.util.Arrays;
import java.util.List;

public class o_WORD_BREAK {
    public static void main(String[] args) {
        String s = "leetcode";
        List<String> wordDict = Arrays.asList("leet", "code");

       System.out.println( word_break(s, wordDict, 0));


    }
    public static boolean word_break(String s, List<String> wordDict, int index){  //  recursion
        if(index ==s.length()){
            return true;
        }

        for(int i=0;i<wordDict.size();i++){
            String word  =  wordDict.get(i);
            if(s.startsWith(word, index)){
                word_break(s, wordDict, index+word.length());
                return true;
            }

        }
        return false;
    }

    // now apply dp in this 
    
}
