package com.project.NBFC.Repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.NBFC.Model.Manager;

public interface ManagerRepo extends JpaRepository<Manager, Integer> {
    Manager findByMemailAndMpass(String memail, String mpass);
}
