public class SwitchCase {
    public static void main(String[] args) {
//        switch (expression) {
//            case value1:
//                // code block
//                break;
//            case value2:
//                // code block
//                break;
//            // you can have any number of case statements
//            default:
//                // default code block
        int day = 9;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Monday";
                break;
            case 2:
                dayName = "Tuesday";
                break;
            case 3:
                dayName = "Wednesday";
                break;
            case 4:
                dayName = "Thursday";
                break;
            case 5:
                dayName = "Friday";
                break;
            case 6:
                dayName = "Saturday";
                break;
            case 7:
                dayName = "Sunday";
                break;
            default:
                dayName = "Invalid day";
                break;
        }

        System.out.println("Day: " + dayName);
    }
}


