package in.usermangement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import in.usermangement.entities.UserAccount;

public interface UserAccountRepo extends JpaRepository<UserAccount,Integer>{

		
	
}
