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
            System.out.println("3. Register rejection");
            System.out.println("4. Applications to retry");
            System.out.println("0. Exit");
            System.out.print("Option: ");
            optionSelected = scanner.nextLine();

            switch (optionSelected) {
                case "1" -> listApplications();
                case "2" -> addApplication();
                case "3" -> registerRejection();
                case "4" -> listApplicationsToRetry();
                case "0" -> System.out.println("Bye!");
                default -> System.out.println("Invalid option, please select a valid one");
            }
            if(!optionSelected.equals("0")) {
                System.out.print("Press Enter to continue...");
                scanner.nextLine();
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

    private void registerRejection() {
        listApplications();
        System.out.print("Enter the id: ");
        String idText = scanner.nextLine();

        int id;

        try {
            id = Integer.parseInt(idText);
        } catch(NumberFormatException numberFormatException) {
            System.out.println("Invalid id");
            return;
        }

        JobApplication jobApplicationFound = null;

        for(int i = 0; jobApplicationList.size() > i; i++){
            if(jobApplicationList.get(i).getId() == id) {
                jobApplicationFound = jobApplicationList.get(i);
            }
        }
        if(jobApplicationFound == null) {
            System.out.println("Application not found");
            return;
        }

        try {
            jobApplicationFound.recordRejection();
        }catch (IllegalStateException illegalStateException) {
            System.out.println(illegalStateException.getMessage());
            return;
        }

        System.out.print("Reapply date (dd-MM-yyyy, Enter to skip): ");
        String reapplyDateText = scanner.nextLine();

        if(!reapplyDateText.isBlank()) {
            try {
                LocalDate reapplyDate = LocalDate.parse(reapplyDateText, DATE_FORMAT);
                jobApplicationFound.scheduleReapplication(reapplyDate);
            } catch (DateTimeParseException dateTimeParseException) {
                System.out.println("Invalid date, use dd-MM-yyyy");
            } catch (IllegalArgumentException illegalArgumentException) {
                System.out.println(illegalArgumentException.getMessage());
            }
        }
    }

    private void  listApplicationsToRetry() {
        System.out.print("Check on date (dd-MM-yyyy, Enter for today): ");
        String retryDateText = scanner.nextLine();

        LocalDate reapplyDate;

        try {
            if(retryDateText.isBlank()) {
                reapplyDate = LocalDate.now();
            }else {
                reapplyDate = LocalDate.parse(retryDateText, DATE_FORMAT);
            }
        } catch (DateTimeParseException dateTimeParseException) {
            System.out.println("Invalid date, use dd-MM-yyyy");
            return;
        }

        boolean found = false;

        for (JobApplication jobApplication : jobApplicationList) {
            if(jobApplication.isReadyToReapply(reapplyDate)) {

                System.out.println("#" + jobApplication.getId()
                        + " | " + jobApplication.getCompany().getName() + " | "
                        + jobApplication.getPosition() + " | "
                        + jobApplication.getStatus());

                found = true;
            }
        }

        if(!found) {
            System.out.println("No applications to retry");
        }
    }
}
