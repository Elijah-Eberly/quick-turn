import java.util.ArrayList;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.EOFException;

public class QuickTurn {
    private static String action;
    private static ArrayList<RollSet> templates = new ArrayList<>();

    public static void main(String[] args) { // Main method.
        begin(); // Starts the process.
        return;
    }

    private static void begin() { // Create, use, delete, save, or load templates.
        while (true) {
            action = IO.readln("Enter Command:\n1.CREATE\n2.USE\n3.DELETE\n4.SAVE\n5.LOAD\n6.EXIT\n"); // User input for commands.
            if (action.equals("1") || action.equals("CREATE")) { // CREATE command.
                create();
            } else if (action.equals("2") || action.equals("USE")) { // USE command.
                use();
            } else if (action.equals("3") || action.equals("DELETE")) { // DELETE command.
                delete();
            } else if (action.equals("4") || action.equals("SAVE")) { // SAVE command.
                save();
            } else if (action.equals("5") || action.equals("LOAD")) { // LOAD command.
                load();
            } else if (action.equals("6") || action.equals("EXIT")) { // EXIT command to leave.
                break;
            } else {
                IO.println("Invalid Command");
                IO.readln("");
            }
        }
    }

    private static void create() { // Creating templates.
        while (true) {
            action = IO.readln("(CREATE) Enter a name for this template or EXIT:\n"); // User input for template name to create or commands.
            if (action.equals("EXIT")) { // EXIT command to leave.
                break;
            } else if (action.equals("LIST")) { // LIST command to list all templates.
                IO.println("Invalid Name");
                IO.readln("");
            } else if (findRollSet(action) != null) { // If the name is a duplicate, the creation process won't continue.
                IO.println("Name \"" + action + "\" Already Used");
                IO.readln("");
            } else { // Otherwise the creation process continues with the chosen name.
                templates.add(new RollSet(action));
                break;
            }
        }
    }

    private static void use() { // Using templates.
        if (templates.size() == 0) {
            IO.println("No Templates");
            IO.readln("");
        } else {
            while (true) {
                String name = IO.readln("(USE) Enter the template name, ALL, LIST, or EXIT:\n"); // User input for template name to use or commands.
                if (name.equals("LIST")) { // LIST command to list all templates.
                    for (RollSet template : templates) {
                        IO.println(template.getName());
                    }
                    IO.readln("");
                } else if (name.equals("EXIT")) { // EXIT command to leave.
                    break;
                } else if (name.equals("ALL")) { // ALL command to roll all templates.
                    for (RollSet template : templates) {
                        template.rollDice();
                    }
                } else {  // Otherwise attempt to roll chosen template.
                    RollSet template = findRollSet(name);
                    if (template == null) { // If there is no template nothing is rolled.
                        IO.println("No Template Named \"" + name + "\"");
                        IO.readln("");
                    } else { // Otherwise the template with the chosen name is rolled.
                        template.rollDice();
                    }
                }
            }
        }
    }

    private static void delete() { // Deleting templates.
        if (templates.size() == 0) { // If there are no templates currently then nothing can be deleted and it returns.
            IO.println("No Templates");
            IO.readln("");
        } else { // Otherwise continues.
            while (true) {
                String name = IO.readln("(DELETE) Enter the template name, LIST, or EXIT:\n"); // User input for template name to delete or commands.
                if (name.equals("LIST")) { // LIST command to list all templates.
                    for (RollSet template : templates) {
                        IO.println(template.getName());
                    }
                    IO.readln("");
                } else if (name.equals("EXIT")) { // EXIT command to leave.
                    break;
                } else { // Otherwise attempt to delete chosen template.
                    RollSet template = findRollSet(name);
                    if (template == null) { // If there is no template nothing is deleted.
                        IO.println("No Template Named \"" + name + "\"");
                        IO.readln("");
                    } else { // Otherwise continues.
                        while (true) {
                            action = IO.readln("Delete \"" + name + "\"? YES or NO:\n"); // Asks the user if they want to delete the chosen template.
                            if (action.equals("YES")) { // YES command deletes the chosen template.
                                templates.remove(template);
                                IO.println("\"" + name + "\" Deleted");
                                IO.readln("");
                                break;
                            } else if (action.equals("NO")) { // No command returns to the deletion options.
                                break;
                            } else { // Otherwise the command is invalid and the user is prompted again.
                                IO.println("Invalid Command");
                                IO.readln("");
                            }
                        }
                    }
                }
            }
        }
    }

