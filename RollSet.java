import java.io.Serializable;

public class RollSet implements  Serializable {
    private String name;
    private int hitMod;
    private int numberOfSides;
    private int numberOfDice;
    private int damageMod;
    private int hitRoll;
    private int damageRoll;

    public RollSet(String name) { // Creates a RollSet (template) using user input.
        this.name = name;
        createSet();
    }

    private void createSet() { // Gets user input for the rolls to creat the RollSet (template).
        while (true) {
            try {
                hitMod = Integer.parseInt(IO.readln("Enter the hit modifier:\n")); // Prompts user for the hit modifier.
                if (hitMod > 100 || hitMod < -10) { // If hit modifier doesn't make sense it is invalid.
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) { // If hit modifier is invalid, the user is prompted again.
                IO.println("Invalid Hit Modifier");
                IO.readln("");
            }
        }
        while (true) {
            try {
                numberOfSides = Integer.parseInt(IO.readln("Enter number of sides on the damage dice:\n")); // Prompts user for the damage die.
                if (numberOfSides > 12 || numberOfSides < 4 || numberOfSides % 2 == 1) { // If the damage die doesn't make sense it is invalid.
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) { // If the damage die is invalid, the user is prompted again.
                IO.println("Invalid Damage Die");
                IO.readln("");
            }
        }
        while (true) {
            try {
                numberOfDice = Integer.parseInt(IO.readln("Enter number of damage dice:\n")); // Prompts user for the number of damage dice.
                if (numberOfDice > 50 || numberOfDice < 0) { // If the number of damage dice doesn't make sense it is invalid.
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) { // If the number of damage dice is invalid, the user is prompted again.
                IO.println("Invalid Number of Damage Dice");
                IO.readln("");
            }
        }
        while (true) {
            try {
                damageMod = Integer.parseInt(IO.readln("Enter the damage modifier:\n")); // Prompts user for the damage modifier.
                if (damageMod > 100 || damageMod < -10) { // If damage modifier doesn't make sense it is invalid.
                    throw new NumberFormatException();
                }
                break;
            } catch (NumberFormatException e) { // If damage modifier is invalid, the user is prompted again.
                IO.println("Invalid Damage Modifier");
                IO.readln("");
            }
        }
    }

    public void rollDice() { // Rolls the hit and damage for this template and displays the results.
        IO.println("\n" + name);
        hitRoll = (int) ((Math.random() * 20) + 1 + hitMod); // Rolling the hit roll.
        IO.println("Hit (+" + hitMod + "): " + hitRoll); // Displaying the hit roll.
        damageRoll = 0;
        for (int i = 0; i < numberOfDice; i++) { // Rolls all the damage dice.
            damageRoll += (int) ((Math.random() * numberOfSides) + 1); // Rolling each individual damage die and adding them.
        }
        damageRoll += damageMod; // Adds the damage modifier to the total.
        IO.println("Damage (" + numberOfDice + "D" + numberOfSides + "+" + damageMod + "): " + damageRoll); // Displaying the damage roll.
        IO.readln("");
    }

    public String getName() {
        return name;
    }
}
