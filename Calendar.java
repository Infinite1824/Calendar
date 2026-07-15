import java.util.Scanner;
class Calendar {
    private String month;
    private int year;

    private static int monthDays[]= {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31}, monthNum;
    private static String monthName[]= {"", "JANUARY", "FEBRUARY", "MARCH", "APRIL", "MAY" , 
            "JUNE", "JULY", "AUGUST", "SEPTEMBER", "OCTOBER", "NOVERMBER", "DECEMBER"};

    Calendar(String m, int y) {
        month= m;
        year= y; 
    }

    boolean isValid() {
        for(int i= 1; i< 13; i++) 
            if(month.equals(monthName[i]) && year >= 1900 && year <= 2120) {
                monthNum= i;
                return true;
            }
        return false;
    }

    int firstDayNum() {
        int day= 365;
        day*= year-1900;    //no of days in passed years

        day+= (year-1900)/4; 
        day-= year < 2100? 0 : 1;  //adjusting leap
        day-= monthNum > 2? 0 : 1;
        for(int i= 0; i< monthNum; i++)   //no of days in that year 
            day+= monthDays[i];
        return (day+1)%7;
    }

    void showCalendar() {
        String week[]= {"Sun", "Mon", "Tues", "Wed", "Thurs", "Fri", "Sat"};
        int day1= firstDayNum(), k= 0, i= 0;
 
        System.out.println("\t\t\t"+month+" "+year);
        for(i= 0; i< 7; i++) 
            System.out.print(week[i]+"\t");
        System.out.println();
        i= 0;

        while(k<= monthDays[monthNum]) {
            System.out.print((k== 0? (day1== i? ++k : "") : ++k)+"\t");
            if(++i== 7) {
                i= 0;
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.print("Enter month name: ");
        String m= sc.nextLine().toUpperCase().trim();
        System.out.print("Enter year: ");
        int y= sc.nextInt();

        Calendar c= new Calendar(m ,y);
        if(!c.isValid()) {
            System.out.println("Error input!");
            System.exit(0);
        }
        c.showCalendar();
    }
}