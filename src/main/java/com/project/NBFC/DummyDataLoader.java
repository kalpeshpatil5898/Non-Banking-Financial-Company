package com.project.NBFC;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

import javax.annotation.PostConstruct;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.project.NBFC.Model.Guarantors;
import com.project.NBFC.Model.Loan;
import com.project.NBFC.Model.Users;
import com.project.NBFC.Model.NBFC;
import com.project.NBFC.Repo.GuarantorRepo;
import com.project.NBFC.Repo.UsersRepo;
import com.project.NBFC.Repo.loanRepo;
import com.project.NBFC.Repo.NBFCRepo;

@Component
public class DummyDataLoader {

    @Autowired
    private UsersRepo userRepo;

    @Autowired
    private GuarantorRepo guarantorRepo;

    @Autowired
    private loanRepo loanRepo;

    @Autowired
    private NBFCRepo nbfcRepo;

    @PostConstruct
    public void loadData() {
        if (userRepo.count() <= 1) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            try {
                // User 1: Aarav Sharma
                Users u1 = new Users();
                u1.setFullname("Aarav Sharma");
                u1.setEmail("aarav@nbfc.com");
                u1.setPassword("password");
                u1.setCpassword("password");
                u1.setContact("9876543220");
                u1.setBalance(5000);
                u1.setGender("Male");
                u1.setDob(sdf.parse("1995-05-15"));
                u1 = userRepo.save(u1);

                // User 2: Sneha Patel
                Users u2 = new Users();
                u2.setFullname("Sneha Patel");
                u2.setEmail("sneha@nbfc.com");
                u2.setPassword("password");
                u2.setCpassword("password");
                u2.setContact("9876543221");
                u2.setBalance(12000);
                u2.setGender("Female");
                u2.setDob(sdf.parse("1997-08-22"));
                u2 = userRepo.save(u2);

                // User 3: Rohan Iyer
                Users u3 = new Users();
                u3.setFullname("Rohan Iyer");
                u3.setEmail("rohan@nbfc.com");
                u3.setPassword("password");
                u3.setCpassword("password");
                u3.setContact("9876543222");
                u3.setBalance(25000);
                u3.setGender("Male");
                u3.setDob(sdf.parse("1993-11-05"));
                u3 = userRepo.save(u3);

                // User 4: Priya Gupta
                Users u4 = new Users();
                u4.setFullname("Priya Gupta");
                u4.setEmail("priya@nbfc.com");
                u4.setPassword("password");
                u4.setCpassword("password");
                u4.setContact("9876543223");
                u4.setBalance(8000);
                u4.setGender("Female");
                u4.setDob(sdf.parse("1998-03-30"));
                u4 = userRepo.save(u4);

                // User 5: Amit Verma
                Users u5 = new Users();
                u5.setFullname("Amit Verma");
                u5.setEmail("amit@nbfc.com");
                u5.setPassword("password");
                u5.setCpassword("password");
                u5.setContact("9876543224");
                u5.setBalance(15000);
                u5.setGender("Male");
                u5.setDob(sdf.parse("1992-07-12"));
                u5 = userRepo.save(u5);

                // User 6: Ananya Rao
                Users u6 = new Users();
                u6.setFullname("Ananya Rao");
                u6.setEmail("ananya@nbfc.com");
                u6.setPassword("password");
                u6.setCpassword("password");
                u6.setContact("9876543225");
                u6.setBalance(30000);
                u6.setGender("Female");
                u6.setDob(sdf.parse("1996-01-25"));
                u6 = userRepo.save(u6);

                // User 7: Vikram Singh
                Users u7 = new Users();
                u7.setFullname("Vikram Singh");
                u7.setEmail("vikram@nbfc.com");
                u7.setPassword("password");
                u7.setCpassword("password");
                u7.setContact("9876543226");
                u7.setBalance(9500);
                u7.setGender("Male");
                u7.setDob(sdf.parse("1994-09-18"));
                u7 = userRepo.save(u7);

                // User 8: Deepika Sen
                Users u8 = new Users();
                u8.setFullname("Deepika Sen");
                u8.setEmail("deepika@nbfc.com");
                u8.setPassword("password");
                u8.setCpassword("password");
                u8.setContact("9876543227");
                u8.setBalance(18000);
                u8.setGender("Female");
                u8.setDob(sdf.parse("1995-12-08"));
                u8 = userRepo.save(u8);

                // User 9: Rahul Joshi
                Users u9 = new Users();
                u9.setFullname("Rahul Joshi");
                u9.setEmail("rahul@nbfc.com");
                u9.setPassword("password");
                u9.setCpassword("password");
                u9.setContact("9876543228");
                u9.setBalance(22000);
                u9.setGender("Male");
                u9.setDob(sdf.parse("1991-04-03"));
                u9 = userRepo.save(u9);

                // User 10: Kavita Nair
                Users u10 = new Users();
                u10.setFullname("Kavita Nair");
                u10.setEmail("kavita@nbfc.com");
                u10.setPassword("password");
                u10.setCpassword("password");
                u10.setContact("9876543229");
                u10.setBalance(7000);
                u10.setGender("Female");
                u10.setDob(sdf.parse("1999-10-14"));
                u10 = userRepo.save(u10);

                // Guarantors
                Guarantors g1 = new Guarantors();
                g1.setParentUser(u2);
                g1.setAdhaar("adhaar_sneha.jpg");
                g1.setPan("pan_sneha.jpg");
                g1 = guarantorRepo.save(g1);

                Guarantors g2 = new Guarantors();
                g2.setParentUser(u3);
                g2.setAdhaar("adhaar_rohan.jpg");
                g2.setPan("pan_rohan.jpg");
                g2 = guarantorRepo.save(g2);

                Guarantors g3 = new Guarantors();
                g3.setParentUser(u4);
                g3.setAdhaar("adhaar_priya.jpg");
                g3.setPan("pan_priya.jpg");
                g3 = guarantorRepo.save(g3);

                Guarantors g4 = new Guarantors();
                g4.setParentUser(u5);
                g4.setAdhaar("adhaar_amit.jpg");
                g4.setPan("pan_amit.jpg");
                g4 = guarantorRepo.save(g4);

                Guarantors g5 = new Guarantors();
                g5.setParentUser(u7);
                g5.setAdhaar("adhaar_vikram.jpg");
                g5.setPan("pan_vikram.jpg");
                g5 = guarantorRepo.save(g5);

                Guarantors g6 = new Guarantors();
                g6.setParentUser(u10);
                g6.setAdhaar("adhaar_kavita.jpg");
                g6.setPan("pan_kavita.jpg");
                g6 = guarantorRepo.save(g6);

                // 10 Indian Loans
                // Loan 1 (Aarav Sharma) - Pending
                Loan loan1 = new Loan();
                loan1.setAppliedUser(u1);
                loan1.setGuarantor_1(g1);
                loan1.setGuarantor_2(g2);
                loan1.setLoanType("Personal Loan");
                loan1.setLoanAmount(100000);
                loan1.setLoanTenure(5);
                loan1.setMonthlyEmi(3613);
                loan1.setTotalAmount(216796);
                loan1.setTotalInterest(116796);
                loan1.setStatus("Pending");
                loan1.setNextEmiDate(new Date());
                loan1.setDate(LocalDateTime.now());
                loanRepo.save(loan1);

                // Loan 2 (Sneha Patel) - Approved
                Loan loan2 = new Loan();
                loan2.setAppliedUser(u2);
                loan2.setGuarantor_1(g3);
                loan2.setGuarantor_2(g4);
                loan2.setLoanType("Home Loan");
                loan2.setLoanAmount(500000);
                loan2.setLoanTenure(10);
                loan2.setMonthlyEmi(15418);
                loan2.setTotalAmount(1850125);
                loan2.setTotalInterest(1350125);
                loan2.setStatus("Approved");
                loan2.setNextEmiDate(new Date());
                loan2.setDate(LocalDateTime.now());
                loanRepo.save(loan2);

                // Loan 3 (Rohan Iyer) - Disbursed
                Loan loan3 = new Loan();
                loan3.setAppliedUser(u3);
                loan3.setGuarantor_1(g5);
                loan3.setGuarantor_2(g6);
                loan3.setLoanType("Car Loan");
                loan3.setLoanAmount(200000);
                loan3.setLoanTenure(3);
                loan3.setMonthlyEmi(9168);
                loan3.setTotalAmount(330058);
                loan3.setTotalInterest(130058);
                loan3.setStatus("Disbursed");
                loan3.setNextEmiDate(new Date());
                loan3.setDate(LocalDateTime.now());
                loanRepo.save(loan3);

                // Loan 4 (Priya Gupta) - Active
                Loan loan4 = new Loan();
                loan4.setAppliedUser(u4);
                loan4.setGuarantor_1(g1);
                loan4.setGuarantor_2(g2);
                loan4.setLoanType("Personal Loan");
                loan4.setLoanAmount(50000);
                loan4.setLoanTenure(2);
                loan4.setMonthlyEmi(2937);
                loan4.setTotalAmount(70500);
                loan4.setTotalInterest(20500);
                loan4.setStatus("Active");
                loan4.setNextEmiDate(new Date());
                loan4.setDate(LocalDateTime.now());
                loanRepo.save(loan4);

                // Loan 5 (Amit Verma) - Rejected
                Loan loan5 = new Loan();
                loan5.setAppliedUser(u5);
                loan5.setGuarantor_1(g3);
                loan5.setGuarantor_2(g4);
                loan5.setLoanType("Car Loan");
                loan5.setLoanAmount(300000);
                loan5.setLoanTenure(4);
                loan5.setMonthlyEmi(11848);
                loan5.setTotalAmount(568725);
                loan5.setTotalInterest(268725);
                loan5.setStatus("Rejected");
                loan5.setNextEmiDate(new Date());
                loan5.setDate(LocalDateTime.now());
                loanRepo.save(loan5);

                // Loan 6 (Ananya Rao) - Closed
                Loan loan6 = new Loan();
                loan6.setAppliedUser(u6);
                loan6.setGuarantor_1(g5);
                loan6.setGuarantor_2(g6);
                loan6.setLoanType("Home Loan");
                loan6.setLoanAmount(800000);
                loan6.setLoanTenure(15);
                loan6.setMonthlyEmi(24203);
                loan6.setTotalAmount(4356494);
                loan6.setTotalInterest(3556494);
                loan6.setStatus("Closed");
                loan6.setNextEmiDate(new Date());
                loan6.setDate(LocalDateTime.now());
                loanRepo.save(loan6);

                // Loan 7 (Vikram Singh) - Cancelled
                Loan loan7 = new Loan();
                loan7.setAppliedUser(u7);
                loan7.setGuarantor_1(g1);
                loan7.setGuarantor_2(g2);
                loan7.setLoanType("Personal Loan");
                loan7.setLoanAmount(150000);
                loan7.setLoanTenure(5);
                loan7.setMonthlyEmi(5420);
                loan7.setTotalAmount(325194);
                loan7.setTotalInterest(175194);
                loan7.setStatus("Cancelled");
                loan7.setNextEmiDate(new Date());
                loan7.setDate(LocalDateTime.now());
                loanRepo.save(loan7);

                // Loan 8 (Deepika Sen) - Pending
                Loan loan8 = new Loan();
                loan8.setAppliedUser(u8);
                loan8.setGuarantor_1(g3);
                loan8.setGuarantor_2(g4);
                loan8.setLoanType("Home Loan");
                loan8.setLoanAmount(600000);
                loan8.setLoanTenure(10);
                loan8.setMonthlyEmi(18502);
                loan8.setTotalAmount(2220150);
                loan8.setTotalInterest(1620150);
                loan8.setStatus("Pending");
                loan8.setNextEmiDate(new Date());
                loan8.setDate(LocalDateTime.now());
                loanRepo.save(loan8);

                // Loan 9 (Rahul Joshi) - Approved
                Loan loan9 = new Loan();
                loan9.setAppliedUser(u9);
                loan9.setGuarantor_1(g5);
                loan9.setGuarantor_2(g6);
                loan9.setLoanType("Car Loan");
                loan9.setLoanAmount(250000);
                loan9.setLoanTenure(5);
                loan9.setMonthlyEmi(9033);
                loan9.setTotalAmount(541991);
                loan9.setTotalInterest(291991);
                loan9.setStatus("Approved");
                loan9.setNextEmiDate(new Date());
                loan9.setDate(LocalDateTime.now());
                loanRepo.save(loan9);

                // Loan 10 (Kavita Nair) - Disbursed
                Loan loan10 = new Loan();
                loan10.setAppliedUser(u10);
                loan10.setGuarantor_1(g1);
                loan10.setGuarantor_2(g2);
                loan10.setLoanType("Personal Loan");
                loan10.setLoanAmount(80000);
                loan10.setLoanTenure(3);
                loan10.setMonthlyEmi(3667);
                loan10.setTotalAmount(132023);
                loan10.setTotalInterest(52023);
                loan10.setStatus("Disbursed");
                loan10.setNextEmiDate(new Date());
                loan10.setDate(LocalDateTime.now());
                loanRepo.save(loan10);

                // Update NBFC statistics
                NBFC n = nbfcRepo.findById(1).orElse(null);
                if (n != null) {
                    n.setTotalUsers(10);
                    n.setTotalLoans(10);
                    nbfcRepo.save(n);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
