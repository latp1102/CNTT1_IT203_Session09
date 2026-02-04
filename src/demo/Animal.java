package demo;

import java.util.Scanner;

public class Animal {
    private String animalName;
    private int numberOfLegs;
    private String furColor;
    private double everageLifeExpectancy;
    public Animal(String animalName, int numberOfLegs, String furColor, double everageLifeExpectancy){
        this.animalName = animalName;
        this.numberOfLegs = numberOfLegs;
        this.furColor = furColor;
        this.everageLifeExpectancy = everageLifeExpectancy;
    }
    public Animal(){}
    public String getAnimalName() {
        return animalName;
    }
    public void setAnimalName(String animalName) {
        this.animalName = animalName;
    }
    public int getNumberOfLegs() {
        return numberOfLegs;
    }
    public void setNumberOfLegs(int numberOfLegs) {
        this.numberOfLegs = numberOfLegs;
    }
    public String getFurColor() {
        return furColor;
    }
    public void setFurColor(String furColor) {
        this.furColor = furColor;
    }
    public double getEverageLifeExpectancy() {
        return everageLifeExpectancy;
    }
    public void setEverageLifeExpectancy(double everageLifeExpectancy) {
        this.everageLifeExpectancy = everageLifeExpectancy;
    }
    public void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập tên: ");
        animalName = sc.nextLine();
        System.out.println("Nhập số chân");
        numberOfLegs = Integer.parseInt(sc.nextLine());
        System.out.println("Màu lông: ");
        furColor = sc.nextLine();
        System.out.println("Tuổi tb: ");
        everageLifeExpectancy = Double.parseDouble(sc.nextLine());
    }
    public void display(){
        System.out.println("Tên đv: " + animalName);
        System.out.println("Số chân: " + numberOfLegs);
        System.out.println("Màu lông: " + furColor);
        System.out.println("Tuổi tb: " + everageLifeExpectancy);
    }
}
