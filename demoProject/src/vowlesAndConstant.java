public class vowlesAndConstant {

    public static void main(String[] args){
        String str = "SeleniumAutomation";
        int vowels  = 0; int contstans = 0;
        for(char c: str.toCharArray()){
            if("aeiouAEIOU".indexOf(c)!=-1){
                vowels++;
            } else if(Character.isLetter(c)){
                contstans++;
            }
        }
        System.out.println("Vowels: " + vowels +  ",Constants: " + contstans);
    }
}
