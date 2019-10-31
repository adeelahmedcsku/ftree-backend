package com.nisum.familyTree.repository;

import com.nisum.familyTree.model.User;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository("userRepository")
public interface UserRepository extends CrudRepository<User, Long> {
	 User findByUserName(String userName);
	 User findByEmail(String email);
	 User findByConfirmationToken(String confirmationToken);
	 @Query("SELECT u from User u WHERE  u.isAdmin = false")
	 List<User> findAllUsers();


	@Query("SELECT u from User u WHERE  u.isAdmin = true")
	User findAdminUser();

	User findTopByOrderByIdAsc();


}