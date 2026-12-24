package in.usermangement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.usermangement.entities.UserAccount;

public interface UserAccountRepo extends JpaRepository<UserAccount,Integer>{

	
	
}
