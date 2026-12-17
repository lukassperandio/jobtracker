package com.lukas.jobtracker;

import com.lukas.jobtracker.domain.JobApplication;
import com.lukas.jobtracker.domain.Company;
import com.lukas.jobtracker.domain.enums.InterviewType;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Company bradesco = new Company("Bradesco", "Brazil", "Osasco");
        Company google = new Company("Google", "Switzerland", "Zurich");
        Company redBull = new Company("Red Bull Racing", "UK", "Milton Keynes");

        LocalDate ceoSubmissionDate = LocalDate.of(2026, 1, 15);
        LocalDate devSubmissionDate = LocalDate.of(2023, 12, 21);
        LocalDate studentSubmissionDate = LocalDate.of(2011, 2, 2);
        LocalDate f1DriverSubmissionDate = LocalDate.of(2022, 9, 8);

        JobApplication ceoApplication = new JobApplication(bradesco, "CEO - Chief Executive Officer", ceoSubmissionDate);
        JobApplication devApplication = new JobApplication(google, "FullStack Developer", devSubmissionDate);
        JobApplication studentApplication = new JobApplication(bradesco, "Student", studentSubmissionDate);

        studentApplication.scheduleInterview(studentSubmissionDate, InterviewType.FINAL);

        studentApplication.recordOffer();

        devApplication.recordRejection();

        ceoApplication.withdraw();

        LocalDate reapplyDate = LocalDate.now().plusMonths(6);

        devApplication.scheduleReapplication(reapplyDate);

        JobApplication f1DriverApplication = new JobApplication(redBull, "F1 driver", f1DriverSubmissionDate);


        List<JobApplication> jobApplications = new ArrayList<>();

        jobApplications.add(studentApplication);
        jobApplications.add(ceoApplication);
        jobApplications.add(f1DriverApplication);
        jobApplications.add(devApplication);

        ConsoleMenu consoleMenu = new ConsoleMenu(jobApplications);

        consoleMenu.start();

    }
}
