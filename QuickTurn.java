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

    public static void main(String[] args) {
        begin();
        return;
    }

    private static void begin() {
        while (true) {
            action = IO.readln("Enter Command:\n1.CREATE\n2.USE\n3.DELETE\n4.SAVE\n5.LOAD\n6.EXIT\n");
            if (action.equals("1") || action.equals("CREATE")) {
                while (true) {
                    action = IO.readln("(CREATE) Enter a name for this template or EXIT:\n");
                    if (action.equals("EXIT")) {
                        break;
                    } else if (action.equals("LIST")) {
                        IO.println("Invalid Name");
                        IO.readln("");
                    } else if (findRollSet(action) != null) {
                        IO.println("Name \"" + action + "\" Already Used");
                        IO.readln("");
                    } else {
                        templates.add(new RollSet(action));
                        break;
                    }
                }
            } else if (action.equals("2") || action.equals("USE")) {
                if (templates.size() == 0) {
                    IO.println("No Templates");
                    IO.readln("");
                } else {
                    while (true) {
                        String name = IO.readln("(USE) Enter the template name, LIST, or EXIT:\n");
                        if (name.equals("LIST")) {
                            for (RollSet template : templates) {
                                IO.println(template.getName());
                            }
                            IO.readln("");
                        } else if (name.equals("EXIT")) {
                            break;
                        } else {
                            RollSet template = findRollSet(name);
                            if (template == null) {
                                IO.println("No Template Named \"" + name + "\"");
                                IO.readln("");
                            } else {
                                template.rollDice();
                            }
                        }
                    }
                }
            } else if (action.equals("3") || action.equals("DELETE")) {
                if (templates.size() == 0) {
                    IO.println("No Templates");
                    IO.readln("");
                } else {
                    while (true) {
                        String name = IO.readln("(DELETE) Enter the template name, LIST, or EXIT:\n");
                        if (name.equals("LIST")) {
                            for (RollSet template : templates) {
                                IO.println(template.getName());
                            }
                            IO.readln("");
                        } else if (name.equals("EXIT")) {
                            break;
                        } else {
                            RollSet template = findRollSet(name);
                            if (template == null) {
                                IO.println("No Template Named \"" + name + "\"");
                                IO.readln("");
                            } else {
                                while (true) {
                                    action = IO.readln("Delete \"" + name + "\"? YES or NO:\n");
                                    if (action.equals("YES")) {
                                        templates.remove(template);
                                        IO.println("\"" + name + "\" Deleted");
                                        IO.readln("");
                                        break;
                                    } else if (action.equals("NO")) {
                                        break;
                                    } else {
                                        IO.println("Invalid Command");
                                        IO.readln("");
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (action.equals("4") || action.equals("SAVE")) {
                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("QuickTurn.txt"))){
                    for (RollSet template : templates) {
                        oos.writeObject(template);
                    }
                    IO.println("File Saved");
                    IO.readln("");
                } catch (IOException e) {
                    IO.println("Error");
                    IO.readln("");
                }
            } else if (action.equals("5") || action.equals("LOAD")) {
                try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("QuickTurn.txt"))) {
                    templates.clear();
                    while (true) {
                        templates.add((RollSet) ois.readObject());
                    }
                } catch (EOFException e) {
                    IO.println("File Loaded");
                    IO.readln("");
                } catch (IOException e) {
                    IO.println("No File");
                    IO.readln("");
                } catch (ClassNotFoundException e) {
                    IO.println("Error");
                    IO.readln("");
                }
            } else if (action.equals("6") || action.equals("EXIT")) {
                break;
            } else {
                IO.println("Invalid Command");
                IO.readln("");
            }
        }
    }

    private static RollSet findRollSet(String name) {
        for (RollSet template : templates) {
            if (name.equals(template.getName())) {
                return template;
            }
        }
        return null;
    }
}