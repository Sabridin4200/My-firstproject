import java.util.Scanner;

public class AppTodo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] todo = new String[5];
        boolean[] done = new boolean[5];
        int count = 0;
        String RED = "\u001B[31m";
        String RESET = "\u001B[0m";
        while (true) {
            System.out.println("\n=== Todo App (reja) ===");
            System.out.println("Kiritilgan rejalar soni " + count + "/5");
            System.out.println("Kiritilishi mumkin bo'lgan rejalar soni " + (todo.length - count));

            System.out.println("\n1. Rejalarni qo'shish.");
            System.out.println("2. Qo'shilgan rejalarni ko'rish.");
            System.out.println("3. Rejalarni o'chirish.");
            System.out.println("4. Rejalarni bajarilgan deb belgilash.");
            System.out.println("0. Dasturni tugatish.");

            System.out.print("\n Tanlovni kiriting :");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                if (count < todo.length) {
                    System.out.println("Rejalarni kiriting (m: Uyg'onish, Sport, Kitob o'qish, Yuvinish...)");
                    todo[count] = sc.nextLine();
                    done[count] = false;
                    count++;

                    System.out.println("Qo'shildi.");
                } else {
                    System.out.println(RED + "❌ Rejalar joyi to'lib bo'lgan" + RESET);
                }
            } else if (choice == 2) {
                System.out.println("=== Kiritilgan Ro'yxat ===");
                if (count == 0) {
                    System.out.println(RED + "Ro'yxatga xech narsa qo'shilmagan" + RESET);
                }

                for (int i = 0; i < count; i++) {
                    String status = done[i] ? "✅" : "❌";
                    System.out.println((i + 1) + "." + todo[i] + "[" + status + "]");

                }

            } else if (choice == 3) {
                System.out.println("Qaysi indexsi o'chiramiz.");
                int index = sc.nextInt() - 1;
                sc.nextLine();

                if (index >= 0 && index < count) {
                    for (int i = index; i < count - 1; i++) {
                        todo[i] = todo[i + 1];
                        done[i] = done[i + 1];


                    }
                    todo[count - 1] = null;
                    done[count - 1] = false;
                    count--;

                    System.out.println("O'chirildi.");
                } else {
                    System.out.println(RED + "Index xato kiritildi." + RESET);
                }

            } else if (choice == 4) {
                System.out.println("Qaysi indexni bajarilgan deb belgilaymiz ?");
                int index = sc.nextInt() - 1;
                sc.nextLine();
                if (index >= 0 && index < count) {
                    done[index] = true;

                        System.out.println("Bajarildi deb belgilandi.✅");

                }else {
                    System.out.println(RED + "Index xato kiritildi." + RESET);
                }
            } else if (choice==0) {
                System.out.println("Dastur tugadi 👌👌👌");
                break;
            }else {
                System.out.println(RED + "Tanlon kiritishda xato kiritildi." + RESET);
            }

        }

    }
}
