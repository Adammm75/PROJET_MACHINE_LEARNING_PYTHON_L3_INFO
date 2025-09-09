package licence.gestionticket.repositories;

import licence.gestionticket.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>
{
    @Override
    List<User> findAll();

    @Override
    Optional<User> findById(Integer integer);

    @Query(value = "select * from Users u where u.loginUser = :login and u.pwdUser = :password", nativeQuery = true)
    public Optional<User> findByLoginUser(@Param("login") String login,@Param("password")String password);
}
