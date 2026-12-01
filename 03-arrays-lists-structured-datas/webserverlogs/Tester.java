
/**
 * Write a description of class Tester here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

import java.util.*;

public class Tester
{
    public void testLogEntry() {
        LogEntry le = new LogEntry("1.2.3.4", new Date(), "example request", 200, 500);
        System.out.println(le);
        LogEntry le2 = new LogEntry("1.2.100.4", new Date(), "example request 2", 300, 400);
        System.out.println(le2);
    }
    
    public void testLogAnalyzer() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("short-test_log");
        lga.printAll();
    }

    public void testUniqueIP() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        int number = lga.countUniqueIPs();
        System.out.println("Number of Unique IPs " + number);
    }

    public void testPrintAllHigherThanNum () {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog1_log");
        int num = 400;
        lga.printAllHigherThanNum(num);
    }

    public void testUniqueIPVisitsOnDay () {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        String someday = "Sep 24";
        System.out.println("Unique IP Visits on " + someday + ": " + lga.uniqueIPVisitsOnDay(someday).size());
    }

    public void testCountUniqueIPsInRange(){
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        int count = lga.countUniqueIPsInRange(400,499);
        System.out.println("Count unique IPs in range: " + count);
    }

    public void testCountVisitsPerIP() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog1_log");
    }

    public void testMostNumberVisitsByIP() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        int max = lga.mostNumberVisitsByIP(lga.countVisitsPerIP());
        System.out.println("Maximum number of times that IP address appears in the web log file " + max);
    }

    public void testIPsMostVisits() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        ArrayList<String> string = lga.iPsMostVisits(lga.countVisitsPerIP());
        for(int k = 0; k < string.size(); k++ ) {
            System.out.println("IpAddress " + k + ": " + string.get(k));
        }
    }

    public void testIPsForDays() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog3-short_log");
        HashMap<String, ArrayList<String>> map = lga.iPsForDays();
        for (String s: map.keySet()) {
            System.out.println(s + " is mapped to " + map.get(s).size());
        }
    }

    public void testDayWithMostIPVisits() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        HashMap<String, ArrayList<String>> map = lga.iPsForDays();
        String date = lga.dayWithMostIPVisits(map);
        System.out.println("Date that has the most IP address visits: " + date);
    }

    public void testIPsWithMostVisitsOnDay() {
        LogAnalyzer lga = new LogAnalyzer();
        lga.readFile("weblog2_log");
        HashMap<String, ArrayList<String>> map = lga.iPsForDays();
        String date = "Sep 30";
        ArrayList<String> ips = lga.iPsWithMostVisitsOnDay(map, date);
        System.out.println("Ips with the most vists on "  + date + " are: ");
        System.out.println("Size: "  + ips.size() );
        for (int k = 0; k < ips.size(); k ++ ) {
            System.out.println(ips.get(k));
        }
    }

    public static void main(String[] args) {
        Tester test = new Tester();
        // test.testLogAnalyzer();
        // test.testUniqueIP();
        // test.testPrintAllHigherThanNum ();
        // test.testUniqueIPVisitsOnDay();
        // test.testCountUniqueIPsInRange();
        // test.testMostNumberVisitsByIP();
        // test.testIPsMostVisits();
        // test.testIPsForDays();
        // test.testDayWithMostIPVisits();
        test.testIPsWithMostVisitsOnDay();
    }
}
