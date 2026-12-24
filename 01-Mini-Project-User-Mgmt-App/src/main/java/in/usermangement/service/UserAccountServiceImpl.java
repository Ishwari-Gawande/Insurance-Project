package in.usermangement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.usermangement.entities.UserAccount;
import in.usermangement.repository.UserAccountRepo;

@Service
public class UserAccountServiceImpl implements UserAccountService {

	@Autowired
	private UserAccountRepo userAccRepo;
	
	
	@Override
	public String saveOrUpdateUserAcc(UserAccount userAcc) {
      
		Integer userId=userAcc.getUserId();
	
		userAccRepo.save(userAcc);
		
		if(userId==null) {
			return "User Record Saved";
		}else {
			return "User Record Updated";
		}
	}

	//36:50
	
	@Override
	public List<UserAccount> getAllUserAccounts() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserAccount getUserAcc(Integer userId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean deleteUserAcc(Integer userId) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updateUserAccStatus(Integer userId, String status) {
		// TODO Auto-generated method stub
		return false;
	}

}
