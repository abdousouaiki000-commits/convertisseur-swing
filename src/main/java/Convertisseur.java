

public class Convertisseur {

    // ===== TEMPERATURE =====
    public static double temperature(double val, String from, String to) {

        if (from.equals("Fahrenheit")) val = (val - 32) * 5 / 9;
        else if (from.equals("Kelvin")) val = val - 273.15;

        if (to.equals("Fahrenheit")) return (val * 9 / 5) + 32;
        else if (to.equals("Kelvin")) return val + 273.15;

        return val;
    }

    // ===== POIDS =====
    public static double poids(double val, String from, String to) {

        if (from.equals("Kilogrammes")) val *= 1000;
        else if (from.equals("Livre")) val *= 453.59;

        if (to.equals("Kilogrammes")) return val / 1000;
        else if (to.equals("Livre")) return val / 453.59;

        return val;
    }

    // ===== DISTANCE =====
    public static double distance(double val, String from, String to) {

        if (from.equals("Kilomètre")) val *= 1000;
        else if (from.equals("Mile")) val *= 1609.34;

        if (to.equals("Kilomètre")) return val / 1000;
        else if (to.equals("Mile")) return val / 1609.34;

        return val;
    }
}