
public class prgm2 {
    
        public static void main(String[] args) {
        int lightspeed = 186000;
        long days  = 1000 , seconds , distance;
        seconds = days * 24 * 60 * 60;
        distance = lightspeed * seconds;

        System.out.println("In " + days + " days, light will travel about " + distance + " miles.");
    }
    
}
