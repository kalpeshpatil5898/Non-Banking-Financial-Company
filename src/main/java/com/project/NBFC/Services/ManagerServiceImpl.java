package com.project.NBFC.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.NBFC.Model.Manager;
import com.project.NBFC.Repo.ManagerRepo;

@Service
public class ManagerServiceImpl implements ManagerService {

	@Autowired
	ManagerRepo mr;
	
	@Override
	public Manager checkBoth(String memail, String mpass) {
		return mr.findByMemailAndMpass(memail, mpass);
	}
}
