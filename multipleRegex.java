import java.io.*;
import java.util.*;
import java.util.regex.*;
public class multipleRegex{
    public static void main(String[] args) throws Exception {

        BufferedReader reader = new BufferedReader(new FileReader("input.txt"));

        Pattern emailPattern = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
        Pattern phonePattern = Pattern.compile("\\b[6-9][0-9]{9}\\b");
        Pattern datePattern = Pattern.compile("\\b\\d{2}-\\d{2}-\\d{4}\\b");
        Pattern numberPattern = Pattern.compile("\\b\\d+\\b");
        Pattern repeatedWordPattern = Pattern.compile("\\b(\\w+)\\s+\\1\\b", Pattern.CASE_INSENSITIVE);
        Pattern urlPattern = Pattern.compile("https?://[\\w.-]+");
        Pattern ipPattern = Pattern.compile("\\b(?:\\d{1,3}\\.){3}\\d{1,3}\\b");
        Pattern passwordPattern = Pattern.compile("Password\\d+:\\s*(\\S+)");

        Pattern strongPasswordPattern = Pattern.compile(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&]).{8,}$"
        );

        List<String> emails = new ArrayList<>();
        List<String> phones = new ArrayList<>();
        List<String> dates = new ArrayList<>();
        List<String> numbers = new ArrayList<>();
        List<String> repeatedWords = new ArrayList<>();
        List<String> urls = new ArrayList<>();
        List<String> ips = new ArrayList<>();
        List<String> validPasswords = new ArrayList<>();
        List<String> invalidPasswords = new ArrayList<>();

        String line;
        while ((line = reader.readLine()) != null) {

            collect(emailPattern, line, emails);
            collect(phonePattern, line, phones);
            collect(datePattern, line, dates);
            collect(numberPattern, line, numbers);
            collect(repeatedWordPattern, line, repeatedWords);
            collect(urlPattern, line, urls);
            collect(ipPattern, line, ips);

            Matcher pwdMatcher = passwordPattern.matcher(line);
            if (pwdMatcher.find()) {
                String pwd = pwdMatcher.group(1);
                if (strongPasswordPattern.matcher(pwd).matches())
                    validPasswords.add(pwd);
                else
                    invalidPasswords.add(pwd);
            }
        }

        reader.close();
        BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"));

        writer.write("Emails: " + emails + "\n");
        writer.write("Phone Numbers: " + phones + "\n");
        writer.write("Dates: " + dates + "\n");
        writer.write("Numbers: " + numbers + "\n");
        writer.write("Repeated Words: " + repeatedWords + "\n");
        writer.write("URLs: " + urls + "\n");
        writer.write("IP Addresses: " + ips + "\n\n");
        writer.write("Valid Passwords: " + validPasswords + "\n");
        writer.write("Invalid Passwords: " + invalidPasswords + "\n");

        writer.close();
        System.out.println(" Efficient processing completed");
    }

    static void collect(Pattern pattern, String text, List<String> list) {
        Matcher matcher = pattern.matcher(text);
        while (matcher.find()) {
            list.add(matcher.group());
        }
    }
}