    private static void save() { // Saving templates.
        while (true) {
            String fileName = IO.readln("(SAVE) Enter a name for the file, DEFAULT, or EXIT:\n"); // User input for file name to save or commands.
            if (fileName.equals("EXIT")) { // EXIT command to leave.
                break;
            } else { // Otherwise continues.
                if (fileName.equals("DEFAULT")) { // DEFAULT command to save in the default file (QuickTurnTemplates.txt)
                    fileName = "QuickTurnTemplates";
                }
                while (true) {
                    action = IO.readln("Save to \"" + fileName + ".txt\"? YES or NO:\n"); // Asks the user if they want to save in the chosen file.
                    if (action.equals("YES")) { // YES command saves templates in the chosen file.
                        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName + ".txt"))){
                            for (RollSet template : templates) {
                                oos.writeObject(template);
                            }
                            IO.println("\"" + fileName + ".txt\" Saved");
                            IO.readln("");
                            break;
                        } catch (IOException e) { // Responds if there is an error.
                            IO.println("Error");
                            IO.readln("");
                        }
                    } else if (action.equals("NO")) { // No command returns to the saving options.
                        break;
                    } else { // Otherwise the command is invalid and the user is prompted again.
                        IO.println("Invalid Command");
                        IO.readln("");
                    }
                }
            }
        }
    }

    private static void load() { // Loading templates.
        while (true) {
            String fileName = IO.readln("(LOAD) Enter the file name, DEFAULT, or EXIT:\n"); // User input for file name to load or commands.
            if (fileName.equals("EXIT")) { // EXIT command to leave.
                break;
            } else { // Otherwise continues.
                if (fileName.equals("DEFAULT")) { // DEFAULT command to load from the default file (QuickTurnTemplates.txt)
                    fileName = "QuickTurnTemplates";
                }
                while (true) {
                    action = IO.readln("Load \"" + fileName + ".txt\"? YES or NO:\n"); // Asks the user if they want to load the chosen file.
                    if (action.equals("YES")) { // YES command loads templates from the chosen file.
                        action = "No Templates";
                        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName + ".txt"))) {
                            templates.clear();
                            action = "\"" + fileName + ".txt\" Loaded";
                            while (true) {
                                templates.add((RollSet) ois.readObject());
                            }
                        } catch (EOFException e) { // Responds with the file loaded after completion (or "No Templates" if it is an empty file).
                            IO.println(action);
                            IO.readln("");
                            break;
                        } catch (IOException e) { // Responds if there is no file or no templates in the file.
                            IO.println("No Templates");
                            IO.readln("");
                            break;
                        } catch (ClassNotFoundException e) { // Responds if there is an error.
                            IO.println("Error");
                            IO.readln("");
                        }
                    } else if (action.equals("NO")) { // No command returns to the loading options.
                        break;
                    } else { // Otherwise the command is invalid and the user is prompted again.
                        IO.println("Invalid Command");
                        IO.readln("");
                    }
                }
            }
        }
    }

    private static RollSet findRollSet(String name) { // Finds a RollSet (template) from the given name. returns null if the name isn't found.
        for (RollSet template : templates) {
            if (name.equals(template.getName())) { // If the name matches the template, returns the template.
                return template;
            }
        }
        return null; // Returns null if no templates match the name.
    }
}