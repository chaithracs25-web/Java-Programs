
import java.util.*;

public class Bus
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> bus = new LinkedList<String>();

        int ch, pos;
        String stop;

        do
        {
            System.out.println("\n1.Add at Beginning");
            System.out.println("2.Add at End");
            System.out.println("3.Add at Position");
            System.out.println("4.Remove by Name");
            System.out.println("5.Remove by Position");
            System.out.println("6.Search Stop");
            System.out.println("7.Display Route");
            System.out.println("8.Exit");

            System.out.println("Enter choice:");
            ch = sc.nextInt();
            sc.nextLine();

            switch(ch)
            {
                case 1:
                    System.out.println("Enter stop:");
                    stop = sc.nextLine();
                    bus.addFirst(stop);
                    System.out.println("Stop added");
                    break;

                case 2:
                    System.out.println("Enter stop:");
                    stop = sc.nextLine();
                    bus.addLast(stop);
                    System.out.println("Stop added");
                    break;

                case 3:
                    System.out.println("Enter position:");
                    pos = sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter stop:");
                    stop = sc.nextLine();

                    if(pos >= 0 && pos <= bus.size())
                    {
                        bus.add(pos, stop);
                        System.out.println("Stop added");
                    }
                    else
                        System.out.println("Invalid position");
                    break;

                case 4:
                    System.out.println("Enter stop name:");
                    stop = sc.nextLine();

                    if(bus.remove(stop))
                        System.out.println("Stop removed");
                    else
                        System.out.println("Stop not found");
                    break;

                case 5:
                    System.out.println("Enter position:");
                    pos = sc.nextInt();

                    if(pos >= 0 && pos < bus.size())
                    {
                        bus.remove(pos);
                        System.out.println("Stop removed");
                    }
                    else
                        System.out.println("Invalid position");
                    break;

                case 6:
                    System.out.println("Enter stop name:");
                    stop = sc.nextLine();

                    if(bus.contains(stop))
                        System.out.println("Stop found");
                    else
                        System.out.println("Stop not found");
                    break;

                case 7:
                    System.out.println("Bus Route:");
                    System.out.println(bus);
                    break;

                case 8:
                    System.out.println("Exit");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(ch != 8);

        sc.close();
    }
}
