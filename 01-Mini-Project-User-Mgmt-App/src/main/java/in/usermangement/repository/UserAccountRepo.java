package in.usermangement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import in.usermangement.entities.UserAccount;

public interface UserAccountRepo extends JpaRepository<UserAccount,Integer>{

	@Modifying
	@Transactional
	@Query("UPDATE UserAccount SET activeSw = :status WHERE userId = :userId")
public void updateUserAccStatus(Integer userId,String status);	
	
}
