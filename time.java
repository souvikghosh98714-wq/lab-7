import java.util.Scanner;

class InvalidHourException extends Exception {
    public InvalidHourException(String msg) {
        super(msg);
    }
}

class InvalidMinuteException extends Exception {
    public InvalidMinuteException(String msg) {
        super(msg);
    }
}

class InvalidSecondException extends Exception {
    public InvalidSecondException(String msg) {
        super(msg);
    }
}

class Time {
    int hours, minutes, seconds;

    void getTime(int h, int m, int s)
            throws InvalidHourException, InvalidMinuteException, InvalidSecondException {

        if (h < 0 || h > 24)
            throw new InvalidHourException("hour is not greater than 24");

        if (m < 0 || m > 60)
            throw new InvalidMinuteException("minute is not greater than 60");

        if (s < 0 || s > 60)
            throw new InvalidSecondException("second is not greater than 60");

        System.out.println("Correct Time-> " + h + ":" + m + ":" + s);
    }
}

public class time{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Time t = new Time();

        try {
            System.out.print("Enter hours: ");
            int h = sc.nextInt();
            System.out.print("Enter minutes: ");
            int m = sc.nextInt();
            System.out.print("Enter seconds: ");
            int s = sc.nextInt();

            t.getTime(h, m, s);
        } catch (Exception e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }
    }
}
