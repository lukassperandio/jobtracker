package com.lukas.jobtracker;

import com.lukas.jobtracker.domain.JobApplication;
import com.lukas.jobtracker.domain.Company;
import com.lukas.jobtracker.domain.enums.InterviewType;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        Company bradesco = new Company("Bradesco", "Brazil", "Osasco");
        Company google = new Company("Google", "Switzerland", "Zurich");

        LocalDate ceoSubmissionDate = LocalDate.of(2026, 1, 15);
        LocalDate devSubmissionDate = LocalDate.of(2023, 12, 21);
        LocalDate studentSubmissionDate = LocalDate.of(2011, 2, 2);

        JobApplication ceoApplication = new JobApplication(bradesco, "CEO - Chief Executive Officer", ceoSubmissionDate);
        JobApplication devApplication = new JobApplication(google, "FullStack Developer", devSubmissionDate);
        JobApplication studentApplication = new JobApplication(bradesco, "Student", studentSubmissionDate);

        studentApplication.scheduleInterview(studentSubmissionDate, InterviewType.FINAL);

        studentApplication.recordOffer();

        devApplication.recordRejection();

        try {
            devApplication.scheduleInterview(devSubmissionDate, InterviewType.FINAL);
        } catch (IllegalStateException illegalStateException) {
            System.out.println(illegalStateException.getMessage());
        }

        ceoApplication.withdraw();

        System.out.println(studentApplication);
        System.out.println(ceoApplication);
        System.out.println(devApplication);
    }
}
