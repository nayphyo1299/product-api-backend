package com.jdc.np.model.repositories;

import java.util.Optional;

import com.jdc.np.model.entities.Account;

public interface AccountRepo extends BaseRepo<Account, Integer>{

	Optional<Account> findOneByEmail(String email);
}
