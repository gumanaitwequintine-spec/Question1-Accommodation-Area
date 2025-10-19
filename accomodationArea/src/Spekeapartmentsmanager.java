import java.util.Scanner;

class AccommodationArea {
    protected String areaName;
    protected int occupants;
    protected boolean[] lights;
    
    public AccommodationArea(String name) {
        this.areaName = name;
        this.occupants = 0;
        this.lights = new boolean[3];
    }
    
    public void addOccupants(int n) {
        if (n > 0) {
            occupants += n;
            System.out.println(n + " occupants added to " + areaName);
        }
    }
    
    public void removeOccupants(int n) {
        if (n > 0) {
            occupants = Math.max(0, occupants - n);
            System.out.println(n + " occupants removed from " + areaName);
        }
    }
    
    public void switchLightOn(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = true;
            System.out.println("Light " + lightNumber + " switched ON in " + areaName);
        }
    }
    
    public void switchLightOff(int lightNumber) {
        if (lightNumber >= 1 && lightNumber <= 3) {
            lights[lightNumber - 1] = false;
            System.out.println("Light " + lightNumber + " switched OFF in " + areaName);
        }
    }
    
    public void reportStatus() {
        System.out.println("\n=== " + areaName + " Status Report ===");
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < lights.length; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
        System.out.println("========================\n");
    }
}

class GymArea extends AccommodationArea {
    public GymArea() {
        super("Gym Area");
    }
}

class SwimmingArea extends AccommodationArea {
    public SwimmingArea() {
        super("Swimming Area");
    }
}

class SpekeApartmentsManager {
    private AccommodationArea activeArea;
    private GymArea gym;
    private SwimmingArea swimmingPool;
    private Scanner scanner;
    
    public SpekeApartmentsManager() {
        gym = new GymArea();
        swimmingPool = new SwimmingArea();
        activeArea = gym;
        scanner = new Scanner(System.in);
    }
    
    public void run() {
        System.out.println("=== Speke Apartments Accommodation Manager ===");
        
        while (true) {
            displayMenu();
            String choice = scanner.nextLine().toUpperCase();
            
            switch (choice) {
                case "S":
                    selectActiveArea();
                    break;
                case "W":
                    addOccupants();
                    break;
                case "X":
                    removeOccupants();
                    break;
                case "Y":
                    switchLightOn();
                    break;
                case "Z":
                    switchLightOff();
                    break;
                case "R":
                    reportStatus();
                    break;
                case "Q":
                    System.out.println("Thank you for using Speke Apartments Manager. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option! Please try again.");
            }
        }
    }
    
    private void displayMenu() {
        System.out.println("\n--- Main Menu ---");
        System.out.println("S - Select active area (G = Gym, P = Swimming)");
        System.out.println("W - Add occupants to active area");
        System.out.println("X - Remove occupants from active area");
        System.out.println("Y - Switch ON a light (1-3)");
        System.out.println("Z - Switch OFF a light (1-3)");
        System.out.println("R - Report status");
        System.out.println("Q - Quit program");
        System.out.print("Enter your choice: ");
    }
    
    private void selectActiveArea() {
        System.out.print("Select area (G = Gym, P = Swimming): ");
        String areaChoice = scanner.nextLine().toUpperCase();
        
        if (areaChoice.equals("G")) {
            activeArea = gym;
            System.out.println("Gym Area is now active");
        } else if (areaChoice.equals("P")) {
            activeArea = swimmingPool;
            System.out.println("Swimming Area is now active");
        } else {
            System.out.println("Invalid area selection! Use G for Gym or P for Swimming.");
        }
    }
    
    private void addOccupants() {
        int n = getValidInteger("Enter number of occupants to add: ");
        if (n != -1) {
            activeArea.addOccupants(n);
        }
    }
    
    private void removeOccupants() {
        int n = getValidInteger("Enter number of occupants to remove: ");
        if (n != -1) {
            activeArea.removeOccupants(n);
        }
    }
    
    private void switchLightOn() {
        int lightNum = getValidLightNumber();
        if (lightNum != -1) {
            activeArea.switchLightOn(lightNum);
        }
    }
    
    private void switchLightOff() {
        int lightNum = getValidLightNumber();
        if (lightNum != -1) {
            activeArea.switchLightOff(lightNum);
        }
    }
    
    private void reportStatus() {
        activeArea.reportStatus();
    }
    
    private int getValidInteger(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                if (value >= 0) {
                    return value;
                } else {
                    System.out.println("Please enter a non-negative integer.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter an integer only.");
            }
        }
    }
    
    private int getValidLightNumber() {
        while (true) {
            try {
                System.out.print("Enter light number (1-3): ");
                int lightNum = Integer.parseInt(scanner.nextLine());
                if (lightNum >= 1 && lightNum <= 3) {
                    return lightNum;
                } else {
                    System.out.println("Light number must be 1, 2, or 3 only.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter 1, 2, or 3 only.");
            }
        }
    }
    
    public static void main(String[] args) {
        SpekeApartmentsManager manager = new SpekeApartmentsManager();
        manager.run();
    }
}