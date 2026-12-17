package com.lukas.jobtracker;

import com.lukas.jobtracker.domain.JobApplication;

import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final List<JobApplication> jobApplications;

    public ConsoleMenu(List<JobApplication> jobApplications) {
        this.jobApplications = jobApplications;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        String optionSelected;
        do {
            System.out.println("=== JobTracker ===");
            System.out.println("1. List applications");
            System.out.println("0. Exit");
            System.out.print("Option: ");
            optionSelected = scanner.nextLine();

            if(optionSelected.equals("1")) {
                listApplications();
            }else if(optionSelected.equals("0")) {
                System.out.println("Bye!");
            }else {
                System.out.println("Invalid option, please select a valid one");
            }

        } while(!optionSelected.equals("0"));
    }

    private void listApplications() {
        if (jobApplications.isEmpty()){
            System.out.println("No applications yet");
        }
        for (JobApplication jobApplication : jobApplications) {
            System.out.println("#" + jobApplication.getId()
            + " | " + jobApplication.getCompany().getName() + " | "
                    + jobApplication.getPosition() + " | "
                    + jobApplication.getStatus());
        }
    }
}
