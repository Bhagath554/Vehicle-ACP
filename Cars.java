import java.util.Scanner;

class Car {
    private String name;
    private int gear;
    private boolean brake;

    public Car(String name, int gear, boolean brake) {
        this.name = name;
        this.gear = gear;
        this.brake = brake;
    }

 
    public int Speed() {
        if (brake) {
            return 0; 
        }

        switch (gear) {
            case 0: return 0;   
            case 1: return 25;
            case 2: return 50;
            case 3: return 70;
            case 4: return 90;
            case 5: return 115;
            default: return -1; 
        }
    }

    public void displayInfo() {
        int speed = Speed();
        if (speed == -1) {
            System.out.println("Invalid gear entered!");
        } else {
           System.out.println("Car Name: " + name);
            System.out.println("Current Gear: " + gear);
            System.out.println("Brakes Applied: " + (brake? "Yes" : "No"));
            System.out.println("Current Speed: " + speed + " km/h");
        }
    }
}

public class Cars{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter Car Name: ");

        String carName = sc.nextLine();

        System.out.print("Enter Gear Number (0-5): ");
        int gear = sc.nextInt();

        System.out.print("Are brakes applied? (True/False): ");
        boolean brake = sc.nextBoolean();

       
        Car car = new Car(carName, gear, brake);
        car.displayInfo();

        sc.close();
    }
}
