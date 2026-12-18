/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalsoutput;
/**
 *
 * @author vladg
 */
final class Resistor {
private int bandCount;
    private int digit1;
    private int digit2;
    private int digit3;
    private double multiplier;
    private double toleranceDecimal;

    public Resistor(int bands, String b1, String b2, String b3, String mult, String tol) {
        setBandCount(bands);
        setDigit1(b1);
        setDigit2(b2);
        setDigit3(b3);
        setMultiplier(mult);
        setTolerance(tol);
    }

    // --- Validation Setters ---
    public void setBandCount(int bands) {
        if (bands != 4 && bands != 5) {
            throw new IllegalArgumentException("Band count must be 4 or 5.");
        }
        this.bandCount = bands;
    }

    public void setDigit1(String color) {
        int val = colorToDigit(color);
        if (val == 0) {
            throw new IllegalArgumentException("Band 1 cannot be black.");
        }
        this.digit1 = val;
    }

    public void setDigit2(String color) {
        this.digit2 = colorToDigit(color);
    }

    public void setDigit3(String color) {
        this.digit3 = colorToDigit(color);
    }

    public void setMultiplier(String color) {
        switch (color.toLowerCase()) {
            case "black":  this.multiplier = 1; break;
            case "brown":  this.multiplier = 10; break;
            case "red":    this.multiplier = 100; break;
            case "orange": this.multiplier = 1_000; break;
            case "yellow": this.multiplier = 10_000; break;
            case "green":  this.multiplier = 100_000; break;
            case "blue":   this.multiplier = 1_000_000; break;
            case "violet": this.multiplier = 10_000_000; break;
            case "grey":
            case "gray":   this.multiplier = 100_000_000; break;
            case "white":  this.multiplier = 1_000_000_000; break;
            case "gold":   this.multiplier = 0.1; break;
            case "silver": this.multiplier = 0.01; break;
            default: throw new IllegalArgumentException("Invalid multiplier color: " + color);
        }
    }

    public void setTolerance(String color) {
        switch (color.toLowerCase()) {
            case "brown":  this.toleranceDecimal = 0.01; break;
            case "red":    this.toleranceDecimal = 0.02; break;
            case "green":  this.toleranceDecimal = 0.005; break;
            case "blue":   this.toleranceDecimal = 0.0025; break;
            case "violet": this.toleranceDecimal = 0.001; break;
            case "grey":
            case "gray":   this.toleranceDecimal = 0.0005; break;
            case "gold":   this.toleranceDecimal = 0.05; break;
            case "silver": this.toleranceDecimal = 0.10; break;
            case "none":   this.toleranceDecimal = 0.20; break;
            default: throw new IllegalArgumentException("Invalid tolerance color: " + color);
        }
    }

    private int colorToDigit(String color) {
        switch (color.toLowerCase()) {
            case "black" -> {
                return 0;
        }
            case "brown" -> {
                return 1;
        }
            case "red" -> {
                return 2;
        }
            case "orange" -> {
                return 3;
        }
            case "yellow" -> {
                return 4;
        }
            case "green" -> {
                return 5;
        }
            case "blue" -> {
                return 6;
        }
            case "violet" -> {
                return 7;
        }
            case "grey", "gray" -> {
                return 8;
        }
            case "white" -> {
                return 9;
        }
            default -> throw new IllegalArgumentException("Invalid digit color: " + color);
        }
    }

    // --- Getters & Calculation Methods ---
    public int getBandCount() {
        return bandCount;
    }

    public double getToleranceDecimal() {
        return toleranceDecimal;
    }

    public double calculateNominalOhms() {
        int baseValue = (bandCount == 4)
                ? (digit1 * 10 + digit2)
                : (digit1 * 100 + digit2 * 10 + digit3);
        return baseValue * multiplier;
    }

    public double calculateToleranceOhms() {
        return calculateNominalOhms() * toleranceDecimal;
    }

    public double calculateMinOhms() {
        return calculateNominalOhms() - calculateToleranceOhms();
    }

    public double calculateMaxOhms() {
        return calculateNominalOhms() + calculateToleranceOhms();
    }

    public boolean isWithinTolerance(double measuredOhms) {
        return measuredOhms >= calculateMinOhms() && measuredOhms <= calculateMaxOhms();
    }

    public double calculatePercentError(double measuredOhms) {
        double nominal = calculateNominalOhms();
        return ((measuredOhms - nominal) / nominal) * 100.0;
    }
}