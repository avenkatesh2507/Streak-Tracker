import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashSet;
import java.util.Scanner;

public class Tracker {

    ArrayList<CodingSession> sessions = new ArrayList<>();

    Tracker(){

        loadData();

    }

    public void addSession(String date, int hours){

        CodingSession existingSession = findSessionByDate(date);

        if(existingSession != null){

            existingSession.hours += hours;

        }

        else{

            sessions.add(new CodingSession(date, hours));

        }

        saveData();

    }

    private CodingSession findSessionByDate(String date){

        for(CodingSession session : sessions){

            if(session.date.equals(date)){

                return session;
            }
        }

        return null;

    }

    private void saveData(){

        try(FileWriter writer = new FileWriter("coding_log.txt")){

            for(CodingSession session : sessions){

                writer.write(session.date + "," + session.hours + "\n");

            }

        }
        catch(Exception e){
            System.out.println("Error saving session");
        }

    }

    public void loadData(){

        try{

            File file = new File("coding_log.txt");

            if(!file.exists()) return;

            Scanner scanner = new Scanner(file);

            while(scanner.hasNextLine()){

                String line = scanner.nextLine();

                String[] parts = line.split(",");

                String date = parts[0];
                int hours = Integer.parseInt(parts[1]);

                CodingSession existingSession = findSessionByDate(date);

                if(existingSession != null){

                    existingSession.hours += hours;

                }

                else{

                    sessions.add(new CodingSession(date, hours));

                }

            }

            scanner.close();

            saveData();

        }
        catch(Exception e){
            System.out.println("Error loading data");
        }

    }

    public int getTotalHours(){

        int total = 0;

        for(CodingSession s : sessions){

            total += s.hours;

        }

        return total;

    }

    public int getStreak(){

        HashSet<LocalDate> loggedDates = new HashSet<>();

        for(CodingSession session : sessions){

            try{

                loggedDates.add(LocalDate.parse(session.date));

            }
            catch(DateTimeParseException e){
                // Ignore invalid date rows so they do not break streak calculations.
            }

        }

        if(loggedDates.isEmpty()){

            return 0;

        }

        LocalDate today = LocalDate.now();
        LocalDate cursor;

        if(loggedDates.contains(today)){

            cursor = today;

        }

        else if(loggedDates.contains(today.minusDays(1))){

            cursor = today.minusDays(1);

        }

        else{

            return 0;

        }

        int streak = 0;

        while(loggedDates.contains(cursor)){

            streak++;
            cursor = cursor.minusDays(1);

        }

        return streak;

    }

}
