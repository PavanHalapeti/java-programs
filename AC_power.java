import java.util.Locale;

public class AC_power {
    private double v, i, angle;

    public AC_power(double v, double i, double angle) {
        this.v = v;
        this.i = i;
        this.angle = angle;
    }

    public double pf() { return Math.cos(Math.toRadians(angle)); }
    public double apparent() { return v * i; }
    public double active() { return apparent() * pf(); }
    public double reactive() { return v * i * Math.sin(Math.toRadians(angle)); }
    public double peakInstantaneous() { return active() + apparent(); }

    public void displayPowerDetails(String name) {
        System.out.println("==================================================");
        System.out.println("          POWER DETAILS FOR: " + name.toUpperCase());
        System.out.println("==================================================");
        System.out.printf(Locale.US, "%-32s : %.2f V%n", "Input Voltage", v);
        System.out.printf(Locale.US, "%-32s : %.2f A%n", "Input Current", i);
        System.out.printf(Locale.US, "%-32s : %.2f°%n", "Phase Angle", angle);
        System.out.printf(Locale.US, "%-32s : %.4f%n", "Power Factor", pf());
        System.out.printf(Locale.US, "%-32s : %.2f W%n", "Active Power (Real Power)", active());
        System.out.printf(Locale.US, "%-32s : %.2f VA%n", "Apparent Power", apparent());
        System.out.printf(Locale.US, "%-32s : %.2f VAR%n", "Reactive Power", reactive());
        System.out.printf(Locale.US, "%-32s : %.2f W%n", "Peak Instantaneous Power", peakInstantaneous());
        System.out.println("==================================================%n");
    }

    public static void main(String[] args) {
        AC_power load1 = new AC_power(230.0, 5.5, 30.0);
        AC_power load2 = new AC_power(415.0, 15.0, 45.0);

        load1.displayPowerDetails("Household Load (Load 1)");
        load2.displayPowerDetails("Industrial Load (Load 2)");
    }
}