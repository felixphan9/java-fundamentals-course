
/**
 * Write a description of class LogAnalyzer here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

import java.util.*;
import edu.duke.*;

public class LogAnalyzer
{
    private ArrayList<LogEntry> records;
     
    public LogAnalyzer() {
        records = new ArrayList<LogEntry>();
    }
        
    public void readFile(String filename) {
        FileResource fr = new FileResource(filename);
        for (String lines : fr.lines()) {    
            records.add(WebLogParser.parseEntry(lines));
        }
    }
        
    public void printAll() {
        for (LogEntry le : records) {
            System.out.println(le);
        }
    } 

    public int countUniqueIPs(){
        ArrayList<String> uniqueIPs = new ArrayList<String>();
        for (LogEntry le: records) {
            String ipAddr = le.getIpAddress();
            if (!uniqueIPs.contains(ipAddr)) {
                uniqueIPs.add(ipAddr);
            }
        }
        return uniqueIPs.size();
    }

    public void printAllHigherThanNum(int num) {
        for (LogEntry le: records) {
            if (le.getStatusCode() > num) {
                System.out.println(le.getStatusCode());
            }
        }
    }

    public ArrayList<String> uniqueIPVisitsOnDay(String someday) {
        // someday is in the format "MMM DD"
        ArrayList<String> daysIPAddress = new ArrayList<String>();
        for (LogEntry le: records) {
            String date = le.getAccessTime().toString();
            if (date.contains(someday) && !daysIPAddress.contains(le.getIpAddress())) {
                daysIPAddress.add(le.getIpAddress());
            }
        }
        return daysIPAddress;
    }

    public int countUniqueIPsInRange(int low, int high) {
        int numOfUniqueIPs = 0;
        ArrayList<String> uniqueIPs = new ArrayList<String>();

        for (LogEntry le: records) {
            int statusCode = le.getStatusCode();
            String ipAddress = le.getIpAddress();
            if (statusCode >= low && statusCode <= high && !uniqueIPs.contains(ipAddress)) {
                numOfUniqueIPs++;
                uniqueIPs.add(ipAddress);
            }
        }
        return numOfUniqueIPs;
    }

    public HashMap<String, Integer> countVisitsPerIP() {
        HashMap<String, Integer> counts = new HashMap<String, Integer> ();
        for (LogEntry le: records) {
            String ip = le.getIpAddress();
            // check if ip is in counts:
            if (! counts.containsKey(ip)) {
                counts.put(ip, 1);
            }

            else {
                counts.put(ip,counts.get(ip) + 1);
            }
        }
        return counts;
    }

    public int mostNumberVisitsByIP(HashMap<String, Integer> map) {
        int max = 0;
        for (String s : map.keySet()) {
            if ( max < map.get(s)) {
                max = map.get(s);
            }
        }
        return max;
    }

    public ArrayList<String> iPsMostVisits(HashMap<String, Integer> map) {
        ArrayList<String> iPAddresses = new ArrayList<String>();
        int max = mostNumberVisitsByIP(map);
        for (String s : map.keySet()) {
            if (map.get(s) == max) {
                iPAddresses.add(s);
            }
        }

        return iPAddresses;
    }

    public HashMap<String,ArrayList<String>> iPsForDays() {
        HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
        for (LogEntry le: records) {
            String date = le.getAccessTime().toString();
            date = date.substring(4, 10);
            if (!map.containsKey(date)) {
                ArrayList<String> ipList = new ArrayList<String>();
                ipList.add(le.getIpAddress());
                map.put(date, ipList);                
            }
            else {
                ArrayList<String> ipList = map.get(date);
                ipList.add(le.getIpAddress());
                map.put(date, ipList);                
            }
        }
        return map;
    }

    public String dayWithMostIPVisits(HashMap<String, ArrayList<String>> map) {
        String date = null;
        int max = 0;
        for (String s: map.keySet()) {
            if (max < map.get(s).size()) {
                max = map.get(s).size();
                date = s;
            }
        }
        return date;
    }

    public ArrayList<String> iPsWithMostVisitsOnDay(HashMap<String,ArrayList<String>> map, String date) {
        ArrayList<String> ips = new ArrayList<String>();
        ips = map.get(date); // Lấy được ArrayList bao gồm những ipAddresses có trong ngày date.

        HashMap<String, Integer> counts = new HashMap<String, Integer>();

        for (int k = 0; k < ips.size(); k ++) {
            if (!counts.containsKey(ips.get(k))) {
                counts.put(ips.get(k), 1);
            }
            else {
                counts.put(ips.get(k), counts.get(ips.get(k)) + 1);
            }
        }   

        ips = iPsMostVisits(counts);
        return ips;
    }
}
