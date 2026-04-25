

class Time {
    int hours, minutes;

    Time(int hours, int minutes) {
        this.hours = hours;
        this.minutes = minutes;
    }

    Time add(Time t) {
        int totalMinutes = this.minutes + t.minutes;
        int totalHours = this.hours + t.hours;
        if(totalMinutes >= 60) {
            totalHours += totalMinutes / 60;
            totalMinutes %= 60;
        }
        return new Time(totalHours, totalMinutes);
    }

    Time subtract(Time t) {
        int totalHours = this.hours - t.hours;
        int totalMinutes = this.minutes - t.minutes;
        if(totalMinutes < 0) {
            totalHours--;
            totalMinutes += 60;
        }
        return new Time(totalHours, totalMinutes);
    }

    void display() {
        System.out.println(hours + " hours " + minutes + " minutes");
    }    
}

class AdvancedTime extends Time {

    int seconds, milliseconds;

    public AdvancedTime(int hours, int minutes, int seconds, int milliseconds) {
        super(hours, minutes);
        this.seconds = seconds;
        this.milliseconds = milliseconds;
    }

    AdvancedTime add(AdvancedTime a) {

        int totalMilliseconds = this.milliseconds + a.milliseconds;
        int totalSeconds = this.seconds + a.seconds;
        int totalMinutes = this.minutes + a.minutes;
        int totalHours = this.hours + a.hours;

        if (totalMilliseconds >= 1000) {
            totalSeconds += totalMilliseconds / 1000;
            totalMilliseconds %= 1000;
        }

        if (totalSeconds >= 60) {
            totalMinutes += totalSeconds / 60;
            totalSeconds %= 60;
        }

        if (totalMinutes >= 60) {
            totalHours += totalMinutes / 60;
            totalMinutes %= 60;
        }

        return new AdvancedTime(totalHours, totalMinutes, totalSeconds, totalMilliseconds);
    }

    AdvancedTime subtract(AdvancedTime a) {

        int totalMilliseconds = this.milliseconds - a.milliseconds;
        int totalSeconds = this.seconds - a.seconds;
        int totalMinutes = this.minutes - a.minutes;
        int totalHours = this.hours - a.hours;

        if (totalMilliseconds < 0) {
            totalMilliseconds += 1000;
            totalSeconds--;
        }

        if (totalSeconds < 0) {
            totalSeconds += 60;
            totalMinutes--;
        }

        if (totalMinutes < 0) {
            totalMinutes += 60;
            totalHours--;
        }

        return new AdvancedTime(totalHours, totalMinutes, totalSeconds, totalMilliseconds);
    }

    void display() {
        System.out.println(hours + " h " + minutes + " m " + seconds + " s " + milliseconds + " ms ");
    }

    public static void main(String[] args) {

        AdvancedTime a1 = new AdvancedTime(1, 40, 30, 500);
        AdvancedTime a2 = new AdvancedTime(2, 25, 40, 750);

        AdvancedTime a3 = new AdvancedTime(5, 10, 20, 200);
        AdvancedTime a4 = new AdvancedTime(2, 45, 30, 500);

        AdvancedTime sum = a1.add(a2);

        System.out.println("Addition of Advanced Time");
        System.out.println("Time 1");
        a1.display();
        System.out.println("Time 2");
        a2.display();
        System.out.println("Result:");
        sum.display();

        System.out.println("Subtraction of Advanced Time");
        System.out.println("Time 1");
        a3.display();
        System.out.println("Time 2");
        a4.display();

        AdvancedTime sub = a3.subtract(a4);
        System.out.println("Result:");
        sub.display();
    }
}
