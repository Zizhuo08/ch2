public class Time{
    public static void main(String[] args){
        int hour = 13;
        int minute = 0;
        int second = 30;
        
        int start_hour = 12;
        int start_minute = 45;
        int start_second = 10;
        
        double seconds_total = 
        24 * 3600;
        
        double seconds_since_midnight = 
        hour * 3600 + minute * 60 + second;
        
        double seconds_remaining = 
        seconds_total - seconds_since_midnight;
        
        double percentage_passed = 
        (seconds_since_midnight / seconds_total) * 100.0;
        
        double elapsed_time = seconds_since_midnight -
        (start_hour * 3600 + start_minute * 60 + start_second);
        
        System.out.println("Number of seconds since midnight: " +
        seconds_since_midnight);
        
        System.out.println("Number of seconds remaining in the day: " +
        seconds_remaining);
        
        System.out.println("Percentage of day passed: " +
        percentage_passed + "%");
        
        System.out.println("Elapsed time in seconds: " + elapsed_time);
        
    }
}