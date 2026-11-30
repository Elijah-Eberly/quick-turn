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
                create();
            } else if (action.equals("2") || action.equals("USE")) {
                use();
            } else if (action.equals("3") || action.equals("DELETE")) {
                delete();
            } else if (action.equals("4") || action.equals("SAVE")) {
                save();
            } else if (action.equals("5") || action.equals("LOAD")) {
                load();
            } else if (action.equals("6") || action.equals("EXIT")) {
                break;
            } else {
                IO.println("Invalid Command");
                IO.readln("");
            }
        }
    }

    private static void create() {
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
    }

    private static void use() {
        if (templates.size() == 0) {
            IO.println("No Templates");
            IO.readln("");
        } else {
            while (true) {
                String name = IO.readln("(USE) Enter the template name, ALL, LIST, or EXIT:\n");
                if (name.equals("LIST")) {
                    for (RollSet template : templates) {
                        IO.println(template.getName());
                    }
                    IO.readln("");
                } else if (name.equals("EXIT")) {
                    break;
                } else if (name.equals("ALL")) {
                    for (RollSet template : templates) {
                        template.rollDice();
                    }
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
    }

    private static void delete() {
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
    }

    private static void save() {
        while (true) {
            String fileName = IO.readln("(SAVE) Enter a name for the file, DEFAULT, or EXIT:\n");
            if (fileName.equals("EXIT")) {
                break;
            } else {
                if (fileName.equals("DEFAULT")) {
                    fileName = "QuickTurnTemplates";
                }
                while (true) {
                    action = IO.readln("Save to \"" + fileName + ".txt\"? YES or NO:\n");
                    if (action.equals("YES")) {
                        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName + ".txt"))){
                            for (RollSet template : templates) {
                                oos.writeObject(template);
                            }
                            IO.println("\"" + fileName + ".txt\" Saved");
                            IO.readln("");
                            break;
                        } catch (IOException e) {
                            IO.println("Error");
                            IO.readln("");
                        }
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

    private static void load() {
        while (true) {
            String fileName = IO.readln("(LOAD) Enter the file name, DEFAULT, or EXIT:\n");
            if (fileName.equals("EXIT")) {
                break;
            } else {
                if (fileName.equals("DEFAULT")) {
                    fileName = "QuickTurnTemplates";
                }
                while (true) {
                    action = IO.readln("Load \"" + fileName + ".txt\"? YES or NO:\n");
                    if (action.equals("YES")) {
                        action = "No Templates";
                        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName + ".txt"))) {
                            templates.clear();
                            action = "\"" + fileName + ".txt\" Loaded";
                            while (true) {
                                templates.add((RollSet) ois.readObject());
                            }
                        } catch (EOFException e) {
                            IO.println(action);
                            IO.readln("");
                            break;
                        } catch (IOException e) {
                            IO.println("No Templates");
                            IO.readln("");
                            break;
                        } catch (ClassNotFoundException e) {
                            IO.println("Error");
                            IO.readln("");
                        }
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

    private static RollSet findRollSet(String name) {
        for (RollSet template : templates) {
            if (name.equals(template.getName())) {
                return template;
            }
        }
        return null;
    }
}