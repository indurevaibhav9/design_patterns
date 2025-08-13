package in.vi.main.observer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws NumberFormatException, IOException {
        YoutubeChannel channel1 = new YoutubeChannel("Coding Channel");
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1: Subscribe\n2: Upload Video\n3: Unsubscribe\n4: Exit");
            int input = Integer.parseInt(br.readLine());

            switch (input) {
                case 1:
                    System.out.println("Enter subscriber name:");
                    String subName = sc.nextLine();
                    Subscriber newSub = new Subscriber(subName);
                    channel1.subscribe(subName, newSub);
                    break;

                case 2:
                    System.out.println("Enter video title:");
                    String videoTitle = sc.nextLine();
                    channel1.newVideoUploaded(videoTitle);
                    break;

                case 3:
                    System.out.println("Enter subscriber name to unsubscribe:");
                    String nameToUnsub = sc.nextLine();
                    channel1.unSubscribe(nameToUnsub); // 'null' is fine as we're removing by key
                    break;

                case 4:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
