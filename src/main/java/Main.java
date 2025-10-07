package Main;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import droid.Droid;
import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Droid> droids = new ArrayList<>();

        Droid droid1 = new Droid.BattleDroid("Battle_Droid1", 100, 20);
        Droid droid2 = new Droid.MedicalDroid("Medical_Droid1", 80, 10, 15);
        Droid droid3 = new Droid.BattleDroid("Battle_Droid2", 90, 10);
        Droid droid4 = new Droid.MedicalDroid("Medical_Droid2", 100, 10, 20);
        Droid droid5 = new Droid.DefenseDroid("Defence_Droid1", 100, 10, 30);
        Droid droid6 = new Droid.DefenseDroid("Defence_Droid2", 100, 0, 20);
        Droid droid7 = new Droid.SpyDroid("Spy_Droid1", 100,0, 20);
        Droid droid8 = new Droid.SpyDroid("Spy_Droid2", 60,30, 50);

        droids.add(droid1);
        droids.add(droid2);
        droids.add(droid3);
        droids.add(droid4);
        droids.add(droid5);
        droids.add(droid6);
        droids.add(droid7);
        droids.add(droid8);

        while (true) {
            System.out.println("Меню:");
            System.out.println("1. Створити дроїда");
            System.out.println("2. Показати список створених дроїдів");
            System.out.println("3. Запустити бій 1 на 1");
            System.out.println("4. Запустити бій команда на команду");
            System.out.println("5. Записати проведений бій у файл");
            System.out.println("6. Відтворити проведений бій зі збереженого файлу");
            System.out.println("7. Вийти з програми");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Очистка буфера введення

            switch (choice) {
                case 1:
                    createDroid(droids, scanner);
                    break;
                case 2:
                    showDroidList(droids);
                    break;
                case 3:
                    battle1on1(droids, scanner);
                    break;
                case 4:
                    startTeamBattle(droids, scanner);
                    break;
                case 5:
                    saveBattleToFile(droids);
                    break;
                case 6:
                    loadBattleFromFile(droids);
                    break;
                case 7:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Невірний вибір, спробуйте ще раз.");
                    break;
            }
        }
    }

    private static void createDroid(List<Droid> droids, Scanner scanner) {
        System.out.println("Виберіть тип дроїда: ");
        System.out.println("1. BattleDroid");
        System.out.println("2. MedicalDroid");
        System.out.println("3. DefenseDroid");
        System.out.println("4. SpyDroid");

        int droidType = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Введіть ім'я дроїда: ");
        String name = scanner.nextLine();

        System.out.println("Введіть здоров'я дроїда: ");
        int health = scanner.nextInt();

        System.out.println("Введіть пошкодження дроїда: ");
        int damage = scanner.nextInt();

        Droid droid = null;

        switch (droidType) {
            case 1:
                droid = new Droid.BattleDroid(name, health, damage);
                break;
            case 2:
                System.out.println("Введіть потужність лікування дроїда: ");
                int healingPower = scanner.nextInt();
                droid = new Droid.MedicalDroid(name, health, damage, healingPower);
                break;
            case 3:
                System.out.println("Введіть рівень броні дроїда: ");
                int armor = scanner.nextInt();
                droid = new Droid.DefenseDroid(name, health, damage, armor);
                break;
            case 4:
                System.out.println("Введіть точність шпигуна: ");
                int accuracy = scanner.nextInt();
                droid = new Droid.SpyDroid(name, health, damage, accuracy);
                break;
            default:
                System.out.println("Невірний вибір типу дроїда.");
                return;
        }

        droids.add(droid);
        System.out.println("Дроїд " + droid.getName() + " створений.");
    }

    private static void showDroidList(List<Droid> droids) {
        System.out.println("Список створених дроїдів:");
        for (Droid droid : droids) {
            System.out.println("Ім'я: " + droid.getName() + ", Тип: " + droid.getClass().getSimpleName() +
                    ", Здоров'я: " + droid.getHealth() + ", Пошкодження: " + droid.getDamage());
        }
    }

    private static void battle1on1(List<Droid> droids, Scanner scanner) {
        if (droids.size() < 2) {
            System.out.println("Не вистачає дроїдів для бою 1 на 1.");
            return;
        }

        System.out.println("Виберіть першого дроїда для бою (введіть номер зі списку):");
        showDroidList(droids);
        int firstDroidIndex = scanner.nextInt() - 1;

        System.out.println("Виберіть другого дроїда для бою (введіть номер зі списку):");
        showDroidList(droids);
        int secondDroidIndex = scanner.nextInt() - 1;

        if (firstDroidIndex < 0 || firstDroidIndex >= droids.size() || secondDroidIndex < 0 || secondDroidIndex >= droids.size()) {
            System.out.println("Невірний вибір дроїдів.");
            return;
        }
        Droid firstDroid = droids.get(firstDroidIndex);
        Droid secondDroid = droids.get(secondDroidIndex);
        simulateBattle(firstDroid, secondDroid);
    }

    private static void simulateBattle(Droid droid1, Droid droid2) {
        System.out.println("\nПочаток бою між " + droid1.getName() + " та " + droid2.getName());

        int maxRounds = 10;
        int rounds = 0;

        while (droid1.getHealth() > 0 && droid2.getHealth() > 0 && rounds < maxRounds) {
            droid1.attack(droid2);
            if (droid2.getHealth() <= 0) {
                System.out.println(droid2.getName() + " ВИГРАВ бій!\n");
                break;
            }

            droid2.attack(droid1);
            if (droid1.getHealth() <= 0) {
                System.out.println(droid1.getName() + " ВИГРАВ бій!\n");
                break;
            }
            rounds++;
            if (rounds == maxRounds) {
                System.out.println("Бій закінчився ВНІЧИЮ!\n");
            }
        }
    }


    private static void startTeamBattle(List<Droid> droids, Scanner scanner) {
        if (droids.size() < 3) {
            System.out.println("Потрібно мати принаймні 6 дроїди для бою команда на команду.");
        } else {
            String[] droidNames = new String[droids.size()];
            for (int i = 0; i < droids.size(); i++) {
                droidNames[i] = droids.get(i).getName();
            }

            String[] firstTeamNames = new String[3];
            String[] secondTeamNames = new String[3];


            System.out.println("Виберіть першого дроїда для першої команди:");
            firstTeamNames[0] = selectDroidName(droidNames, scanner);
            System.out.println("Виберіть другого дроїда для першої команди:");
            firstTeamNames[1] = selectDroidName(droidNames, scanner);
            System.out.println("Виберіть третього дроїда для першої команди:");
            firstTeamNames[2] = selectDroidName(droidNames, scanner);

            System.out.println("Виберіть першого дроїда для другої команди:");
            secondTeamNames[0] = selectDroidName(droidNames, scanner);
            System.out.println("Виберіть другого дроїда для другої команди:");
            secondTeamNames[1] = selectDroidName(droidNames, scanner);
            System.out.println("Виберіть третього дроїда для другої команди:");
            secondTeamNames[2] = selectDroidName(droidNames, scanner);

            // Отримати вибрані дроїди
            Droid firstTeamDroid1 = getDroidByName(firstTeamNames[0], droids);
            Droid firstTeamDroid2 = getDroidByName(firstTeamNames[1], droids);
            Droid firstTeamDroid3 = getDroidByName(firstTeamNames[2], droids);


            Droid secondTeamDroid1 = getDroidByName(secondTeamNames[0], droids);
            Droid secondTeamDroid2 = getDroidByName(secondTeamNames[1], droids);
            Droid secondTeamDroid3 = getDroidByName(secondTeamNames[2], droids);

            // Перевірка, чи в командах є медичний дроїд та дроїд шпигун
            boolean firstTeamHasMedic = firstTeamDroid1 instanceof Droid.MedicalDroid || firstTeamDroid2 instanceof Droid.MedicalDroid || firstTeamDroid3 instanceof Droid.MedicalDroid;
            boolean secondTeamHasMedic = secondTeamDroid1 instanceof Droid.MedicalDroid || secondTeamDroid2 instanceof Droid.MedicalDroid || secondTeamDroid3 instanceof Droid.MedicalDroid;

            boolean firstTeamHasSpy = firstTeamDroid1 instanceof Droid.SpyDroid || firstTeamDroid2 instanceof Droid.SpyDroid || firstTeamDroid3 instanceof Droid.SpyDroid;
            boolean secondTeamHasSpy = secondTeamDroid1 instanceof Droid.SpyDroid || secondTeamDroid2 instanceof Droid.SpyDroid || secondTeamDroid3 instanceof Droid.SpyDroid;

            // Вибір опцій для використання медичного дроїда та дроїда шпигуна
            boolean useMedic = false;
            boolean useSpy = false;

            // Prompt the user to use a medical droid
            if (firstTeamHasMedic || secondTeamHasMedic) {
                System.out.println("Оберіть, чи бажаєте використовувати медичного дроїда під час бою (1 - Так, 2 - Ні): ");
                int medicChoice = scanner.nextInt();
                if (medicChoice == 1) {
                    useMedic = true;
                }
            }

            if (firstTeamHasSpy || secondTeamHasSpy) {
                System.out.println("Оберіть, чи бажаєте використовувати дроїда шпигуна під час бою (1 - Так, 2 - Ні): ");
                int spyChoice = scanner.nextInt();
                if (spyChoice == 1) {
                    useSpy = true;
                }
            }

            if (useMedic) {
                if (firstTeamDroid1 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) firstTeamDroid1).heal(firstTeamDroid2);
                }
                if (firstTeamDroid2 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) firstTeamDroid2).heal(firstTeamDroid1);
                }

                if (secondTeamDroid1 instanceof Droid.MedicalDroid){
                    ((Droid.MedicalDroid) secondTeamDroid1 ).heal(secondTeamDroid2);
                }
                if (secondTeamDroid2 instanceof Droid.MedicalDroid){
                    ((Droid.MedicalDroid) secondTeamDroid2 ).heal(secondTeamDroid1);
                }
            }

            if (useSpy) {
                if (firstTeamDroid1 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) firstTeamDroid1).spy(secondTeamDroid1);
                }
                if (firstTeamDroid2 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) firstTeamDroid2).spy(secondTeamDroid1);
                }
                if (secondTeamDroid1 instanceof Droid.SpyDroid){
                    ((Droid.SpyDroid) secondTeamDroid1).spy(firstTeamDroid1);
                }
                if (secondTeamDroid2 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid)secondTeamDroid2 ).spy(firstTeamDroid1);
                }
            }

            // Провести бій команда на команду з урахуванням можливостей медичного дроїда та дроїда шпигуна
            teamBattle(firstTeamDroid1, firstTeamDroid2,firstTeamDroid3, secondTeamDroid1, secondTeamDroid2,secondTeamDroid3, useMedic, useSpy);
        }
    }
    private static String selectDroidName(String[] droidNames, Scanner scanner) {
        String selectedDroidName = "";
        while (true) {
            System.out.println("Доступні імена дроїдів: ");
            for (int i = 0; i < droidNames.length; i++) {
                System.out.println(i + 1 + ". " + droidNames[i]);
            }

            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice >= 1 && choice <= droidNames.length) {
                selectedDroidName = droidNames[choice - 1];
                break;
            } else {
                System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
        return selectedDroidName;
    }
    private static void teamBattle(Droid team1Droid1, Droid team1Droid2, Droid team1Droid3, Droid team2Droid1, Droid team2Droid2, Droid team2Droid3, boolean useMedic, boolean useSpy) {

        int team1TotalHealth = team1Droid1.getHealth() + team1Droid2.getHealth();
        int team2TotalHealth = team2Droid1.getHealth() + team2Droid2.getHealth();

        while (team1TotalHealth > 0 && team2TotalHealth > 0) {
            int team1Damage = team1Droid1.getDamage() + team1Droid2.getDamage() + team1Droid3.getDamage();
            int team2Damage = team2Droid1.getDamage() + team2Droid2.getDamage() + team2Droid3.getDamage();

            if (useMedic) {
                if (team1Droid1 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team1Droid1).heal(team1Droid2);
                    ((Droid.MedicalDroid) team1Droid1).heal(team1Droid3);
                }
                if (team1Droid2 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team1Droid2).heal(team1Droid1);
                    ((Droid.MedicalDroid) team1Droid2).heal(team1Droid3);
                }
                if (team1Droid3 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team1Droid3).heal(team1Droid1);
                    ((Droid.MedicalDroid) team1Droid3).heal(team1Droid2);
                }

                if (team2Droid1 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team2Droid1).heal(team2Droid2);
                    ((Droid.MedicalDroid) team2Droid1).heal(team2Droid3);

                }
                if (team2Droid2 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team2Droid2).heal(team2Droid1);
                    ((Droid.MedicalDroid) team2Droid2).heal(team2Droid3);
                }
                if (team2Droid3 instanceof Droid.MedicalDroid) {
                    ((Droid.MedicalDroid) team2Droid3).heal(team2Droid1);
                    ((Droid.MedicalDroid) team2Droid3).heal(team2Droid2);
                }
            }

            if (useSpy) {
                if (team1Droid1 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team1Droid1).spy(team2Droid1);
                    ((Droid.SpyDroid) team1Droid1).spy(team2Droid2);
                    ((Droid.SpyDroid) team1Droid1).spy(team2Droid3);

                }
                if (team1Droid2 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team1Droid2).spy(team2Droid1);
                    ((Droid.SpyDroid) team1Droid2).spy(team2Droid2);
                    ((Droid.SpyDroid) team1Droid2).spy(team2Droid3);
                }
                if (team1Droid3 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team1Droid3).spy(team2Droid1);
                    ((Droid.SpyDroid) team1Droid3).spy(team2Droid2);
                    ((Droid.SpyDroid) team1Droid3).spy(team2Droid3);
                }


                if (team2Droid1 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team2Droid1).spy(team1Droid1);
                    ((Droid.SpyDroid) team2Droid1).spy(team1Droid2);
                    ((Droid.SpyDroid) team2Droid1).spy(team1Droid3);
                }

                if (team2Droid2 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team2Droid2).spy(team1Droid1);
                    ((Droid.SpyDroid) team2Droid2).spy(team1Droid2);
                    ((Droid.SpyDroid) team2Droid2).spy(team1Droid3);
                }
                if (team2Droid3 instanceof Droid.SpyDroid) {
                    ((Droid.SpyDroid) team2Droid3).spy(team1Droid1);
                    ((Droid.SpyDroid) team2Droid3).spy(team1Droid2);
                    ((Droid.SpyDroid) team2Droid3).spy(team1Droid3);
                }
            }

            // Атака та завдання пошкоджень
            team2Droid1.takeDamage(team1Damage);
            team2Droid2.takeDamage(team1Damage);
            team2Droid3.takeDamage(team1Damage);

            team1Droid1.takeDamage(team2Damage);
            team1Droid2.takeDamage(team2Damage);
            team1Droid3.takeDamage(team2Damage);

            // Оновлення здоров'я команд
            team1TotalHealth = team1Droid1.getHealth() + team1Droid2.getHealth() + team1Droid3.getHealth();
            team2TotalHealth = team2Droid1.getHealth() + team2Droid2.getHealth() + team2Droid3.getHealth();


            System.out.println(team1Droid1.getName() + " АТАКУЄ " + team2Droid1.getName() + ", " + team2Droid2.getName() + " і " + team2Droid3.getName() + " на " + team1Damage + " пошкоджень");
            System.out.println(team2Droid1.getName() + " АТАКУЄ " + team1Droid1.getName() + ", " + team1Droid2.getName() + " і " + team1Droid3.getName() + " на " + team2Damage + " пошкоджень");
            System.out.println(team1Droid1.getName() + " здоров'я: " + team1Droid1.getHealth() + ", " + team1Droid2.getName() + " здоров'я: " + team1Droid2.getHealth() + ", " + team1Droid3.getName() + " здоров'я: " + team1Droid3.getHealth());
            System.out.println(team2Droid1.getName() + " здоров'я: " + team2Droid1.getHealth() + ", " + team2Droid2.getName() + " здоров'я: " + team2Droid2.getHealth() + ", " + team2Droid3.getName() + " здоров'я: " + team2Droid3.getHealth());
            System.out.println("---------------------------------------------------------------");
        }

        if (team1TotalHealth > team2TotalHealth) {
            System.out.println("Перша команда перемогла!\n");
        } else if (team1TotalHealth < team2TotalHealth) {
            System.out.println("Друга команда перемогла!\n");
        } else {
            System.out.println("Бій завершився внічию!\n");
        }
    }

    private static Droid getDroidByName(String name, List<Droid> droids) {
        for (Droid droid : droids) {
            if (droid.getName().equals(name)) {
                return droid;
            }
        }
        return null;
    }

    private static void saveBattleToFile(List<Droid> droids) {
        try {
            String fileName = "D:\\лабки ПП\\lab3\\droid.txt";
            FileWriter writer = new FileWriter(fileName);

            for (Droid droid : droids) {
                writer.write(droid.getName() + "," + droid.getHealth() + "," + droid.getDamage() + "\n");
            }

            writer.flush();
            writer.close();

            System.out.println("Бій було збережено у файл " + fileName);
        } catch (IOException e) {
            System.out.println("Помилка при збереженні бою у файл.");
        }
    }

    private static void loadBattleFromFile(List<Droid> droids) {
        try {
            String fileName = "D:\\лабки ПП\\lab3\\droid.txt";
            File file = new File(fileName);
            Scanner fileScanner = new Scanner(file);

            droids.clear();

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] data = line.split(",");
                if (data.length == 3) {
                    String name = data[0];
                    int health = Integer.parseInt(data[1]);
                    int damage = Integer.parseInt(data[2]);

                    Droid droid = new Droid(name, health, damage);
                    droids.add(droid);
                }
            }

            System.out.println("Бій було завантажено з файлу " + fileName);
        } catch (IOException e) {
            System.out.println("Помилка при завантаженні бою з файлу.");
        }
    }

}
