package com.lukas.jobtracker;

import com.lukas.jobtracker.domain.JobApplication;
import com.lukas.jobtracker.domain.Company;
import com.lukas.jobtracker.domain.enums.InterviewType;

import java.time.LocalDate;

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

        try {
            devApplication.scheduleInterview(devSubmissionDate, InterviewType.FINAL);
        } catch (IllegalStateException illegalStateException) {
            System.out.println(illegalStateException.getMessage());
        }

        ceoApplication.withdraw();

        System.out.println(studentApplication);
        System.out.println(ceoApplication);
        System.out.println(devApplication);

        LocalDate reapplyDate = LocalDate.now().plusMonths(6);

        devApplication.scheduleReapplication(reapplyDate);

        System.out.println(devApplication.isReadyToReapply(reapplyDate.minusDays(1)));
        System.out.println(devApplication.isReadyToReapply(reapplyDate));
        System.out.println(devApplication.isReadyToReapply(reapplyDate.plusDays(1)));

        JobApplication f1DriverApplication = new JobApplication(redBull, "F1 driver", f1DriverSubmissionDate);

        try {
            f1DriverApplication.scheduleReapplication(reapplyDate);
        } catch (IllegalStateException illegalStateException) {
            System.out.println(illegalStateException.getMessage());
        }
    }
}
