package in.usermangement.service;

import java.util.List;
import java.util.Optional;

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

		//List<UserAccount>accounts =userAccRepo.findAll();
        //return accounts;
		//OR
		
    return userAccRepo.findAll();
	}

	@Override
	public UserAccount getUserAcc(Integer userId) {
		
		Optional<UserAccount> findById=userAccRepo.findById(userId);
		
		if(findById.isPresent()) {
			return findById.get();
		}
		
		return null;
	}

	@Override
	public boolean deleteUserAcc(Integer userId) {
		
	boolean existById=	userAccRepo.existsById(userId);
		if(existById) {
			return true;
		}
		return false;
		
		//OR
//		try {
//			userAccRepo.deleteById(userId);
//          return true;
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return false;
	}

	@Override
	public boolean updateUserAccStatus(Integer userId, String status) {
		try {
		userAccRepo.updateUserAccStatus(userId, status);
		return true;
		}catch (Exception e) {
			e.printStackTrace();
		}
		return false;
	}

}
