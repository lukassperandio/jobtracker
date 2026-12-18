package com.lukas.jobtracker;

import com.lukas.jobtracker.domain.Company;
import com.lukas.jobtracker.domain.JobApplication;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final List<JobApplication> jobApplicationList;
    private final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    public ConsoleMenu(List<JobApplication> jobApplicationList) {
        this.jobApplicationList = jobApplicationList;
    }

    public void start() {
        String optionSelected;
        do {
            System.out.println("=== JobTracker ===");
            System.out.println("1. List applications");
            System.out.println("2. Add application");
            System.out.println("0. Exit");
            System.out.print("Option: ");
            optionSelected = scanner.nextLine();

            switch (optionSelected) {
                case "1" -> listApplications();
                case "2" -> addApplication();
                case "0" -> System.out.println("Bye!");
                default -> System.out.println("Invalid option, please select a valid one");
            }

        } while(!optionSelected.equals("0"));
    }

    private void listApplications() {
        if (jobApplicationList.isEmpty()){
            System.out.println("No applications yet");
        }
        for (JobApplication jobApplication : jobApplicationList) {
            System.out.println("#" + jobApplication.getId()
            + " | " + jobApplication.getCompany().getName() + " | "
                    + jobApplication.getPosition() + " | "
                    + jobApplication.getStatus());
        }
    }

    private void addApplication(){
        System.out.print("Company's name: ");
        String nameCompany = scanner.nextLine();

        System.out.print("Company's country: ");
        String countryCompany = scanner.nextLine();

        System.out.print("Company's city (optional): ");
        String cityCompany = scanner.nextLine();

        System.out.print("Position: ");
        String position = scanner.nextLine();

        System.out.print("Submission date (dd-MM-yyyy): ");
        String submissionDateText = scanner.nextLine();

        if(cityCompany.isBlank()){
            cityCompany = null;
        }

        try {
            LocalDate submissionDate = LocalDate.parse(submissionDateText, DATE_FORMAT);
            Company company = new Company(nameCompany, countryCompany, cityCompany);
            JobApplication jobApplication = new JobApplication(company, position, submissionDate);
            jobApplicationList.add(jobApplication);
        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        } catch (DateTimeParseException dateTimeParseException) {
            System.out.println("Invalid date, use dd-MM-yyyy");
        }
    }
}
